package com.example.ui.state

import com.example.data.model.CityRegion
import com.example.data.model.DeviceCategory
import com.example.data.model.ElectronicDevice
import com.example.data.model.PriceAlert
import com.example.data.model.StoreInfo
import com.example.data.model.WarrantyType
import com.example.data.remote.CloudUserProfile

enum class MainTab(val labelAr: String) {
    HOME("الرئيسية"),
    EXPLORE("البحث"),
    STORES("المتاجر"),
    COMPARE("المقارنة"),
    SAVED("حسابي")
}

enum class SortOption(val labelAr: String) {
    MOST_SAVINGS("أكبر توفير"),
    LOWEST_PRICE("الأقل سعراً"),
    HIGHEST_RATING("الأعلى تقييماً"),
    MOST_STORES("الأكثر متاجر")
}

enum class PriceBracket(val labelAr: String, val minEgp: Int, val maxEgp: Int) {
    ALL("كل الأسعار", 0, Int.MAX_VALUE),
    UNDER_15K("أقل من 15 ألف", 0, 15000),
    FROM_15K_TO_30K("15 - 30 ألف", 15000, 30000),
    FROM_30K_TO_55K("30 - 55 ألف", 30000, 55000),
    OVER_55K("أكثر من 55 ألف", 55000, Int.MAX_VALUE)
}

data class SearakUiState(
    val currentTab: MainTab = MainTab.HOME,
    val selectedDeviceId: String? = null,
    val allDevices: List<ElectronicDevice> = emptyList(),
    val filteredDevices: List<ElectronicDevice> = emptyList(),
    val homeDevices: List<ElectronicDevice> = emptyList(),
    val biggestSpreadDevices: List<ElectronicDevice> = emptyList(),
    val stores: List<StoreInfo> = emptyList(),
    val selectedCategory: DeviceCategory = DeviceCategory.ALL,
    val selectedBrand: String? = null,
    val selectedStoreId: String? = null,
    val selectedRegion: CityRegion = CityRegion.ALL,
    val searchQuery: String = "",
    val recentSearches: List<String> = emptyList(),
    val sortOption: SortOption = SortOption.MOST_SAVINGS,
    val priceBracket: PriceBracket = PriceBracket.ALL,
    val warrantyFilter: WarrantyType = WarrantyType.ALL,
    val installmentOnly: Boolean = false,
    val favoriteIds: Set<String> = emptySet(),
    val priceAlerts: List<PriceAlert> = emptyList(),
    val compareSlotAId: String = "iphone_16_pro_max",
    val compareSlotBId: String = "samsung_s24_ultra",
    val isDarkMode: Boolean = false,
    val showHeroDealId: String = "iphone_16_pro_max",
    val snackbarMessage: String? = null,
    val userProfile: CloudUserProfile? = null,
    val authDisplayName: String = "",
    val authEmail: String = "",
    val isSavingProfile: Boolean = false,
    val cloudError: String? = null,
    val isGuestMode: Boolean = false,
    val lastPriceSyncMs: Long = 0L,
    val lastPriceSyncDocsCount: Int = 0,
    val isSyncingPrices: Boolean = false
) {
    val selectedDevice: ElectronicDevice?
        get() = selectedDeviceId?.let { id -> allDevices.find { it.id == id } }

    val compareDeviceA: ElectronicDevice?
        get() = allDevices.find { it.id == compareSlotAId }

    val compareDeviceB: ElectronicDevice?
        get() = allDevices.find { it.id == compareSlotBId }

    val favoriteDevices: List<ElectronicDevice>
        get() = allDevices.filter { it.id in favoriteIds }

    val heroDevice: ElectronicDevice?
        get() = allDevices.find { it.id == showHeroDealId } ?: allDevices.firstOrNull()

    val effectiveDisplayName: String
        get() = userProfile?.displayName?.takeIf { it.isNotBlank() }
            ?: authDisplayName.ifBlank { "مستخدم على كام" }

    val effectiveEmail: String
        get() = userProfile?.email?.takeIf { it.isNotBlank() } ?: authEmail

    val effectivePhone: String
        get() = userProfile?.phoneNumber.orEmpty()

    val availableBrands: List<String>
        get() = allDevices.map { it.brandAr }.distinct().sorted()

    val activeFilterCount: Int
        get() {
            var count = 0
            if (selectedCategory != DeviceCategory.ALL) count++
            if (selectedBrand != null) count++
            if (selectedStoreId != null) count++
            if (priceBracket != PriceBracket.ALL) count++
            if (warrantyFilter != WarrantyType.ALL) count++
            if (installmentOnly) count++
            return count
        }
}
