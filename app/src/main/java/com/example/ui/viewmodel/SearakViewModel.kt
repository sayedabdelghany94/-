package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.PriceOverrideEntity
import com.example.data.model.CityRegion
import com.example.data.model.DeviceCategory
import com.example.data.model.ElectronicDevice
import com.example.data.model.PriceAlert
import com.example.data.model.StoreInfo
import com.example.data.model.WarrantyType
import com.example.data.remote.CatalogPriceSyncService
import com.example.data.remote.CloudUserProfile
import com.example.data.remote.CloudUserRepository
import com.example.data.repository.SearakRepository
import com.example.ui.state.MainTab
import com.example.ui.state.PriceBracket
import com.example.ui.state.SearakUiState
import com.example.ui.state.SortOption
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private data class LocalControlsState(
    val currentTab: MainTab = MainTab.HOME,
    val selectedDeviceId: String? = null,
    val selectedCategory: DeviceCategory = DeviceCategory.ALL,
    val selectedBrand: String? = null,
    val selectedStoreId: String? = null,
    val searchQuery: String = "",
    val sortOption: SortOption = SortOption.MOST_SAVINGS,
    val priceBracket: PriceBracket = PriceBracket.ALL,
    val warrantyFilter: WarrantyType = WarrantyType.ALL,
    val installmentOnly: Boolean = false,
    val compareSlotAId: String = "iphone_16_pro_max",
    val compareSlotBId: String = "samsung_s24_ultra",
    val snackbarMessage: String? = null,
    val isSavingProfile: Boolean = false,
    val cloudError: String? = null,
    val isSyncingPrices: Boolean = false
)

private data class SyncedDataBundle(
    val profile: CloudUserProfile?,
    val favoriteIds: Set<String>,
    val priceAlerts: List<PriceAlert>
)

private data class LocalPrefsBundle(
    val recentSearches: List<String>,
    val isDarkMode: Boolean,
    val localRegion: CityRegion
)

private data class PriceCacheBundle(
    val overrides: List<PriceOverrideEntity>,
    val lastSyncMs: Long,
    val lastSyncDocsCount: Int
)

