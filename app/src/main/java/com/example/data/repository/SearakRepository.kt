package com.example.data.repository

import com.example.data.catalog.EgyptMarketCatalog
import com.example.data.local.FavoriteEntity
import com.example.data.local.PreferenceEntity
import com.example.data.local.PriceAlertEntity
import com.example.data.local.PriceOverrideEntity
import com.example.data.local.RecentSearchEntity
import com.example.data.local.SearakDao
import com.example.data.model.CityRegion
import com.example.data.model.ElectronicDevice
import com.example.data.model.PriceAlert
import com.example.data.model.StoreInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SearakRepository(private val dao: SearakDao) {

    val devices: List<ElectronicDevice> = EgyptMarketCatalog.devices
    val stores: List<StoreInfo> = EgyptMarketCatalog.stores

    val favoriteIds: Flow<Set<String>> = dao.observeFavoriteIds().map { it.toSet() }

    val priceAlerts: Flow<List<PriceAlert>> = dao.observePriceAlerts().map { list ->
        list.map {
            PriceAlert(
                deviceId = it.deviceId,
                targetPriceEgp = it.targetPriceEgp,
                isActive = it.isActive,
                createdAt = it.createdAt
            )
        }
    }

    val recentSearches: Flow<List<String>> = dao.observeRecentSearches()

    val isDarkMode: Flow<Boolean> = dao.observePreference(KEY_DARK_MODE).map { it == "true" }

    val selectedRegion: Flow<CityRegion> = dao.observePreference(KEY_REGION).map { stored ->
        stored?.let { runCatching { CityRegion.valueOf(it) }.getOrNull() } ?: CityRegion.ALL
    }

    val priceOverrides: Flow<List<PriceOverrideEntity>> = dao.observePriceOverrides()

    val lastPriceSyncMs: Flow<Long> = dao.observePreference(KEY_LAST_PRICE_SYNC_MS).map {
        it?.toLongOrNull() ?: 0L
    }

    val lastPriceSyncDocsCount: Flow<Int> = dao.observePreference(KEY_LAST_PRICE_SYNC_DOCS).map {
        it?.toIntOrNull() ?: 0
    }

    suspend fun toggleFavorite(deviceId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            dao.deleteFavorite(deviceId)
        } else {
            dao.insertFavorite(FavoriteEntity(deviceId = deviceId))
        }
    }

    suspend fun savePriceAlert(deviceId: String, targetPriceEgp: Int) {
        dao.upsertPriceAlert(
            PriceAlertEntity(
                deviceId = deviceId,
                targetPriceEgp = targetPriceEgp,
                isActive = true
            )
        )
    }

    suspend fun toggleAlertActive(deviceId: String, isActive: Boolean) {
        dao.setAlertActive(deviceId, isActive)
    }

    suspend fun deletePriceAlert(deviceId: String) {
        dao.deletePriceAlert(deviceId)
    }

    suspend fun setDarkMode(enabled: Boolean) {
        dao.setPreference(PreferenceEntity(KEY_DARK_MODE, enabled.toString()))
    }

    suspend fun setSelectedRegion(region: CityRegion) {
        dao.setPreference(PreferenceEntity(KEY_REGION, region.name))
    }

    suspend fun addRecentSearch(query: String) {
        val cleaned = query.trim()
        if (cleaned.length >= 2) {
            dao.insertRecentSearch(RecentSearchEntity(query = cleaned))
        }
    }

    suspend fun clearRecentSearches() {
        dao.clearRecentSearches()
    }

    suspend fun savePriceSyncResult(
        overrides: List<PriceOverrideEntity>,
        docsCount: Int,
        syncedAtMs: Long
    ) {
        dao.replacePriceOverrides(overrides)
        dao.setPreference(PreferenceEntity(KEY_LAST_PRICE_SYNC_MS, syncedAtMs.toString()))
        dao.setPreference(PreferenceEntity(KEY_LAST_PRICE_SYNC_DOCS, docsCount.toString()))
    }

    fun mergeDevicesWithOverrides(
        overrides: List<PriceOverrideEntity>
    ): List<ElectronicDevice> {
        if (overrides.isEmpty()) return devices
        val byDevice = overrides.groupBy { it.deviceId }
        return devices.map { device ->
            val devOverrides = byDevice[device.id] ?: return@map device
            val priceMap = devOverrides.associate { it.storeId to it.priceEgp }
            val updatedOffers = device.offers.map { offer ->
                val newPrice = priceMap[offer.storeId]
                if (newPrice != null) offer.copy(priceEgp = newPrice) else offer
            }
            val newMin = updatedOffers.filter { it.inStock }.minOfOrNull { it.priceEgp }
                ?: updatedOffers.minOfOrNull { it.priceEgp }
            val updatedHistory = if (newMin != null && device.priceHistory6M.isNotEmpty()) {
                val lastIdx = device.priceHistory6M.lastIndex
                device.priceHistory6M.toMutableList().apply {
                    this[lastIdx] = this[lastIdx].copy(priceEgp = newMin)
                }
            } else {
                device.priceHistory6M
            }
            val latestUpdatedAt = devOverrides.maxOfOrNull { it.updatedAt }
            device.copy(
                offers = updatedOffers,
                priceHistory6M = updatedHistory,
                lastPriceUpdatedMs = latestUpdatedAt
            )
        }
    }

    fun getStoreById(id: String): StoreInfo? = EgyptMarketCatalog.storeById[id]

    fun getDeviceById(id: String): ElectronicDevice? = EgyptMarketCatalog.getDeviceById(id)

    companion object {
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_REGION = "selected_region"
        private const val KEY_LAST_PRICE_SYNC_MS = "last_price_sync_ms"
        private const val KEY_LAST_PRICE_SYNC_DOCS = "last_price_sync_docs"
        const val PRICE_SYNC_INTERVAL_MS = 3L * 60L * 60L * 1000L
    }
}
