package com.example.data.catalog

import com.example.R
import com.example.data.model.DeviceCategory
import com.example.data.model.DeviceSpec
import com.example.data.model.ElectronicDevice
import com.example.data.model.PriceOffer
import com.example.data.model.PricePoint
import com.example.data.model.WarrantyType

internal object ExtendedAppliancesCatalog {

    private fun stdHistory(current: Int, step: Int = 650): List<PricePoint> = listOf(
        PricePoint("يوليو", current + step * 5),
        PricePoint("أغسطس", current + step * 4),
        PricePoint("سبتمبر", current + step * 3),
        PricePoint("أكتوبر", current + step * 2),
        PricePoint("نوفمبر", current + step),
        PricePoint("ديسمبر", current)
    )

    val devices: List<ElectronicDevice> = listOf(
        // ==================== ثلاجات إضافية ====================
        ElectronicDevice(
            id = "fresh_fridge_470",
            nameAr = "ثلاجة فريش هامر ديجيتال 470 لتر",
            nameEn = "Fresh FNT-D470KB Hammer Inverter",
            brandAr = "فريش",
            brandEn = "Fresh",
            searchKeywords = "ثلاجة تلاجه فريش هامر 470 لتر ديجيتال نوفروست انفرتر fresh fridge",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "18 قدم • نوفروست • زجاجي أسود",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.7,
            reviewCount = 312,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "470 لتر (18 قدم) • بابين",
                processorAr = "موتور تروبيكال موفر للطاقة",
                memoryAr = "واجهة زجاج أسود • شاشة ديجيتال باللمس",
                cameraAr = "تبريد نوفروست • فلتر Ion Plasma ضد البكتيريا",
                batteryAr = "فئة كفاءة الطاقة A • إضاءة LED داخلية",
                osAr = "ضمان فريش مصر 10 سنوات",
                extraAr = "صانع ثلج • درج خضروات بحفظ الرطوبة • أرفف بايركس"
            ),
            offers = listOf(
                PriceOffer("fresh_eg", 28499, 0, true, WarrantyType.AGENT, "تقسيط بنكي • ضمان فريش", "توصيل مباشر 2-4 أيام", "جديد من متجر فريش الرسمي", "https://fresh.com.eg"),
                PriceOffer("raneen", 28999, 120, true, WarrantyType.AGENT, "تقسيط رنين • فاليو", "خلال 3 أيام", "جديد ضمان فريش", "https://www.raneen.com/ar/catalogsearch/result/?q=ثلاجة+فريش+470"),
                PriceOffer("ustores_eg", 29450, 100, true, WarrantyType.AGENT, "تقسيط بنكي • بدون مقدم", "خلال 3 أيام", "جديد ضمان فريش", "https://ustoreseg.com/search?q=fresh+fridge"),
                PriceOffer("btech", 29999, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان فريش", "https://btech.com/ar/catalogsearch/result/?q=fresh+fridge+470"),
                PriceOffer("amazon_eg", 30600, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=fresh+fridge+470l")
            ),
            priceHistory6M = stdHistory(28499, 700)
        ),
        ElectronicDevice(
            id = "toshiba_fridge_14",
            nameAr = "ثلاجة توشيبا نوفروست 355 لتر",
            nameEn = "Toshiba GR-EF40P-T-SL 14 cu.ft",
            brandAr = "توشيبا",
            brandEn = "Toshiba",
            searchKeywords = "ثلاجة تلاجه توشيبا 14 قدم 355 لتر نوفروست العربي toshiba fridge",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "14 قدم • نوفروست • سيلفر",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.7,
            reviewCount = 495,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "355 لتر (14 قدم) • بابين",
                processorAr = "موتور تروبيكال صامت وعالي التحمل",
                memoryAr = "ستانلس سيلفر بمقابض أنيقة",
                cameraAr = "نوفروست • فلتر Ag+ Bio منقي للروائح",
                batteryAr = "فئة كفاءة الطاقة A",
                osAr = "ضمان العربي جروب 10 سنوات شامل",
                extraAr = "حفظ البرودة حتى 6 ساعات • درج خضروات واسع"
            ),
            offers = listOf(
                PriceOffer("elaraby", 22499, 0, true, WarrantyType.AGENT, "فاليو • تقسيط بنكي", "خلال 2-3 أيام", "جديد ضمان العربي", "https://www.elarabygroup.com/ar/catalogsearch/result/?q=toshiba+gr-ef40p"),
                PriceOffer("raneen", 22950, 100, true, WarrantyType.AGENT, "تقسيط رنين • سهولة", "خلال 3 أيام", "جديد ضمان العربي", "https://www.raneen.com/ar/catalogsearch/result/?q=ثلاجة+توشيبا+355"),
                PriceOffer("ustores_eg", 23299, 90, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد ضمان العربي", "https://ustoreseg.com/search?q=toshiba+fridge+355"),
                PriceOffer("btech", 23799, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان العربي", "https://btech.com/ar/catalogsearch/result/?q=toshiba+fridge+355"),
                PriceOffer("jumia_eg", 24400, 120, true, WarrantyType.AGENT, "فاليو", "خلال 3-4 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=ثلاجة+توشيبا")
            ),
            priceHistory6M = stdHistory(22499, 550)
        ),
        ElectronicDevice(
            id = "beko_fridge_430",
            nameAr = "ثلاجة بيكو إنفرتر نوفروست 430 لتر",
            nameEn = "Beko GN1416231 / RDNE430E ProSmart",
            brandAr = "بيكو",
            brandEn = "Beko",
            searchKeywords = "ثلاجة تلاجه بيكو انفرتر 430 لتر نوفروست beko fridge prosmart",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "16 قدم • ديجيتال • ستانلس مقاوم للبصمات",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.6,
            reviewCount = 184,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "430 لتر • بابين عريضين",
                processorAr = "محرك ProSmart Inverter هادئ واقتصادي",
                memoryAr = "ستانلس مصقول مقاوم للبصمات • شاشة LED",
                cameraAr = "تقنية NeoFrost للتبريد المزدوج المنفصل",
                batteryAr = "فئة كفاءة الطاقة A+",
                osAr = "ضمان بيكو مصر 5 سنوات",
                extraAr = "إضاءة HarvestFresh لحفظ فيتامينات الخضار"
            ),
            offers = listOf(
                PriceOffer("sharaf_dg", 31499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0% • فاليو", "خلال 2-3 أيام", "جديد ضمان بيكو", "https://egypt.sharafdg.com/?q=beko+fridge+430"),
                PriceOffer("btech", 32299, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=beko+fridge+430"),
                PriceOffer("ustores_eg", 32700, 100, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد ضمان الوكيل", "https://ustoreseg.com/search?q=beko+fridge"),
                PriceOffer("amazon_eg", 33100, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=beko+fridge+430")
            ),
            priceHistory6M = stdHistory(31499, 750)
        ),
        ElectronicDevice(
            id = "zanussi_fridge_370",
            nameAr = "ثلاجة زانوسي جراند نوفروست 370 لتر",
            nameEn = "Zanussi ZRT370 Grand NoFrost",
            brandAr = "زانوسي",
            brandEn = "Zanussi",
            searchKeywords = "ثلاجة تلاجه زانوسي جراند 370 لتر نوفروست zanussi fridge",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "370 لتر • نوفروست • فضي",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.5,
            reviewCount = 247,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "370 لتر • مناسبة للأسر المتوسطة",
                processorAr = "كمبروسور تروبيكال مستقر",
                memoryAr = "لون فضي مط • أرفف زجاج قابلة للتعديل",
                cameraAr = "نوفروست + تدفق هواء متعدد MultiFlow",
                batteryAr = "فئة كفاءة الطاقة A",
                osAr = "ضمان زانوسي / إلكترولوكس مصر 10 سنوات",
                extraAr = "درج خضار ضخم • عزل حراري قوي"
            ),
            offers = listOf(
                PriceOffer("raneen", 23499, 100, true, WarrantyType.AGENT, "تقسيط رنين • أمان", "خلال 3 أيام", "جديد ضمان زانوسي", "https://www.raneen.com/ar/catalogsearch/result/?q=ثلاجة+زانوسي+370"),
                PriceOffer("btech", 24250, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=zanussi+fridge+370"),
                PriceOffer("ustores_eg", 24600, 100, true, WarrantyType.AGENT, "تقسيط بنكي • بدون مقدم", "خلال 3 أيام", "جديد", "https://ustoreseg.com/search?q=zanussi+fridge"),
                PriceOffer("noon_eg", 25200, 120, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 3 أيام", "جديد", "https://www.noon.com/egypt-ar/search/?q=ثلاجة+زانوسي")
            ),
            priceHistory6M = stdHistory(23499, 600)
        ),
        ElectronicDevice(
            id = "unionaire_fridge_370",
            nameAr = "ثلاجة يونيون إير ميجا نوفروست 370 لتر",
            nameEn = "Unionaire Mega URN-420 NoFrost",
            brandAr = "يونيون إير",
            brandEn = "Unionaire",
            searchKeywords = "ثلاجة تلاجه يونيون اير ميجا 370 لتر نوفروست يو ستورز unionaire fridge",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "370 لتر • ديجيتال • أسود ميتاليك",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.4,
            reviewCount = 203,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "370 لتر • بابين بتصميم عصري",
                processorAr = "كمبروسور موفر يعمل بكفاءة في الحرارة العالية",
                memoryAr = "أسود ميتاليك • تحكم رقمي خارجي",
                cameraAr = "نوفروست كامل • فلتر مضاد للروائح",
                batteryAr = "فئة كفاءة الطاقة A",
                osAr = "ضمان يونيون إير مصر 10 سنوات",
                extraAr = "سعر اقتصادي منافس • متوفرة بمعارض يو ستورز"
            ),
            offers = listOf(
                PriceOffer("ustores_eg", 19999, 0, true, WarrantyType.AGENT, "تقسيط بنكي • عروض بدون مقدم", "توصيل خلال 2-3 أيام", "جديد ضمان يونيون إير", "https://ustoreseg.com/search?q=unionaire+fridge"),
                PriceOffer("raneen", 20650, 120, true, WarrantyType.AGENT, "تقسيط رنين • سهولة", "خلال 3 أيام", "جديد ضمان الوكيل", "https://www.raneen.com/ar/catalogsearch/result/?q=ثلاجة+يونيون+اير"),
                PriceOffer("btech", 21299, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=unionaire+fridge"),
                PriceOffer("jumia_eg", 21800, 140, true, WarrantyType.AGENT, "فاليو", "خلال 3-5 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=ثلاجة+يونيون+اير")
            ),
            priceHistory6M = stdHistory(19999, 500)
        ),

        // ==================== غسالات إضافية ====================
        ElectronicDevice(
            id = "fresh_washer_top_10kg",
            nameAr = "غسالة فريش فوق أوتوماتيك 10 كيلو",
            nameEn = "Fresh FTM10M Top Load 10kg",
            brandAr = "فريش",
            brandEn = "Fresh",
            searchKeywords = "غسالة غساله فريش فوق اوتوماتيك 10 كيلو fresh washer top load",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "10 كجم • تحميل علوي • باب هيدروليك",
            imageRes = R.drawable.img_washer_front,
            rating = 4.5,
            reviewCount = 338,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "سعة 10 كيلو جرام",
                processorAr = "محرك قوي بتدفق مياه دوامي",
                memoryAr = "باب زجاج هيدروليك • جسم سيلفر غامق",
                cameraAr = "حلة ستانلس • فلتر نسالة سهل الفك",
                batteryAr = "فئة كفاءة الطاقة A",
                osAr = "ضمان فريش مصر الرسمي 5 سنوات",
                extraAr = "مدخل مياه ساخن وبارد • قفل أطفال"
            ),
            offers = listOf(
                PriceOffer("fresh_eg", 12499, 0, true, WarrantyType.AGENT, "تقسيط بنكي • ضمان فريش", "توصيل مباشر 2-4 أيام", "جديد من متجر فريش الرسمي", "https://fresh.com.eg"),
                PriceOffer("raneen", 12850, 90, true, WarrantyType.AGENT, "تقسيط رنين • أمان", "خلال 3 أيام", "جديد ضمان فريش", "https://www.raneen.com/ar/catalogsearch/result/?q=غسالة+فريش+10+كيلو"),
                PriceOffer("ustores_eg", 13199, 80, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد", "https://ustoreseg.com/search?q=fresh+washer"),
                PriceOffer("btech", 13499, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=fresh+washer+10kg")
            ),
            priceHistory6M = stdHistory(12499, 400)
        ),
        ElectronicDevice(
            id = "lg_washer_10_5kg",
            nameAr = "غسالة إل جي إنفرتر بالمجفف 10.5/7 كيلو",
            nameEn = "LG F4V5RGP2T Washer Dryer 10.5/7kg",
            brandAr = "إل جي",
            brandEn = "LG",
            searchKeywords = "غسالة غساله مجفف ال جي 10.5 كيلو بخار انفرتر lg washer dryer",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "غسيل 10.5 كجم • تجفيف 7 كجم • AI DD",
            imageRes = R.drawable.img_washer_front,
            rating = 4.9,
            reviewCount = 216,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "غسيل 10.5 كجم • تجفيف 7 كجم • 1400 لفة",
                processorAr = "محرك AI DD Direct Drive بضمان 10 سنوات",
                memoryAr = "لون تيتان سيلفر • باب زجاج مقوى",
                cameraAr = "تعقيم بالبخار Steam+ • دورة غسيل وتجفيف سريعة",
                batteryAr = "فئة كفاءة طاقة ممتازة وموفرة للمياه",
                osAr = "ضمان إل جي مصر الرسمي",
                extraAr = "تطبيق ThinQ عبر Wi-Fi • مثالية للشقق دون منشر"
            ),
            offers = listOf(
                PriceOffer("lg_eg", 41999, 0, true, WarrantyType.AGENT, "تقسيط بنكي • ضمان إل جي مصر", "توصيل مباشر 2-4 أيام", "جديد من متجر إل جي الرسمي", "https://www.lg.com/eg_ar/washing-machines"),
                PriceOffer("sharaf_dg", 42499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0% • فاليو", "خلال 2-3 أيام", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=lg+washer+dryer"),
                PriceOffer("btech", 43500, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=lg+washer+dryer+10.5"),
                PriceOffer("ustores_eg", 43999, 100, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد", "https://ustoreseg.com/search?q=lg+washer+dryer")
            ),
            priceHistory6M = stdHistory(41999, 950)
        ),
        ElectronicDevice(
            id = "zanussi_washer_7kg",
            nameAr = "غسالة زانوسي بيرلا ماكس 7 كيلو",
            nameEn = "Zanussi Perla Max ZWF7240SX 7kg",
            brandAr = "زانوسي",
            brandEn = "Zanussi",
            searchKeywords = "غسالة غساله زانوسي بيرلا ماكس 7 كيلو فول اوتوماتيك zanussi washer",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "7 كجم • 1200 لفة • سيلفر",
            imageRes = R.drawable.img_washer_front,
            rating = 4.6,
            reviewCount = 421,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "سعة 7 كيلو جرام • 1200 لفة/دقيقة",
                processorAr = "محرك هادئ مع خاصية AutoAdjust",
                memoryAr = "لون سيلفر أنيق • شاشة ديجيتال",
                cameraAr = "برنامج تعقيم Hygiene • غسيل سريع 20 دقيقة",
                batteryAr = "فئة كفاءة الطاقة A+++",
                osAr = "ضمان زانوسي مصر 5 سنوات",
                extraAr = "أداء اقتصادي ممتاز للشقق الصغيرة والعرسان"
            ),
            offers = listOf(
                PriceOffer("raneen", 18499, 100, true, WarrantyType.AGENT, "تقسيط رنين • سهولة", "خلال 3 أيام", "جديد ضمان زانوسي", "https://www.raneen.com/ar/catalogsearch/result/?q=غسالة+زانوسي+7+كيلو"),
                PriceOffer("btech", 18999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=zanussi+washer+7kg"),
                PriceOffer("ustores_eg", 19350, 90, true, WarrantyType.AGENT, "تقسيط بنكي • بدون مقدم", "خلال 3 أيام", "جديد", "https://ustoreseg.com/search?q=zanussi+washer"),
                PriceOffer("amazon_eg", 19799, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=zanussi+washer+7kg")
            ),
            priceHistory6M = stdHistory(18499, 500)
        ),
        ElectronicDevice(
            id = "beko_washer_8kg",
            nameAr = "غسالة بيكو إنفرتر 8 كيلو بالبخار",
            nameEn = "Beko WTE8612XS SteamCure 8kg",
            brandAr = "بيكو",
            brandEn = "Beko",
            searchKeywords = "غسالة غساله بيكو 8 كيلو بخار انفرتر فول اوتوماتيك beko washer",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "8 كجم • 1200 لفة • SteamCure",
            imageRes = R.drawable.img_washer_front,
            rating = 4.6,
            reviewCount = 265,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "سعة 8 كيلو جرام • عصر 1200 لفة",
                processorAr = "موتور ProSmart Inverter هادئ",
                memoryAr = "باب أسود عريض • هيكل رمادي مط",
                cameraAr = "بخار SteamCure لتنعيم الملابس وإزالة البقع",
                batteryAr = "فئة كفاءة الطاقة A+++",
                osAr = "ضمان بيكو مصر 5 سنوات",
                extraAr = "دورة ضد الحساسية • اتصال بلوتوث HomeWhiz"
            ),
            offers = listOf(
                PriceOffer("sharaf_dg", 21499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 2-3 أيام", "جديد ضمان بيكو", "https://egypt.sharafdg.com/?q=beko+washer+8kg"),
                PriceOffer("btech", 21999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=beko+washer+8kg"),
                PriceOffer("ustores_eg", 22350, 90, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد", "https://ustoreseg.com/search?q=beko+washer"),
                PriceOffer("raya", 22800, 100, true, WarrantyType.AGENT, "تقسيط راية", "خلال 3 أيام", "جديد", "https://www.rayashop.com/ar/catalogsearch/result/?q=beko+washer")
            ),
            priceHistory6M = stdHistory(21499, 550)
        ),
        ElectronicDevice(
            id = "tornado_washer_10kg",
            nameAr = "غسالة تورنيدو فوق أوتوماتيك 10 كيلو",
            nameEn = "Tornado TWT-TL10G 10kg",
            brandAr = "تورنيدو",
            brandEn = "Tornado",
            searchKeywords = "غسالة غساله تورنيدو فوق اوتوماتيك 10 كيلو العربي tornado washer",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "10 كجم • تحميل علوي • سيلفر",
            imageRes = R.drawable.img_washer_front,
            rating = 4.6,
            reviewCount = 291,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "سعة 10 كيلو جرام",
                processorAr = "محرك قوي بمروحة ضخ مياه رباعية",
                memoryAr = "باب زجاج هيدروليك أسود شفاف",
                cameraAr = "حلة ستانلس • برامج تنظيف ذاتي وغسيل ثقيل",
                batteryAr = "فئة كفاءة الطاقة A • إغلاق تلقائي",
                osAr = "ضمان العربي جروب 5 سنوات شامل",
                extraAr = "سعر منافس مع خدمة ما بعد البيع من العربي"
            ),
            offers = listOf(
                PriceOffer("elaraby", 13299, 0, true, WarrantyType.AGENT, "فاليو • تقسيط بنكي", "خلال 2-3 أيام", "جديد ضمان العربي", "https://www.elarabygroup.com/ar/catalogsearch/result/?q=tornado+washer+10kg"),
                PriceOffer("raneen", 13650, 90, true, WarrantyType.AGENT, "تقسيط رنين • سهولة", "خلال 3 أيام", "جديد ضمان العربي", "https://www.raneen.com/ar/catalogsearch/result/?q=غسالة+تورنيدو+10+كيلو"),
                PriceOffer("ustores_eg", 13999, 80, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد", "https://ustoreseg.com/search?q=tornado+washer"),
                PriceOffer("amazon_eg", 14250, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=tornado+washer+10kg")
            ),
            priceHistory6M = stdHistory(13299, 400)
        ),

        // ==================== بوتاجازات إضافية ====================
        ElectronicDevice(
            id = "fresh_cooker_matrix",
            nameAr = "بوتاجاز فريش ماتريكس 5 شعلة 90×60",
            nameEn = "Fresh Matrix 90x60 Stainless",
            brandAr = "فريش",
            brandEn = "Fresh",
            searchKeywords = "بوتاجاز بوتجاز فريش ماتريكس 5 شعلة 90 60 fresh matrix cooker",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "5 شعلات • زجاج مراية • أمان كامل",
            imageRes = R.drawable.img_gas_cooker,
            rating = 4.7,
            reviewCount = 382,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "مقاس 90×60 سم • فرن كبير",
                processorAr = "5 شعلات غاز إيطالي ساباف",
                memoryAr = "ستانلس كامل • حوامل زهر عريضة متينة",
                cameraAr = "أمان كامل للشعلات والفرن + مروحة توزيع حرارة",
                batteryAr = "إشعال ذاتي + تايمر ديجيتال + شواية بالموتور",
                osAr = "ضمان فريش مصر الرسمي 5 سنوات",
                extraAr = "باب فرن زجاج مراية عاكس سهل التنظيف"
            ),
            offers = listOf(
                PriceOffer("fresh_eg", 16899, 0, true, WarrantyType.AGENT, "تقسيط بنكي • ضمان فريش", "توصيل مباشر 2-4 أيام", "جديد من متجر فريش الرسمي", "https://fresh.com.eg"),
                PriceOffer("raneen", 17200, 100, true, WarrantyType.AGENT, "تقسيط رنين • فاليو", "خلال 3 أيام", "جديد ضمان فريش", "https://www.raneen.com/ar/catalogsearch/result/?q=بوتاجاز+فريش+ماتريكس"),
                PriceOffer("ustores_eg", 17599, 90, true, WarrantyType.AGENT, "تقسيط بنكي • بدون مقدم", "خلال 3 أيام", "جديد", "https://ustoreseg.com/search?q=fresh+matrix"),
                PriceOffer("btech", 17999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=fresh+matrix+cooker")
            ),
            priceHistory6M = stdHistory(16899, 450)
        ),
        ElectronicDevice(
            id = "fresh_cooker_hammer",
            nameAr = "بوتاجاز فريش هامر ديجيتال 5 شعلة",
            nameEn = "Fresh Hammer Digital 90x60",
            brandAr = "فريش",
            brandEn = "Fresh",
            searchKeywords = "بوتاجاز بوتجاز فريش هامر ديجيتال 5 شعلة تاتش fresh hammer cooker",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "90×60 • شاشة تاتش • ساباف إيطالي",
            imageRes = R.drawable.img_gas_cooker,
            rating = 4.8,
            reviewCount = 294,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "مقاس 90×60 سم • سعة فرن فائقة",
                processorAr = "5 شعلات ساباف إيطالي بشعلة ثلاثية",
                memoryAr = "ستانلس ستيل ثقيل • حوامل زهر بالكامل",
                cameraAr = "أمان إيطالي كامل • مروحة تبريد + مروحة فرن",
                batteryAr = "إشعال ذاتي • لوحة تحكم ديجيتال باللمس",
                osAr = "ضمان فريش مصر الرسمي 5 سنوات",
                extraAr = "حافظة سفلية للتسخين • غطاء زجاج حراري"
            ),
            offers = listOf(
                PriceOffer("fresh_eg", 18499, 0, true, WarrantyType.AGENT, "تقسيط بنكي • ضمان فريش", "توصيل مباشر 2-4 أيام", "جديد من متجر فريش الرسمي", "https://fresh.com.eg"),
                PriceOffer("btech", 18999, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان فريش", "https://btech.com/ar/catalogsearch/result/?q=fresh+hammer+cooker"),
                PriceOffer("raneen", 19250, 120, true, WarrantyType.AGENT, "تقسيط رنين • سهولة", "خلال 3 أيام", "جديد", "https://www.raneen.com/ar/catalogsearch/result/?q=بوتاجاز+فريش+هامر"),
                PriceOffer("amazon_eg", 19600, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=fresh+hammer+cooker")
            ),
            priceHistory6M = stdHistory(18499, 500)
        ),
        ElectronicDevice(
            id = "unionaire_cooker_icook",
            nameAr = "بوتاجاز يونيون إير آي كوك برو 5 شعلة",
            nameEn = "Unionaire I-Cook Pro 90x60",
            brandAr = "يونيون إير",
            brandEn = "Unionaire",
            searchKeywords = "بوتاجاز بوتجاز يونيون اير اي كوك برو 5 شعلة يو ستورز unionaire icook cooker",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "90×60 • ستانلس • شواية ومروحة",
            imageRes = R.drawable.img_gas_cooker,
            rating = 4.6,
            reviewCount = 315,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "مقاس 90×60 سم • فرن عائلي",
                processorAr = "5 شعلات غاز إيطالية عالية الأداء",
                memoryAr = "ستانلس كامل مقاوم للصدأ • حوامل زهر",
                cameraAr = "أمان كامل للشعلات والفرن + مروحة توزيع حرارة",
                batteryAr = "إشعال ذاتي بلمسة واحدة + تايمر رقمي",
                osAr = "ضمان يونيون إير مصر 7 سنوات",
                extraAr = "متوفر بأفضل سعر في معارض يو ستورز"
            ),
            offers = listOf(
                PriceOffer("ustores_eg", 14799, 0, true, WarrantyType.AGENT, "تقسيط بنكي • عروض بدون مقدم", "توصيل خلال 2-3 أيام", "جديد ضمان يونيون إير", "https://ustoreseg.com/search?q=icook+pro"),
                PriceOffer("raneen", 15250, 100, true, WarrantyType.AGENT, "تقسيط رنين • فاليو", "خلال 3 أيام", "جديد ضمان الوكيل", "https://www.raneen.com/ar/catalogsearch/result/?q=بوتاجاز+يونيون+اير+اي+كوك"),
                PriceOffer("btech", 15799, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=unionaire+icook"),
                PriceOffer("noon_eg", 16250, 120, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 3 أيام", "جديد", "https://www.noon.com/egypt-ar/search/?q=بوتاجاز+يونيون+اير")
            ),
            priceHistory6M = stdHistory(14799, 400)
        ),
        ElectronicDevice(
            id = "beko_cooker_90",
            nameAr = "بوتاجاز بيكو 5 شعلة ستانلس 90×60",
            nameEn = "Beko FSG92110X 90x60 Gas Cooker",
            brandAr = "بيكو",
            brandEn = "Beko",
            searchKeywords = "بوتاجاز بوتجاز بيكو 5 شعلة 90 60 استانلس beko gas cooker",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "90×60 • شعلات عالية الكفاءة • أمان كامل",
            imageRes = R.drawable.img_gas_cooker,
            rating = 4.7,
            reviewCount = 176,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "مقاس 90×60 سم • فرن سعة 104 لتر",
                processorAr = "5 شعلات غاز سريعة التسخين + شعلة Wok",
                memoryAr = "ستانلس ستيل أوروبي • حوامل زهر",
                cameraAr = "أمان غاز كامل • مروحة تبريد وتوزيع حرارة",
                batteryAr = "إشعال ذاتي بالمفاتيح + شواية دوارة",
                osAr = "ضمان بيكو مصر 5 سنوات",
                extraAr = "باب فرن ثلاثي الزجاج قابل للفك للتنظيف"
            ),
            offers = listOf(
                PriceOffer("sharaf_dg", 23499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0% • فاليو", "خلال 2-3 أيام", "جديد ضمان بيكو", "https://egypt.sharafdg.com/?q=beko+cooker"),
                PriceOffer("btech", 23999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=beko+cooker"),
                PriceOffer("ustores_eg", 24450, 100, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد", "https://ustoreseg.com/search?q=beko+cooker"),
                PriceOffer("amazon_eg", 24900, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=beko+gas+cooker+90x60")
            ),
            priceHistory6M = stdHistory(23499, 600)
        )
    )
}
