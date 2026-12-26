package com.example.data.catalog

import com.example.R
import com.example.data.model.CityRegion
import com.example.data.model.DeviceCategory
import com.example.data.model.DeviceSpec
import com.example.data.model.ElectronicDevice
import com.example.data.model.PriceOffer
import com.example.data.model.PricePoint
import com.example.data.model.StoreInfo
import com.example.data.model.WarrantyType
import com.example.ui.theme.Store2bColor
import com.example.ui.theme.StoreAmazonColor
import com.example.ui.theme.StoreBtechColor
import com.example.ui.theme.StoreDream2000Color
import com.example.ui.theme.StoreDubaiPhoneColor
import com.example.ui.theme.StoreElarabyColor
import com.example.ui.theme.StoreFreshColor
import com.example.ui.theme.StoreJumiaColor
import com.example.ui.theme.StoreLgColor
import com.example.ui.theme.StoreNoonColor
import com.example.ui.theme.StoreRaneenColor
import com.example.ui.theme.StoreRayaColor
import com.example.ui.theme.StoreSharafDgColor
import com.example.ui.theme.StoreUstoresColor

object EgyptMarketCatalog {

    val allRegions = setOf(
        CityRegion.CAIRO_GIZA,
        CityRegion.ALEX,
        CityRegion.DELTA,
        CityRegion.UPPER_EGYPT
    )

