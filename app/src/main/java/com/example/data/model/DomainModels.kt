package com.example.data.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class SpecLabels(
    val primaryLabel: String,
    val secondaryLabel: String,
    val thirdLabel: String,
    val fourthLabel: String,
    val fifthLabel: String,
    val sixthLabel: String,
    val extraLabel: String = "مميزات إضافية"
)

enum class DeviceCategory(val labelAr: String) {
    ALL("الكل"),
    PHONES("موبايلات"),
    APPLIANCES("أجهزة منزلية"),
    GAMING("بلايستيشن وألعاب"),
    LAPTOPS("لابتوب"),
    TABLETS("تابلت"),
    AUDIO("سماعات"),
    WATCHES("ساعات ذكية");

    fun specLabels(): SpecLabels = when (this) {
        APPLIANCES -> SpecLabels(
            primaryLabel = "السعة / المقاس",
            secondaryLabel = "المحرك / الشعلات",
            thirdLabel = "الخامة والتصميم",
            fourthLabel = "التبريد / الأمان",
            fifthLabel = "استهلاك الطاقة",
            sixthLabel = "الضمان الرسمي"
        )
        GAMING -> SpecLabels(
            primaryLabel = "دقة العرض والأداء",
            secondaryLabel = "المعالج والرسوميات",
            thirdLabel = "التخزين والذاكرة",
            fourthLabel = "الوسائط والذراع",
            fifthLabel = "الصوت والاتصال",
            sixthLabel = "النظام"
        )
        else -> SpecLabels(
            primaryLabel = "الشاشة",
            secondaryLabel = "المعالج",
            thirdLabel = "الذاكرة والتخزين",
            fourthLabel = "الكاميرات",
            fifthLabel = "البطارية والشحن",
            sixthLabel = "نظام التشغيل"
        )
    }
}

enum class WarrantyType(val labelAr: String) {
    ALL("الكل"),
    LOCAL("ضمان محلي"),
    AGENT("ضمان الوكيل"),
    INTERNATIONAL("ضمان دولي")
}

enum class CityRegion(val labelAr: String) {
    ALL("كل مصر"),
    CAIRO_GIZA("القاهرة والجيزة"),
    ALEX("الإسكندرية"),
    DELTA("الدلتا"),
    UPPER_EGYPT("الصعيد")
}

data class StoreInfo(
    val id: String,
    val nameAr: String,
    val shortCode: String,
    val brandColor: Color,
    val baseUrl: String,
    val typeLabelAr: String,
    val installmentOptionsAr: String,
    val regions: Set<CityRegion>,
    val branchesSummaryAr: String,
    val rating: Double,
    val logoDomain: String = ""
) {
    val logoUrl: String?
        get() = logoDomain.takeIf { it.isNotBlank() }?.let { domain ->
            "https://www.google.com/s2/favicons?domain=$domain&sz=128"
        }
}

data class PriceOffer(
    val storeId: String,
    val priceEgp: Int,
    val shippingFeeEgp: Int,
    val inStock: Boolean,
    val warranty: WarrantyType,
    val installmentLabelAr: String?,
    val deliveryEtaAr: String,
    val conditionAr: String,
    val url: String
)

data class PricePoint(
    val monthLabelAr: String,
    val priceEgp: Int
)

data class DeviceSpec(
    val screenAr: String,
    val processorAr: String,
    val memoryAr: String,
    val cameraAr: String,
    val batteryAr: String,
    val osAr: String,
    val extraAr: String
)

data class ElectronicDevice(
    val id: String,
    val nameAr: String,
    val nameEn: String,
    val brandAr: String,
    val brandEn: String,
    val searchKeywords: String,
    val category: DeviceCategory,
    val variantLabelAr: String,
    @DrawableRes val imageRes: Int,
    val rating: Double,
    val reviewCount: Int,
    val releaseYear: Int,
    val specs: DeviceSpec,
    val offers: List<PriceOffer>,
    val priceHistory6M: List<PricePoint>,
    val isTrending: Boolean = false,
    val lastPriceUpdatedMs: Long? = null
) {
    val inStockOffers: List<PriceOffer>
        get() = offers.filter { it.inStock }.sortedBy { it.priceEgp }

    val sortedOffers: List<PriceOffer>
        get() = offers.sortedWith(compareByDescending<PriceOffer> { it.inStock }.thenBy { it.priceEgp })

    val minPriceEgp: Int
        get() = (inStockOffers.ifEmpty { offers }).minOf { it.priceEgp }

    val maxPriceEgp: Int
        get() = (inStockOffers.ifEmpty { offers }).maxOf { it.priceEgp }

    val avgPriceEgp: Int
        get() {
            val active = inStockOffers.ifEmpty { offers }
            return if (active.isEmpty()) 0 else active.map { it.priceEgp }.average().toInt()
        }

    val savingsSpreadEgp: Int
        get() = (maxPriceEgp - minPriceEgp).coerceAtLeast(0)

    val lowestOffer: PriceOffer
        get() = (inStockOffers.ifEmpty { offers }).minBy { it.priceEgp }

    val storeCount: Int
        get() = offers.size

    val hasInstallment: Boolean
        get() = offers.any { !it.installmentLabelAr.isNullOrBlank() }

    val dominantWarranty: WarrantyType
        get() = lowestOffer.warranty

    val priceChangeLastMonthPercent: Int
        get() {
            if (priceHistory6M.size < 2) return 0
            val previous = priceHistory6M[priceHistory6M.size - 2].priceEgp
            val current = minPriceEgp
            if (previous == 0) return 0
            return (((current - previous).toDouble() / previous) * 100.0).toInt()
        }
}

data class PriceAlert(
    val deviceId: String,
    val targetPriceEgp: Int,
    val isActive: Boolean,
    val createdAt: Long
)