class SearakViewModel(
    private val repository: SearakRepository,
    private val cloudRepository: CloudUserRepository? = null,
    private val authDisplayName: String = "",
    private val authEmail: String = "",
    private val isGuestMode: Boolean = cloudRepository == null,
    private val catalogSyncService: CatalogPriceSyncService? = null
) : ViewModel() {

    private val controls = MutableStateFlow(LocalControlsState())

    init {
        if (cloudRepository != null) {
            viewModelScope.launch {
                cloudRepository.ensureProfileExists(authDisplayName, authEmail)
            }
        }
        if (catalogSyncService != null) {
            startRealtimePriceSync(catalogSyncService)
        }
    }

    private fun startRealtimePriceSync(service: CatalogPriceSyncService) {
        viewModelScope.launch {
            service.observeLatestPrices()
                .catch { error ->
                    val root = unwrapCloudError(error)
                    controls.update { it.copy(cloudError = root.localizedMessage ?: "تعذر الاتصال بالتحديث اللحظي") }
                }
                .collect { sync ->
                    repository.savePriceSyncResult(
                        overrides = sync.overrides,
                        docsCount = sync.docsCount,
                        syncedAtMs = sync.syncedAtMs
                    )
                }
        }
    }

    fun syncPricesNow(silent: Boolean = false) {
        val service = catalogSyncService ?: run {
            if (!silent) showMessage("خدمة مزامنة الأسعار غير متوفرة حالياً")
            return
        }
        if (controls.value.isSyncingPrices) return
        viewModelScope.launch {
            controls.update { it.copy(isSyncingPrices = true) }
            val result = service.fetchLatestPrices()
            controls.update { it.copy(isSyncingPrices = false) }
            result.onSuccess { sync ->
                repository.savePriceSyncResult(
                    overrides = sync.overrides,
                    docsCount = sync.docsCount,
                    syncedAtMs = sync.syncedAtMs
                )
                if (!silent) {
                    val msg = if (sync.docsCount > 0) {
                        "تم تحديث أسعار ${sync.docsCount} جهاز من السحابة"
                    } else {
                        "تم الفحص — لا توجد تحديثات أسعار منشورة حالياً (الأسعار المرجعية معروضة)"
                    }
                    showMessage(msg)
                }
            }.onFailure {
                if (!silent) {
                    showMessage("تعذر الاتصال لتحديث الأسعار، تم الاحتفاظ بالأسعار المحفوظة")
                }
            }
        }
    }

    private fun unwrapCloudError(error: Throwable): Throwable {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        return firestoreError ?: error
    }

    private val profileFlow: Flow<CloudUserProfile?> =
        cloudRepository?.observeProfile()?.catch { error ->
            val root = unwrapCloudError(error)
            controls.update { it.copy(cloudError = root.localizedMessage ?: "تعذر تحميل بيانات الحساب") }
            emit(null)
        } ?: flowOf(null)

    private val favoritesFlow: Flow<Set<String>> =
        cloudRepository?.observeFavoriteIds()?.catch { error ->
            val root = unwrapCloudError(error)
            controls.update { it.copy(cloudError = root.localizedMessage ?: "تعذر مزامنة المفضلة") }
            emit(emptySet())
        } ?: repository.favoriteIds

    private val alertsFlow: Flow<List<PriceAlert>> =
        cloudRepository?.observePriceAlerts()?.catch { error ->
            val root = unwrapCloudError(error)
            controls.update { it.copy(cloudError = root.localizedMessage ?: "تعذر مزامنة التنبيهات") }
            emit(emptyList())
        } ?: repository.priceAlerts

    private val syncedDataFlow = combine(
        profileFlow,
        favoritesFlow,
        alertsFlow
    ) { profile, favorites, alerts ->
        SyncedDataBundle(profile, favorites, alerts)
    }

    private val localPrefsFlow = combine(
        repository.recentSearches,
        repository.isDarkMode,
        repository.selectedRegion
    ) { recents, darkMode, region ->
        LocalPrefsBundle(recents, darkMode, region)
    }

    private val priceCacheFlow = combine(
        repository.priceOverrides,
        repository.lastPriceSyncMs,
        repository.lastPriceSyncDocsCount
    ) { overrides, lastSyncMs, docsCount ->
        PriceCacheBundle(overrides, lastSyncMs, docsCount)
    }

    val uiState: StateFlow<SearakUiState> = combine(
        controls,
        syncedDataFlow,
        localPrefsFlow,
        priceCacheFlow
    ) { ctrl, synced, local, priceCache ->
        val allDevices = repository.mergeDevicesWithOverrides(priceCache.overrides)
        val stores = repository.stores
        val storeMap = stores.associateBy { it.id }
        val activeRegion = synced.profile?.toRegionEnum() ?: local.localRegion

        val regionFiltered = if (activeRegion == CityRegion.ALL) {
            allDevices
        } else {
            allDevices.filter { device ->
                device.offers.any { offer ->
                    storeMap[offer.storeId]?.regions?.contains(activeRegion) == true
                }
            }
        }

        val homeDevices = regionFiltered.filter { device ->
            val matchesCat = ctrl.selectedCategory == DeviceCategory.ALL || device.category == ctrl.selectedCategory
            val matchesStore = ctrl.selectedStoreId == null || device.offers.any { it.storeId == ctrl.selectedStoreId }
            matchesCat && matchesStore
        }.sortedByDescending { it.savingsSpreadEgp }

        val filteredDevices = regionFiltered.filter { device ->
            val matchesQuery = matchesSearch(device, ctrl.searchQuery)
            val matchesCat = ctrl.selectedCategory == DeviceCategory.ALL || device.category == ctrl.selectedCategory
            val matchesBrand = ctrl.selectedBrand == null || device.brandAr == ctrl.selectedBrand
            val matchesStore = ctrl.selectedStoreId == null || device.offers.any { it.storeId == ctrl.selectedStoreId }
            val matchesPrice = device.minPriceEgp in ctrl.priceBracket.minEgp..ctrl.priceBracket.maxEgp
            val matchesWarranty = ctrl.warrantyFilter == WarrantyType.ALL ||
                device.offers.any { it.warranty == ctrl.warrantyFilter }
            val matchesInstallment = !ctrl.installmentOnly || device.hasInstallment
            matchesQuery && matchesCat && matchesBrand && matchesStore && matchesPrice && matchesWarranty && matchesInstallment
        }.let { list ->
            when (ctrl.sortOption) {
                SortOption.MOST_SAVINGS -> list.sortedByDescending { it.savingsSpreadEgp }
                SortOption.LOWEST_PRICE -> list.sortedBy { it.minPriceEgp }
                SortOption.HIGHEST_RATING -> list.sortedByDescending { it.rating }
                SortOption.MOST_STORES -> list.sortedByDescending { it.storeCount }
            }
        }

        val biggestSpread = regionFiltered.sortedByDescending { it.savingsSpreadEgp }.take(6)

        SearakUiState(
            currentTab = ctrl.currentTab,
            selectedDeviceId = ctrl.selectedDeviceId,
            allDevices = allDevices,
            filteredDevices = filteredDevices,
            homeDevices = homeDevices,
            biggestSpreadDevices = biggestSpread,
            stores = stores,
            selectedCategory = ctrl.selectedCategory,
            selectedBrand = ctrl.selectedBrand,
            selectedStoreId = ctrl.selectedStoreId,
            selectedRegion = activeRegion,
            searchQuery = ctrl.searchQuery,
            recentSearches = local.recentSearches,
            sortOption = ctrl.sortOption,
            priceBracket = ctrl.priceBracket,
            warrantyFilter = ctrl.warrantyFilter,
            installmentOnly = ctrl.installmentOnly,
            favoriteIds = synced.favoriteIds,
            priceAlerts = synced.priceAlerts,
            compareSlotAId = ctrl.compareSlotAId,
            compareSlotBId = ctrl.compareSlotBId,
            isDarkMode = local.isDarkMode,
            showHeroDealId = biggestSpread.firstOrNull()?.id ?: "iphone_16_pro_max",
            snackbarMessage = ctrl.snackbarMessage,
            userProfile = synced.profile,
            authDisplayName = if (isGuestMode) "ضيف" else authDisplayName,
            authEmail = if (isGuestMode) "" else authEmail,
            isSavingProfile = ctrl.isSavingProfile,
            cloudError = ctrl.cloudError,
            isGuestMode = isGuestMode,
            lastPriceSyncMs = priceCache.lastSyncMs,
            lastPriceSyncDocsCount = priceCache.lastSyncDocsCount,
            isSyncingPrices = ctrl.isSyncingPrices
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = SearakUiState(
            allDevices = repository.devices,
            filteredDevices = repository.devices.sortedByDescending { it.savingsSpreadEgp },
            homeDevices = repository.devices.sortedByDescending { it.savingsSpreadEgp },
            biggestSpreadDevices = repository.devices.sortedByDescending { it.savingsSpreadEgp }.take(6),
            stores = repository.stores,
            authDisplayName = if (isGuestMode) "ضيف" else authDisplayName,
            authEmail = if (isGuestMode) "" else authEmail,
            isGuestMode = isGuestMode
        )
    )

    private fun matchesSearch(device: ElectronicDevice, rawQuery: String): Boolean {
        val q = rawQuery.trim().lowercase()
        if (q.isEmpty()) return true
        return device.nameAr.lowercase().contains(q) ||
            device.nameEn.lowercase().contains(q) ||
            device.brandAr.lowercase().contains(q) ||
            device.brandEn.lowercase().contains(q) ||
            device.searchKeywords.lowercase().contains(q) ||
            device.category.labelAr.lowercase().contains(q)
    }

    fun selectTab(tab: MainTab) {
        controls.update { it.copy(currentTab = tab, selectedDeviceId = null) }
    }

    fun openDevice(deviceId: String) {
        controls.update { it.copy(selectedDeviceId = deviceId) }
    }

    fun closeDeviceDetail() {
        controls.update { it.copy(selectedDeviceId = null) }
    }

    fun openSearchFromHome() {
        controls.update { it.copy(currentTab = MainTab.EXPLORE, selectedDeviceId = null) }
    }

    fun selectCategory(category: DeviceCategory) {
        controls.update { it.copy(selectedCategory = category) }
    }

    fun toggleStoreFilter(storeId: String) {
        controls.update {
            it.copy(selectedStoreId = if (it.selectedStoreId == storeId) null else storeId)
        }
    }

    fun openStoreInExplore(storeId: String) {
        controls.update {
            it.copy(
                currentTab = MainTab.EXPLORE,
                selectedDeviceId = null,
                selectedCategory = DeviceCategory.ALL,
                selectedBrand = null,
                selectedStoreId = storeId,
                searchQuery = ""
            )
        }
    }

    fun updateSearchQuery(query: String) {
        controls.update { it.copy(searchQuery = query) }
    }

    fun commitSearch(query: String) {
        viewModelScope.launch { repository.addRecentSearch(query) }
    }

    fun clearRecentSearches() {
        viewModelScope.launch { repository.clearRecentSearches() }
    }

    fun selectSortOption(option: SortOption) {
        controls.update { it.copy(sortOption = option) }
    }

    fun updateFilters(
        category: DeviceCategory,
        brand: String?,
        storeId: String?,
        priceBracket: PriceBracket,
        warranty: WarrantyType,
        installmentOnly: Boolean
    ) {
        controls.update {
            it.copy(
                selectedCategory = category,
                selectedBrand = brand,
                selectedStoreId = storeId,
                priceBracket = priceBracket,
                warrantyFilter = warranty,
                installmentOnly = installmentOnly
            )
        }
    }

    fun resetFilters() {
        controls.update {
            it.copy(
                selectedCategory = DeviceCategory.ALL,
                selectedBrand = null,
                selectedStoreId = null,
                priceBracket = PriceBracket.ALL,
                warrantyFilter = WarrantyType.ALL,
                installmentOnly = false,
                searchQuery = ""
            )
        }
    }

    fun selectRegion(region: CityRegion) {
        viewModelScope.launch {
            repository.setSelectedRegion(region)
            if (cloudRepository != null) {
                val result = cloudRepository.updateRegion(region, authDisplayName, authEmail)
                if (result.isFailure) {
                    showMessage("تم التحديث محلياً، تعذر الحفظ السحابي")
                } else {
                    showMessage("تم عرض الأسواق المتاحة في: ${region.labelAr}")
                }
            } else {
                showMessage("تم عرض الأسواق المتاحة في: ${region.labelAr}")
            }
        }
    }

    fun saveUserProfile(
        displayName: String,
        email: String,
        phoneNumber: String,
        cityRegion: CityRegion
    ) {
        val cloud = cloudRepository ?: run {
            showMessage("سجّل الدخول بحساب جوجل أولاً لحفظ بياناتك سحابياً")
            return
        }
        val cleanPhone = phoneNumber.trim()
        val cleanEmail = email.trim()
        val cleanName = displayName.trim()

        if (cleanName.isBlank()) {
            showMessage("يرجى إدخال الاسم")
            return
        }
        if (cleanPhone.isNotEmpty() && !Regex("^01[0125][0-9]{8}$").matches(cleanPhone)) {
            showMessage("رقم الموبايل المصري غير صحيح (مثال: 01012345678)")
            return
        }
        if (cleanEmail.isNotEmpty() && !android.util.Patterns.EMAIL_ADDRESS.matcher(cleanEmail).matches()) {
            showMessage("البريد الإلكتروني غير صحيح")
            return
        }

        viewModelScope.launch {
            controls.update { it.copy(isSavingProfile = true) }
            val result = cloud.saveProfile(cleanName, cleanEmail, cleanPhone, cityRegion)
            controls.update { it.copy(isSavingProfile = false) }
            if (result.isSuccess) {
                repository.setSelectedRegion(cityRegion)
                showMessage("تم حفظ بيانات حسابك بنجاح")
            } else {
                showMessage("تعذر حفظ بيانات الحساب، حاول مرة أخرى")
            }
        }
    }

    fun toggleFavorite(deviceId: String) {
        val currentlyFav = deviceId in uiState.value.favoriteIds
        val name = repository.getDeviceById(deviceId)?.nameAr ?: "الجهاز"
        viewModelScope.launch {
            val cloud = cloudRepository
            if (cloud != null) {
                val res = cloud.toggleFavorite(deviceId, currentlyFav)
                if (res.isSuccess) {
                    showMessage(if (currentlyFav) "تمت إزالة $name من المفضلة" else "تم حفظ $name في حسابك")
                } else {
                    showMessage("تعذر تحديث المفضلة سحابياً")
                }
            } else {
                repository.toggleFavorite(deviceId, currentlyFav)
                showMessage(if (currentlyFav) "تمت إزالة $name من المفضلة" else "تم حفظ $name على جهازك")
            }
        }
    }

    fun savePriceAlert(deviceId: String, targetPriceEgp: Int) {
        val name = repository.getDeviceById(deviceId)?.nameAr ?: "الجهاز"
        viewModelScope.launch {
            val cloud = cloudRepository
            if (cloud != null) {
                val res = cloud.savePriceAlert(deviceId, targetPriceEgp)
                if (res.isSuccess) {
                    showMessage("تم حفظ تنبيه سعر لـ $name في حسابك")
                } else {
                    showMessage("تعذر حفظ التنبيه سحابياً")
                }
            } else {
                repository.savePriceAlert(deviceId, targetPriceEgp)
                showMessage("تم حفظ تنبيه سعر لـ $name على جهازك")
            }
        }
    }

    fun toggleAlertActive(deviceId: String, isActive: Boolean) {
        viewModelScope.launch {
            val cloud = cloudRepository
            if (cloud != null) {
                val res = cloud.toggleAlertActive(deviceId, isActive)
                if (res.isFailure) {
                    showMessage("تعذر تحديث حالة التنبيه")
                }
            } else {
                repository.toggleAlertActive(deviceId, isActive)
            }
        }
    }

    fun deletePriceAlert(deviceId: String) {
        viewModelScope.launch {
            val cloud = cloudRepository
            if (cloud != null) {
                val res = cloud.deletePriceAlert(deviceId)
                showMessage(if (res.isSuccess) "تم حذف التنبيه" else "تعذر حذف التنبيه")
            } else {
                repository.deletePriceAlert(deviceId)
                showMessage("تم حذف التنبيه")
            }
        }
    }

    fun setCompareSlotA(deviceId: String) {
        controls.update {
            if (it.compareSlotBId == deviceId) {
                it.copy(compareSlotAId = deviceId, compareSlotBId = it.compareSlotAId)
            } else {
                it.copy(compareSlotAId = deviceId)
            }
        }
    }

    fun setCompareSlotB(deviceId: String) {
        controls.update {
            if (it.compareSlotAId == deviceId) {
                it.copy(compareSlotBId = deviceId, compareSlotAId = it.compareSlotBId)
            } else {
                it.copy(compareSlotBId = deviceId)
            }
        }
    }

    fun addToCompareAndOpen(deviceId: String) {
        controls.update { state ->
            val next = when {
                state.compareSlotAId == deviceId || state.compareSlotBId == deviceId -> state
                else -> state.copy(compareSlotBId = deviceId)
            }
            next.copy(currentTab = MainTab.COMPARE, selectedDeviceId = null)
        }
    }

    fun toggleDarkMode(enabled: Boolean) {
        viewModelScope.launch { repository.setDarkMode(enabled) }
    }

    fun getStoreById(storeId: String): StoreInfo? = repository.getStoreById(storeId)

    fun showMessage(message: String) {
        controls.update { it.copy(snackbarMessage = message) }
    }

    fun clearMessage() {
        controls.update { it.copy(snackbarMessage = null) }
    }
}