    val stores: List<StoreInfo> = listOf(
        StoreInfo(
            id = "amazon_eg",
            nameAr = "أمازون مصر",
            shortCode = "AMZ",
            brandColor = StoreAmazonColor,
            baseUrl = "https://www.amazon.eg",
            typeLabelAr = "متجر إلكتروني",
            installmentOptionsAr = "تقسيط بنكي 0% حتى 12 شهر",
            regions = allRegions,
            branchesSummaryAr = "شحن لجميع المحافظات",
            rating = 4.6,
            logoDomain = "amazon.eg"
        ),
        StoreInfo(
            id = "noon_eg",
            nameAr = "نون مصر",
            shortCode = "NOON",
            brandColor = StoreNoonColor,
            baseUrl = "https://www.noon.com/egypt-ar",
            typeLabelAr = "متجر إلكتروني",
            installmentOptionsAr = "فاليو • سهولة • تقسيط بنكي",
            regions = allRegions,
            branchesSummaryAr = "توصيل سريع بالقاهرة والجيزة والإسكندرية",
            rating = 4.5,
            logoDomain = "noon.com"
        ),
        StoreInfo(
            id = "dubaiphone",
            nameAr = "دبي فون",
            shortCode = "DP",
            brandColor = StoreDubaiPhoneColor,
            baseUrl = "https://www.dubaiphone.net",
            typeLabelAr = "متخصص هواتف وأجهزة",
            installmentOptionsAr = "فاليو • سهولة • تقسيط بنكي",
            regions = allRegions,
            branchesSummaryAr = "فروع في المولات الكبرى وشحن لكل المحافظات",
            rating = 4.6,
            logoDomain = "dubaiphone.net"
        ),
        StoreInfo(
            id = "btech",
            nameAr = "بي تك",
            shortCode = "B.T",
            brandColor = StoreBtechColor,
            baseUrl = "https://btech.com/ar",
            typeLabelAr = "سلسلة فروع وأونلاين",
            installmentOptionsAr = "ميني كاش • فاليو • تقسيط حتى 48 شهر",
            regions = allRegions,
            branchesSummaryAr = "أكثر من 150 فرعاً في مصر",
            rating = 4.4,
            logoDomain = "btech.com"
        ),
        StoreInfo(
            id = "raneen",
            nameAr = "رنين",
            shortCode = "RN",
            brandColor = StoreRaneenColor,
            baseUrl = "https://www.raneen.com/ar",
            typeLabelAr = "أجهزة منزلية وإلكترونيات",
            installmentOptionsAr = "تقسيط رنين • فاليو • أمان • سهولة",
            regions = allRegions,
            branchesSummaryAr = "فروع في أغلب محافظات مصر",
            rating = 4.3,
            logoDomain = "raneen.com"
        ),
        StoreInfo(
            id = "sharaf_dg",
            nameAr = "شرف دي جي",
            shortCode = "SDG",
            brandColor = StoreSharafDgColor,
            baseUrl = "https://egypt.sharafdg.com",
            typeLabelAr = "إلكترونيات وأجهزة منزلية",
            installmentOptionsAr = "تقسيط بنكي 0% • فاليو • سهولة",
            regions = setOf(CityRegion.CAIRO_GIZA, CityRegion.ALEX, CityRegion.DELTA),
            branchesSummaryAr = "فروع المولات الكبرى بالقاهرة والجيزة والإسكندرية",
            rating = 4.7,
            logoDomain = "egypt.sharafdg.com"
        ),
        StoreInfo(
            id = "elaraby",
            nameAr = "العربي جروب",
            shortCode = "ELR",
            brandColor = StoreElarabyColor,
            baseUrl = "https://www.elarabygroup.com/ar",
            typeLabelAr = "وكيل رسمي وموزع معتمد",
            installmentOptionsAr = "تقسيط بنكي • فاليو • ضمان العربي",
            regions = allRegions,
            branchesSummaryAr = "معارض العربي ومراكز خدمة بجميع المحافظات",
            rating = 4.8,
            logoDomain = "elarabygroup.com"
        ),
        StoreInfo(
            id = "fresh_eg",
            nameAr = "فريش",
            shortCode = "FRESH",
            brandColor = StoreFreshColor,
            baseUrl = "https://fresh.com.eg",
            typeLabelAr = "متجر الشركة الرسمي",
            installmentOptionsAr = "تقسيط بنكي • دفع عند الاستلام • ضمان فريش",
            regions = allRegions,
            branchesSummaryAr = "معارض ومراكز صيانة فريش بجميع المحافظات (19059)",
            rating = 4.6,
            logoDomain = "fresh.com.eg"
        ),
        StoreInfo(
            id = "lg_eg",
            nameAr = "إل جي مصر",
            shortCode = "LG",
            brandColor = StoreLgColor,
            baseUrl = "https://www.lg.com/eg_ar",
            typeLabelAr = "متجر الشركة الرسمي",
            installmentOptionsAr = "تقسيط بنكي • ضمان إل جي مصر الرسمي",
            regions = allRegions,
            branchesSummaryAr = "شحن مباشر ومراكز خدمة معتمدة (19960)",
            rating = 4.8,
            logoDomain = "lg.com"
        ),
        StoreInfo(
            id = "ustores_eg",
            nameAr = "يو ستورز",
            shortCode = "U",
            brandColor = StoreUstoresColor,
            baseUrl = "https://ustoreseg.com",
            typeLabelAr = "أجهزة منزلية وكهربائية",
            installmentOptionsAr = "تقسيط بنكي • عروض بدون مقدم وفوائد",
            regions = setOf(CityRegion.CAIRO_GIZA, CityRegion.ALEX),
            branchesSummaryAr = "فروع القاهرة والجيزة والقليوبية والإسكندرية (15400)",
            rating = 4.4,
            logoDomain = "ustoreseg.com"
        ),
        StoreInfo(
            id = "twob",
            nameAr = "تو بي",
            shortCode = "2B",
            brandColor = Store2bColor,
            baseUrl = "https://2b.com.eg/ar",
            typeLabelAr = "فروع وأونلاين",
            installmentOptionsAr = "فاليو • أمان • تقسيط بنكي",
            regions = setOf(CityRegion.CAIRO_GIZA, CityRegion.ALEX, CityRegion.DELTA),
            branchesSummaryAr = "فروع القاهرة والإسكندرية وطنطا والمنصورة",
            rating = 4.5,
            logoDomain = "2b.com.eg"
        ),
        StoreInfo(
            id = "dream2000",
            nameAr = "دريم 2000",
            shortCode = "D2K",
            brandColor = StoreDream2000Color,
            baseUrl = "https://www.dream2000.com",
            typeLabelAr = "متخصص موبايلات",
            installmentOptionsAr = "فاليو • سهولة • حالاً • تقسيط بنكي",
            regions = allRegions,
            branchesSummaryAr = "أكثر من 100 فرع على مستوى الجمهورية",
            rating = 4.6,
            logoDomain = "dream2000.com"
        ),
        StoreInfo(
            id = "raya",
            nameAr = "راية شوب",
            shortCode = "RAYA",
            brandColor = StoreRayaColor,
            baseUrl = "https://www.rayashop.com/ar",
            typeLabelAr = "فروع وأونلاين",
            installmentOptionsAr = "تقسيط راية • فاليو • بنوك",
            regions = allRegions,
            branchesSummaryAr = "فروع في القاهرة والجيزة والإسكندرية والدلتا",
            rating = 4.4,
            logoDomain = "rayashop.com"
        ),
        StoreInfo(
            id = "jumia_eg",
            nameAr = "جوميا مصر",
            shortCode = "JM",
            brandColor = StoreJumiaColor,
            baseUrl = "https://www.jumia.com.eg/ar",
            typeLabelAr = "سوق إلكتروني",
            installmentOptionsAr = "فاليو • تقسيط بطاقات ائتمان",
            regions = allRegions,
            branchesSummaryAr = "تغطية شحن لكل محافظات مصر",
            rating = 4.2,
            logoDomain = "jumia.com.eg"
        )
    )

    val storeById: Map<String, StoreInfo> = stores.associateBy { it.id }

    val devices: List<ElectronicDevice> = listOf(
        ElectronicDevice(
            id = "iphone_16_pro_max",
            nameAr = "آيفون 16 برو ماكس",
            nameEn = "iPhone 16 Pro Max",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ايفون 16 برو ماكس apple iphone 16 pro max تيتانيوم",
            category = DeviceCategory.PHONES,
            variantLabelAr = "256 جيجا • تيتانيوم صحراوي",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.9,
            reviewCount = 412,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "6.9 بوصة Super Retina XDR • 120Hz",
                processorAr = "Apple A18 Pro (3 نانومتر)",
                memoryAr = "8 جيجا رام • 256 جيجا تخزين",
                cameraAr = "خلفية 48+48+12 ميجا • أمامية 12 ميجا",
                batteryAr = "4685 مللي أمبير • شحن سريع و MagSafe",
                osAr = "iOS 18",
                extraAr = "مقاوم للماء IP68 • زر التحكم بالكاميرا"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 73499, 0, true, WarrantyType.INTERNATIONAL, "فاليو حتى 24 شهر", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=iphone+16+pro+max"),
                PriceOffer("dream2000", 74900, 0, true, WarrantyType.LOCAL, "تقسيط بنكي 0%", "استلام من الفرع أو يومين", "جديد ضمان محلي", "https://www.dream2000.com/ar/catalogsearch/result/?q=iphone+16+pro+max"),
                PriceOffer("noon_eg", 75650, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=iphone+16+pro+max"),
                PriceOffer("amazon_eg", 76200, 0, true, WarrantyType.AGENT, "بنك CIB 12 شهر", "توصيل مجاني Prime", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=iphone+16+pro+max"),
                PriceOffer("btech", 78999, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=iphone+16+pro+max"),
                PriceOffer("sharaf_dg", 77499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0% • فاليو", "خلال 24-48 ساعة", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=iphone+16+pro+max"),
                PriceOffer("raya", 79500, 50, true, WarrantyType.AGENT, "تقسيط راية", "خلال 2-3 أيام", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=iphone+16+pro+max")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 81500),
                PricePoint("أغسطس", 79800),
                PricePoint("سبتمبر", 78200),
                PricePoint("أكتوبر", 76900),
                PricePoint("نوفمبر", 75400),
                PricePoint("ديسمبر", 73499)
            )
        ),
        ElectronicDevice(
            id = "samsung_s24_ultra",
            nameAr = "سامسونج جالاكسي S24 ألترا",
            nameEn = "Samsung Galaxy S24 Ultra",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "سامسونج اس 24 الترا samsung galaxy s24 ultra قلم",
            category = DeviceCategory.PHONES,
            variantLabelAr = "12 جيجا رام • 256 جيجا",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.8,
            reviewCount = 589,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "6.8 بوصة Dynamic AMOLED 2X • 120Hz",
                processorAr = "Snapdragon 8 Gen 3 for Galaxy",
                memoryAr = "12 جيجا رام • 256 جيجا تخزين",
                cameraAr = "خلفية 200+50+12+10 ميجا • أمامية 12 ميجا",
                batteryAr = "5000 مللي أمبير • شحن 45 واط",
                osAr = "Android 14 • One UI",
                extraAr = "قلم S Pen مدمج • إطار تيتانيوم • IP68"
            ),
            offers = listOf(
                PriceOffer("noon_eg", 51499, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=samsung+s24+ultra"),
                PriceOffer("amazon_eg", 52250, 0, true, WarrantyType.LOCAL, "تقسيط بنكي 0%", "توصيل مجاني", "جديد ضمان محلي", "https://www.amazon.eg/s?k=samsung+s24+ultra"),
                PriceOffer("dream2000", 53500, 0, true, WarrantyType.AGENT, "فاليو • حالاً", "استلام فوري", "جديد ضمان الوكيل", "https://www.dream2000.com/ar/catalogsearch/result/?q=s24+ultra"),
                PriceOffer("dubaiphone", 54200, 0, true, WarrantyType.AGENT, "سهولة حتى 18 شهر", "خلال 24 ساعة", "جديد ضمان محلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=s24+ultra"),
                PriceOffer("btech", 56999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=s24+ultra"),
                PriceOffer("sharaf_dg", 55499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=samsung+s24+ultra"),
                PriceOffer("twob", 57400, 60, false, WarrantyType.AGENT, "فاليو • أمان", "غير متوفر مؤقتاً", "جديد", "https://2b.com.eg/ar/catalogsearch/result/?q=s24+ultra")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 59000),
                PricePoint("أغسطس", 57200),
                PricePoint("سبتمبر", 55400),
                PricePoint("أكتوبر", 54100),
                PricePoint("نوفمبر", 52800),
                PricePoint("ديسمبر", 51499)
            )
        ),
        ElectronicDevice(
            id = "samsung_a55",
            nameAr = "سامسونج جالاكسي A55 5G",
            nameEn = "Samsung Galaxy A55 5G",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "سامسونج a55 ايه 55 متوسط samsung galaxy a55 5g",
            category = DeviceCategory.PHONES,
            variantLabelAr = "8 جيجا رام • 256 جيجا",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.6,
            reviewCount = 874,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "6.6 بوصة Super AMOLED • 120Hz",
                processorAr = "Exynos 1480 (4 نانومتر)",
                memoryAr = "8 جيجا رام • 256 جيجا تخزين",
                cameraAr = "خلفية 50+12+5 ميجا • أمامية 32 ميجا",
                batteryAr = "5000 مللي أمبير • شحن 25 واط",
                osAr = "Android 14",
                extraAr = "مقاوم للماء IP67 • ظهر زجاجي وفريم معدن"
            ),
            offers = listOf(
                PriceOffer("amazon_eg", 18450, 0, true, WarrantyType.LOCAL, "تقسيط بنكي 6 شهور", "توصيل غداً", "جديد ضمان محلي", "https://www.amazon.eg/s?k=samsung+galaxy+a55"),
                PriceOffer("dubaiphone", 18650, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=samsung+a55"),
                PriceOffer("dream2000", 18899, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "استلام من الفرع", "جديد ضمان الوكيل", "https://www.dream2000.com/ar/catalogsearch/result/?q=samsung+a55"),
                PriceOffer("noon_eg", 19100, 0, true, WarrantyType.LOCAL, "فاليو", "توصيل سريع", "جديد", "https://www.noon.com/egypt-ar/search/?q=samsung+a55"),
                PriceOffer("raya", 19650, 35, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=samsung+a55"),
                PriceOffer("btech", 20499, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال يومين", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=samsung+a55"),
                PriceOffer("jumia_eg", 20800, 45, true, WarrantyType.LOCAL, "فاليو", "خلال 3 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=samsung+a55")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 21500),
                PricePoint("أغسطس", 20900),
                PricePoint("سبتمبر", 20300),
                PricePoint("أكتوبر", 19700),
                PricePoint("نوفمبر", 19100),
                PricePoint("ديسمبر", 18450)
            )
        ),
        ElectronicDevice(
            id = "redmi_note_13_pro",
            nameAr = "شاومي ريدمي نوت 13 برو",
            nameEn = "Xiaomi Redmi Note 13 Pro 4G",
            brandAr = "شاومي",
            brandEn = "Xiaomi",
            searchKeywords = "شاومي ريدمي نوت 13 برو xiaomi redmi note 13 pro اقتصادي",
            category = DeviceCategory.PHONES,
            variantLabelAr = "8 جيجا رام • 256 جيجا",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.5,
            reviewCount = 631,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "6.67 بوصة AMOLED • 120Hz",
                processorAr = "MediaTek Helio G99-Ultra",
                memoryAr = "8 جيجا رام • 256 جيجا تخزين",
                cameraAr = "خلفية 200+8+2 ميجا • أمامية 16 ميجا",
                batteryAr = "5000 مللي أمبير • شحن سريع 67 واط",
                osAr = "Android 13 • HyperOS",
                extraAr = "بصمة أسفل الشاشة • شاحن داخل العلبة"
            ),
            offers = listOf(
                PriceOffer("jumia_eg", 12299, 40, true, WarrantyType.LOCAL, "فاليو", "خلال 2-3 أيام", "جديد ضمان محلي", "https://www.jumia.com.eg/ar/catalog/?q=redmi+note+13+pro"),
                PriceOffer("dubaiphone", 12450, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=redmi+note+13+pro"),
                PriceOffer("dream2000", 12550, 0, true, WarrantyType.AGENT, "سهولة • حالاً", "استلام فوري", "جديد ضمان الوكيل", "https://www.dream2000.com/ar/catalogsearch/result/?q=redmi+note+13+pro"),
                PriceOffer("amazon_eg", 12800, 0, true, WarrantyType.LOCAL, "تقسيط بنكي", "توصيل غداً", "جديد", "https://www.amazon.eg/s?k=redmi+note+13+pro"),
                PriceOffer("noon_eg", 12950, 0, true, WarrantyType.LOCAL, "فاليو", "توصيل سريع", "جديد", "https://www.noon.com/egypt-ar/search/?q=redmi+note+13+pro"),
                PriceOffer("btech", 13799, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=redmi+note+13+pro")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 14600),
                PricePoint("أغسطس", 14200),
                PricePoint("سبتمبر", 13700),
                PricePoint("أكتوبر", 13250),
                PricePoint("نوفمبر", 12800),
                PricePoint("ديسمبر", 12299)
            )
        ),
        ElectronicDevice(
            id = "iphone_15",
            nameAr = "آيفون 15",
            nameEn = "iPhone 15",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ايفون 15 عادي apple iphone 15 usb c",
            category = DeviceCategory.PHONES,
            variantLabelAr = "128 جيجا • أسود",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.7,
            reviewCount = 528,
            releaseYear = 2023,
            specs = DeviceSpec(
                screenAr = "6.1 بوصة Super Retina XDR",
                processorAr = "Apple A16 Bionic",
                memoryAr = "6 جيجا رام • 128 جيجا تخزين",
                cameraAr = "خلفية 48+12 ميجا • أمامية 12 ميجا",
                batteryAr = "3349 مللي أمبير • منفذ USB-C",
                osAr = "iOS 18",
                extraAr = "الجزيرة التفاعلية Dynamic Island • IP68"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 38999, 0, true, WarrantyType.INTERNATIONAL, "فاليو", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=iphone+15"),
                PriceOffer("noon_eg", 39950, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=iphone+15"),
                PriceOffer("dream2000", 40800, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "استلام فوري", "جديد ضمان محلي", "https://www.dream2000.com/ar/catalogsearch/result/?q=iphone+15"),
                PriceOffer("amazon_eg", 41250, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=iphone+15"),
                PriceOffer("btech", 43499, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=iphone+15")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 45200),
                PricePoint("أغسطس", 44100),
                PricePoint("سبتمبر", 42500),
                PricePoint("أكتوبر", 41300),
                PricePoint("نوفمبر", 39900),
                PricePoint("ديسمبر", 38999)
            )
        ),
        ElectronicDevice(
            id = "oppo_reno_12_5g",
            nameAr = "أوبو رينو 12 5G",
            nameEn = "Oppo Reno 12 5G",
            brandAr = "أوبو",
            brandEn = "Oppo",
            searchKeywords = "اوبو رينو 12 5g oppo reno 12",
            category = DeviceCategory.PHONES,
            variantLabelAr = "12 جيجا رام • 256 جيجا",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.6,
            reviewCount = 294,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "6.7 بوصة AMOLED منحنية • 120Hz",
                processorAr = "Dimensity 7300-Energy",
                memoryAr = "12 جيجا رام • 256 جيجا تخزين",
                cameraAr = "خلفية 50+8+2 ميجا • أمامية 32 ميجا",
                batteryAr = "5000 مللي أمبير • شحن 80 واط",
                osAr = "Android 14 • ColorOS",
                extraAr = "مزايا تصوير ذكية • شحن سريع جداً"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 21299, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=oppo+reno+12"),
                PriceOffer("dream2000", 21499, 0, true, WarrantyType.AGENT, "سهولة • فاليو", "استلام فوري", "جديد ضمان الوكيل", "https://www.dream2000.com/ar/catalogsearch/result/?q=reno+12"),
                PriceOffer("raya", 21900, 0, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=reno+12"),
                PriceOffer("amazon_eg", 22150, 0, true, WarrantyType.LOCAL, "تقسيط بنكي", "توصيل غداً", "جديد", "https://www.amazon.eg/s?k=oppo+reno+12"),
                PriceOffer("btech", 22999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال يومين", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=reno+12"),
                PriceOffer("noon_eg", 23200, 0, true, WarrantyType.LOCAL, "فاليو", "توصيل سريع", "جديد", "https://www.noon.com/egypt-ar/search/?q=oppo+reno+12")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 24200),
                PricePoint("أغسطس", 23800),
                PricePoint("سبتمبر", 23100),
                PricePoint("أكتوبر", 22600),
                PricePoint("نوفمبر", 22000),
                PricePoint("ديسمبر", 21299)
            )
        ),
        ElectronicDevice(
            id = "realme_12_pro_plus",
            nameAr = "ريلمي 12 برو بلس",
            nameEn = "Realme 12 Pro+",
            brandAr = "ريلمي",
            brandEn = "Realme",
            searchKeywords = "ريلمي 12 برو بلس realme 12 pro plus كاميرا زوم",
            category = DeviceCategory.PHONES,
            variantLabelAr = "12 جيجا رام • 512 جيجا",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.5,
            reviewCount = 247,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "6.7 بوصة AMOLED • 120Hz",
                processorAr = "Snapdragon 7s Gen 2",
                memoryAr = "12 جيجا رام • 512 جيجا تخزين",
                cameraAr = "خلفية 50+64 بيريسكوب+8 • أمامية 32",
                batteryAr = "5000 مللي أمبير • شحن 67 واط",
                osAr = "Android 14 • Realme UI",
                extraAr = "زوم بصري 3x • ظهر جلد فاخر"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 19750, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=realme+12+pro+plus"),
                PriceOffer("noon_eg", 19899, 0, true, WarrantyType.LOCAL, "فاليو", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=realme+12+pro+plus"),
                PriceOffer("amazon_eg", 20300, 0, true, WarrantyType.LOCAL, "تقسيط بنكي", "توصيل مجاني", "جديد ضمان محلي", "https://www.amazon.eg/s?k=realme+12+pro+plus"),
                PriceOffer("dream2000", 20750, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "استلام فوري", "جديد ضمان الوكيل", "https://www.dream2000.com/ar/catalogsearch/result/?q=realme+12+pro+plus"),
                PriceOffer("jumia_eg", 21400, 40, true, WarrantyType.LOCAL, "فاليو", "خلال 3 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=realme+12+pro+plus")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 22900),
                PricePoint("أغسطس", 22300),
                PricePoint("سبتمبر", 21600),
                PricePoint("أكتوبر", 21000),
                PricePoint("نوفمبر", 20450),
                PricePoint("ديسمبر", 19750)
            )
        ),
        ElectronicDevice(
            id = "macbook_air_m3",
            nameAr = "ماك بوك إير M3",
            nameEn = "MacBook Air 13\" M3",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ماك بوك اير m3 apple macbook air لابتوب",
            category = DeviceCategory.LAPTOPS,
            variantLabelAr = "8 جيجا • 256 جيجا SSD • 13.6 بوصة",
            imageRes = R.drawable.img_laptop_pro,
            rating = 4.9,
            reviewCount = 316,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "13.6 بوصة Liquid Retina • 500 nits",
                processorAr = "Apple M3 (8 أنوية)",
                memoryAr = "8 جيجا موحدة • 256 جيجا SSD",
                cameraAr = "كاميرا FaceTime HD 1080p",
                batteryAr = "حتى 18 ساعة تشغيل • MagSafe 3",
                osAr = "macOS Sequoia",
                extraAr = "وزن 1.24 كجم • تصميم بدون مروحة صامت"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 58499, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=macbook+air+m3"),
                PriceOffer("twob", 58999, 0, true, WarrantyType.LOCAL, "فاليو • أمان", "توصيل خلال 48 ساعة", "جديد ضمان محلي", "https://2b.com.eg/ar/catalogsearch/result/?q=macbook+air+m3"),
                PriceOffer("amazon_eg", 59750, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=macbook+air+m3"),
                PriceOffer("noon_eg", 60900, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=macbook+air+m3"),
                PriceOffer("btech", 63500, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 2-3 أيام", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=macbook+air+m3"),
                PriceOffer("sharaf_dg", 61999, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=macbook+air+m3"),
                PriceOffer("raya", 64200, 75, true, WarrantyType.AGENT, "تقسيط راية", "خلال 3 أيام", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=macbook+air+m3")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 66500),
                PricePoint("أغسطس", 65200),
                PricePoint("سبتمبر", 63800),
                PricePoint("أكتوبر", 62100),
                PricePoint("نوفمبر", 60400),
                PricePoint("ديسمبر", 58499)
            )
        ),
        ElectronicDevice(
            id = "lenovo_loq_15",
            nameAr = "لينوفو LOQ 15 للألعاب",
            nameEn = "Lenovo LOQ 15 Gaming",
            brandAr = "لينوفو",
            brandEn = "Lenovo",
            searchKeywords = "لينوفو لابتوب العاب lenovo loq rtx 4050 gaming",
            category = DeviceCategory.LAPTOPS,
            variantLabelAr = "Core i5-13450HX • RTX 4050 • 16GB",
            imageRes = R.drawable.img_laptop_pro,
            rating = 4.7,
            reviewCount = 204,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "15.6 بوصة FHD IPS • 144Hz",
                processorAr = "Intel Core i5-13450HX + RTX 4050 6GB",
                memoryAr = "16 جيجا DDR5 • 512 جيجا SSD",
                cameraAr = "كاميرا HD مع غطاء خصوصية",
                batteryAr = "60 واط/ساعة • شحن سريع",
                osAr = "FreeDOS / Windows 11",
                extraAr = "تبريد مزدوج • كيبورد بإضاءة خلفية"
            ),
            offers = listOf(
                PriceOffer("twob", 41999, 0, true, WarrantyType.LOCAL, "فاليو • أمان", "توصيل سريع", "جديد ضمان الوكيل", "https://2b.com.eg/ar/catalogsearch/result/?q=lenovo+loq"),
                PriceOffer("amazon_eg", 42700, 0, true, WarrantyType.LOCAL, "تقسيط بنكي 0%", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=lenovo+loq+rtx+4050"),
                PriceOffer("noon_eg", 43500, 0, true, WarrantyType.LOCAL, "فاليو", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=lenovo+loq"),
                PriceOffer("raya", 44800, 60, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=lenovo+loq"),
                PriceOffer("btech", 46499, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 3 أيام", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=lenovo+loq")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 47800),
                PricePoint("أغسطس", 46900),
                PricePoint("سبتمبر", 45500),
                PricePoint("أكتوبر", 44200),
                PricePoint("نوفمبر", 43100),
                PricePoint("ديسمبر", 41999)
            )
        ),
        ElectronicDevice(
            id = "dell_inspiron_15",
            nameAr = "ديل إنسبايرون 15 3520",
            nameEn = "Dell Inspiron 15 3520",
            brandAr = "ديل",
            brandEn = "Dell",
            searchKeywords = "ديل لابتوب دراسة شغل dell inspiron 15 core i5",
            category = DeviceCategory.LAPTOPS,
            variantLabelAr = "Core i5-1235U • 8GB • 512GB SSD",
            imageRes = R.drawable.img_laptop_pro,
            rating = 4.4,
            reviewCount = 342,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "15.6 بوصة FHD • 120Hz",
                processorAr = "Intel Core i5-1235U (10 أنوية)",
                memoryAr = "8 جيجا DDR4 • 512 جيجا SSD",
                cameraAr = "كاميرا HD 720p",
                batteryAr = "41 واط/ساعة • شحن ExpressCharge",
                osAr = "Ubuntu / Windows",
                extraAr = "مناسب للطلاب والعمل المكتبي • لوحة أرقام"
            ),
            offers = listOf(
                PriceOffer("jumia_eg", 23499, 55, true, WarrantyType.LOCAL, "فاليو", "خلال 3 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=dell+inspiron+3520"),
                PriceOffer("twob", 23950, 0, true, WarrantyType.AGENT, "فاليو • أمان", "استلام فوري", "جديد ضمان الوكيل", "https://2b.com.eg/ar/catalogsearch/result/?q=dell+3520"),
                PriceOffer("amazon_eg", 24200, 0, true, WarrantyType.LOCAL, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=dell+inspiron+3520"),
                PriceOffer("btech", 25600, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=dell+3520")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 26800),
                PricePoint("أغسطس", 26100),
                PricePoint("سبتمبر", 25400),
                PricePoint("أكتوبر", 24800),
                PricePoint("نوفمبر", 24000),
                PricePoint("ديسمبر", 23499)
            )
        ),
        ElectronicDevice(
            id = "ipad_air_m2",
            nameAr = "آيباد إير 11 بوصة M2",
            nameEn = "iPad Air 11\" M2",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ايباد اير m2 تابلت apple ipad air",
            category = DeviceCategory.TABLETS,
            variantLabelAr = "128 جيجا • واي فاي",
            imageRes = R.drawable.img_laptop_pro,
            rating = 4.8,
            reviewCount = 178,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "11 بوصة Liquid Retina IPS",
                processorAr = "Apple M2",
                memoryAr = "8 جيجا رام • 128 جيجا تخزين",
                cameraAr = "خلفية 12 ميجا • أمامية أفقية 12 ميجا",
                batteryAr = "حتى 10 ساعات استخدام متواصل",
                osAr = "iPadOS 18",
                extraAr = "يدعم Apple Pencil Pro • Touch ID"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 31999, 0, true, WarrantyType.INTERNATIONAL, "فاليو", "خلال 24 ساعة", "جديد", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=ipad+air+m2"),
                PriceOffer("noon_eg", 32800, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=ipad+air+m2"),
                PriceOffer("amazon_eg", 33400, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=ipad+air+m2"),
                PriceOffer("twob", 34900, 0, true, WarrantyType.AGENT, "أمان • فاليو", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://2b.com.eg/ar/catalogsearch/result/?q=ipad+air+m2")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 36200),
                PricePoint("أغسطس", 35400),
                PricePoint("سبتمبر", 34500),
                PricePoint("أكتوبر", 33700),
                PricePoint("نوفمبر", 32800),
                PricePoint("ديسمبر", 31999)
            )
        ),
        ElectronicDevice(
            id = "tab_s9_fe",
            nameAr = "سامسونج جالاكسي تاب S9 FE",
            nameEn = "Samsung Galaxy Tab S9 FE",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "تابلت سامسونج s9 fe قلم للدراسة samsung galaxy tab",
            category = DeviceCategory.TABLETS,
            variantLabelAr = "6 جيجا • 128 جيجا • واي فاي",
            imageRes = R.drawable.img_laptop_pro,
            rating = 4.6,
            reviewCount = 219,
            releaseYear = 2023,
            specs = DeviceSpec(
                screenAr = "10.9 بوصة LCD • 90Hz",
                processorAr = "Exynos 1380",
                memoryAr = "6 جيجا رام • 128 جيجا تخزين",
                cameraAr = "خلفية 8 ميجا • أمامية 12 ميجا",
                batteryAr = "8000 مللي أمبير • شحن 45 واط",
                osAr = "Android 14 • One UI",
                extraAr = "قلم S Pen مرفق مجاناً • مقاوم للماء IP68"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 18750, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=tab+s9+fe"),
                PriceOffer("amazon_eg", 18999, 0, true, WarrantyType.LOCAL, "تقسيط بنكي", "توصيل مجاني", "جديد ضمان محلي", "https://www.amazon.eg/s?k=galaxy+tab+s9+fe"),
                PriceOffer("noon_eg", 19450, 0, true, WarrantyType.LOCAL, "فاليو", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=tab+s9+fe"),
                PriceOffer("raya", 20300, 35, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=tab+s9+fe"),
                PriceOffer("btech", 21499, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال يومين", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=tab+s9+fe")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 22400),
                PricePoint("أغسطس", 21900),
                PricePoint("سبتمبر", 21200),
                PricePoint("أكتوبر", 20500),
                PricePoint("نوفمبر", 19700),
                PricePoint("ديسمبر", 18750)
            )
        ),
        ElectronicDevice(
            id = "airpods_pro_2",
            nameAr = "آبل إيربودز برو 2",
            nameEn = "AirPods Pro (2nd Gen) USB-C",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ايربودز برو 2 سماعة apple airpods pro usb c عزل ضوضاء",
            category = DeviceCategory.AUDIO,
            variantLabelAr = "منفذ USB-C • عزل ضوضاء نشط",
            imageRes = R.drawable.img_accessories,
            rating = 4.9,
            reviewCount = 672,
            releaseYear = 2023,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "—",
                processorAr = "شريحة Apple H2",
                memoryAr = "علبة شحن MagSafe بمكبر صوت",
                cameraAr = "—",
                batteryAr = "حتى 6 ساعات (30 ساعة بالعلبة)",
                osAr = "تعمل مع iOS و Android",
                extraAr = "عزل ضوضاء ANC فائق • صوت تكيفي • IP54"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 11850, 0, true, WarrantyType.INTERNATIONAL, "فاليو", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=airpods+pro+2"),
                PriceOffer("noon_eg", 12299, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=airpods+pro+2"),
                PriceOffer("amazon_eg", 12650, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=airpods+pro+2"),
                PriceOffer("dream2000", 13100, 0, true, WarrantyType.AGENT, "سهولة", "استلام فوري", "جديد ضمان الوكيل", "https://www.dream2000.com/ar/catalogsearch/result/?q=airpods+pro+2"),
                PriceOffer("btech", 13799, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال يومين", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=airpods+pro+2")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 14200),
                PricePoint("أغسطس", 13900),
                PricePoint("سبتمبر", 13400),
                PricePoint("أكتوبر", 12950),
                PricePoint("نوفمبر", 12400),
                PricePoint("ديسمبر", 11850)
            )
        ),
        ElectronicDevice(
            id = "galaxy_watch_7",
            nameAr = "سامسونج جالاكسي واتش 7",
            nameEn = "Samsung Galaxy Watch 7",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "ساعة ذكية سامسونج واتش 7 samsung galaxy watch 7",
            category = DeviceCategory.WATCHES,
            variantLabelAr = "مقاس 44 مم • بلوتوث",
            imageRes = R.drawable.img_accessories,
            rating = 4.6,
            reviewCount = 158,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "1.5 بوصة Super AMOLED • زجاج سافاير",
                processorAr = "Exynos W1000 (3 نانومتر)",
                memoryAr = "2 جيجا رام • 32 جيجا تخزين",
                cameraAr = "—",
                batteryAr = "425 مللي أمبير • شحن مغناطيسي",
                osAr = "Wear OS 5",
                extraAr = "GPS مزدوج التردد • قياس نبض ونوم متقدم"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 11350, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=galaxy+watch+7"),
                PriceOffer("noon_eg", 11499, 0, true, WarrantyType.LOCAL, "فاليو", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=galaxy+watch+7"),
                PriceOffer("amazon_eg", 11850, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=galaxy+watch+7"),
                PriceOffer("raya", 12400, 35, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=galaxy+watch+7"),
                PriceOffer("btech", 12999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال يومين", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=galaxy+watch+7")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 13600),
                PricePoint("أغسطس", 13200),
                PricePoint("سبتمبر", 12800),
                PricePoint("أكتوبر", 12350),
                PricePoint("نوفمبر", 11900),
                PricePoint("ديسمبر", 11350)
            )
        )
    ) + AppliancesAndGamingCatalog.devices +
        ExtendedAppliancesCatalog.devices +
        ExtendedElectronicsCatalog.devices

    fun getDeviceById(id: String): ElectronicDevice? = devices.find { it.id == id }
}
