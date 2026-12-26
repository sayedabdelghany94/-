package com.example.data.catalog

import com.example.R
import com.example.data.model.DeviceCategory
import com.example.data.model.DeviceSpec
import com.example.data.model.ElectronicDevice
import com.example.data.model.PriceOffer
import com.example.data.model.PricePoint
import com.example.data.model.WarrantyType

internal object AppliancesAndGamingCatalog {

    val devices: List<ElectronicDevice> = listOf(
        // ==================== ثلاجات (Refrigerators) ====================
        ElectronicDevice(
            id = "sharp_fridge_18",
            nameAr = "ثلاجة شارب ديجيتال إنفرتر 450 لتر",
            nameEn = "Sharp SJ-PV58G-SL 18 cu.ft",
            brandAr = "شارب",
            brandEn = "Sharp",
            searchKeywords = "ثلاجة تلاجه شارب انفرتر 18 قدم 450 لتر نوفروست العربي sharp fridge sj-pv58g",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "18 قدم • نوفروست • استانلس ديجيتال",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.8,
            reviewCount = 468,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "450 لتر (18 قدم) • بابين",
                processorAr = "موتور J-Tech إنفرتر هادئ وموفر",
                memoryAr = "ستانلس سيلفر • شاشة تحكم ديجيتال خارجية",
                cameraAr = "تبريد نوفروست • تقنية PlasmaCluster ضد الروائح",
                batteryAr = "فئة كفاءة الطاقة A • استهلاك منخفض",
                osAr = "ضمان العربي جروب 10 سنوات شامل",
                extraAr = "أرفف زجاج مقوى • إنذار فتح الباب • إضاءة LED"
            ),
            offers = listOf(
                PriceOffer("elaraby", 36999, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0% • فاليو", "توصيل خلال 2-3 أيام", "جديد ضمان العربي", "https://www.elarabygroup.com/ar/catalogsearch/result/?q=sharp+sj-pv58g"),
                PriceOffer("raneen", 37499, 150, true, WarrantyType.AGENT, "تقسيط رنين • فاليو • أمان", "توصيل خلال 2-4 أيام", "جديد ضمان العربي", "https://www.raneen.com/ar/catalogsearch/result/?q=ثلاجة+شارب+450"),
                PriceOffer("ustores_eg", 38299, 100, true, WarrantyType.AGENT, "تقسيط بنكي • عروض بدون مقدم", "توصيل خلال 2-4 أيام", "جديد ضمان العربي", "https://ustoreseg.com/search?q=sharp+fridge+450"),
                PriceOffer("btech", 38799, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "توصيل خلال 48 ساعة", "جديد ضمان العربي", "https://btech.com/ar/catalogsearch/result/?q=sharp+sj-pv58g"),
                PriceOffer("sharaf_dg", 39200, 120, true, WarrantyType.AGENT, "فاليو • سهولة • بنوك", "توصيل خلال 3 أيام", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=sharp+fridge+450"),
                PriceOffer("amazon_eg", 39650, 0, true, WarrantyType.AGENT, "تقسيط بنكي 12 شهر", "توصيل مجاني للمنازل", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=sharp+fridge+450l"),
                PriceOffer("noon_eg", 40900, 100, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 3-4 أيام", "جديد", "https://www.noon.com/egypt-ar/search/?q=ثلاجة+شارب+450")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 41800),
                PricePoint("أغسطس", 40900),
                PricePoint("سبتمبر", 39700),
                PricePoint("أكتوبر", 38900),
                PricePoint("نوفمبر", 37800),
                PricePoint("ديسمبر", 36999)
            )
        ),
        ElectronicDevice(
            id = "tornado_fridge_16",
            nameAr = "ثلاجة تورنيدو نوفروست 386 لتر",
            nameEn = "Tornado RF-450T-SL 16 cu.ft",
            brandAr = "تورنيدو",
            brandEn = "Tornado",
            searchKeywords = "ثلاجة تلاجه تورنيدو 16 قدم 386 لتر العربي نوفروست tornado fridge",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "16 قدم • نوفروست • سيلفر",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.6,
            reviewCount = 319,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "386 لتر (16 قدم) • بابين",
                processorAr = "موتور تروبيكال يتحمل حرارة الجو العالية",
                memoryAr = "ستانلس سيلفر مقاوم للبصمات",
                cameraAr = "نوفروست • فلتر نانوسيراميك منقي للروائح",
                batteryAr = "فئة كفاءة الطاقة A",
                osAr = "ضمان العربي جروب 10 سنوات شامل",
                extraAr = "صانع ثلج يدوي • درج خضروات كبير • صوت هادئ"
            ),
            offers = listOf(
                PriceOffer("elaraby", 24999, 0, true, WarrantyType.AGENT, "فاليو • تقسيط بنكي", "توصيل خلال 2-3 أيام", "جديد ضمان العربي", "https://www.elarabygroup.com/ar/catalogsearch/result/?q=tornado+rf-450t"),
                PriceOffer("raneen", 25450, 120, true, WarrantyType.AGENT, "تقسيط رنين • سهولة", "خلال 3 أيام", "جديد ضمان العربي", "https://www.raneen.com/ar/catalogsearch/result/?q=ثلاجة+تورنيدو+386"),
                PriceOffer("ustores_eg", 25950, 100, true, WarrantyType.AGENT, "تقسيط بنكي • بدون مقدم", "توصيل خلال 3 أيام", "جديد ضمان العربي", "https://ustoreseg.com/search?q=tornado+fridge"),
                PriceOffer("btech", 26499, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان العربي", "https://btech.com/ar/catalogsearch/result/?q=tornado+fridge+386"),
                PriceOffer("amazon_eg", 26900, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=tornado+fridge+386"),
                PriceOffer("jumia_eg", 27800, 150, true, WarrantyType.AGENT, "فاليو", "خلال 3-5 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=ثلاجة+تورنيدو")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 28400),
                PricePoint("أغسطس", 27900),
                PricePoint("سبتمبر", 27100),
                PricePoint("أكتوبر", 26400),
                PricePoint("نوفمبر", 25700),
                PricePoint("ديسمبر", 24999)
            )
        ),
        ElectronicDevice(
            id = "samsung_fridge_400",
            nameAr = "ثلاجة سامسونج ديجيتال إنفرتر 400 لتر",
            nameEn = "Samsung RT40 Twin Cooling",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "ثلاجة تلاجه سامسونج انفرتر 400 لتر نوفروست samsung fridge twin cooling",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "تبريد مزدوج • فضي مصقول",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.7,
            reviewCount = 264,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "400 لتر • بابين عريضين",
                processorAr = "كمبروسور Digital Inverter بضمان 20 سنة",
                memoryAr = "فضي مصقول بمقبض مخفي أنيق",
                cameraAr = "تبريد مزدوج Twin Cooling Plus • بدون ثلج",
                batteryAr = "توفير طاقة حتى 50% • فئة A",
                osAr = "ضمان سامسونج مصر الرسمي",
                extraAr = "وظيفة Cool Pack للاحتفاظ بالبرودة عند انقطاع الكهرباء"
            ),
            offers = listOf(
                PriceOffer("sharaf_dg", 33999, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0% • فاليو", "توصيل خلال 2-3 أيام", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=samsung+fridge+400"),
                PriceOffer("ustores_eg", 34499, 100, true, WarrantyType.AGENT, "تقسيط بنكي • عروض بدون مقدم", "توصيل خلال 3 أيام", "جديد ضمان الوكيل", "https://ustoreseg.com/search?q=samsung+fridge+400"),
                PriceOffer("btech", 34999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=samsung+fridge+400"),
                PriceOffer("amazon_eg", 35400, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد ضمان محلي", "https://www.amazon.eg/s?k=samsung+fridge+400l"),
                PriceOffer("raneen", 36150, 150, true, WarrantyType.AGENT, "تقسيط رنين • أمان", "خلال 3 أيام", "جديد", "https://www.raneen.com/ar/catalogsearch/result/?q=ثلاجة+سامسونج+400"),
                PriceOffer("noon_eg", 36800, 120, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 3 أيام", "جديد", "https://www.noon.com/egypt-ar/search/?q=ثلاجة+سامسونج+400")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 38200),
                PricePoint("أغسطس", 37400),
                PricePoint("سبتمبر", 36600),
                PricePoint("أكتوبر", 35800),
                PricePoint("نوفمبر", 34900),
                PricePoint("ديسمبر", 33999)
            )
        ),
        ElectronicDevice(
            id = "lg_fridge_509",
            nameAr = "ثلاجة إل جي إنفرتر نوفروست 509 لتر",
            nameEn = "LG GN-H602HLHL Linear Inverter",
            brandAr = "إل جي",
            brandEn = "LG",
            searchKeywords = "ثلاجة تلاجه ال جي lg 509 لتر انفرتر نوفروست",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "سعة عائلية كبيرة • بلاتينيوم سيلفر",
            imageRes = R.drawable.img_fridge_steel,
            rating = 4.9,
            reviewCount = 193,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "509 لتر • تصميم عائلي واسع",
                processorAr = "محرك Smart Inverter هادئ",
                memoryAr = "بلاتينيوم سيلفر • شاشة داخلية LED",
                cameraAr = "DoorCooling+ لتبريد أسرع 35% • فلتر Hygiene Fresh",
                batteryAr = "توفير طاقة عالي • استقرار كهربائي",
                osAr = "ضمان إل جي مصر 10 سنوات على الموتور",
                extraAr = "اتصال Wi-Fi وتطبيق ThinQ للتحكم والتشخيص"
            ),
            offers = listOf(
                PriceOffer("sharaf_dg", 47999, 0, true, WarrantyType.AGENT, "فاليو • تقسيط بنكي 0%", "توصيل خلال 2-3 أيام", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=lg+fridge+509"),
                PriceOffer("lg_eg", 48499, 0, true, WarrantyType.AGENT, "تقسيط بنكي • ضمان إل جي مصر", "توصيل مباشر خلال 2-4 أيام", "جديد من متجر إل جي الرسمي", "https://www.lg.com/eg_ar/refrigerators"),
                PriceOffer("ustores_eg", 48999, 100, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد ضمان الوكيل", "https://ustoreseg.com/search?q=lg+fridge+509"),
                PriceOffer("btech", 49499, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=lg+gn-h602"),
                PriceOffer("amazon_eg", 50200, 0, true, WarrantyType.AGENT, "تقسيط بنكي 12 شهر", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=lg+fridge+509l"),
                PriceOffer("raya", 51400, 150, true, WarrantyType.AGENT, "تقسيط راية", "خلال 3-4 أيام", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=lg+fridge+509")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 53800),
                PricePoint("أغسطس", 52700),
                PricePoint("سبتمبر", 51600),
                PricePoint("أكتوبر", 50400),
                PricePoint("نوفمبر", 49100),
                PricePoint("ديسمبر", 47999)
            )
        ),

        // ==================== غسالات (Washing Machines) ====================
        ElectronicDevice(
            id = "toshiba_washer_10kg",
            nameAr = "غسالة توشيبا فوق أوتوماتيك 10 كيلو",
            nameEn = "Toshiba AW-J1000G 10kg",
            brandAr = "توشيبا",
            brandEn = "Toshiba",
            searchKeywords = "غسالة غساله توشيبا فوق اوتوماتيك 10 كيلو العربي toshiba washer aw-j1000g",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "10 كجم • تحميل علوي • سيلفر غامق",
            imageRes = R.drawable.img_washer_front,
            rating = 4.7,
            reviewCount = 542,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "سعة 10 كيلو جرام مناسبة للعائلة",
                processorAr = "محرك دفع مباشر قوي مع خاصية Great Waves",
                memoryAr = "باب هيدروليك زجاج مقوى مقاوم للخدش",
                cameraAr = "حوض ستانلس • برامج تنظيف ذاتي وغسيل سريع",
                batteryAr = "فئة كفاءة الطاقة A • فصل تلقائي للكهرباء",
                osAr = "ضمان العربي جروب 5 سنوات شامل",
                extraAr = "تعمل على أقل ضغط مياه • قفل حماية للأطفال"
            ),
            offers = listOf(
                PriceOffer("elaraby", 14999, 0, true, WarrantyType.AGENT, "فاليو • تقسيط بنكي", "توصيل خلال 2-3 أيام", "جديد ضمان العربي", "https://www.elarabygroup.com/ar/catalogsearch/result/?q=toshiba+aw-j1000"),
                PriceOffer("raneen", 15350, 100, true, WarrantyType.AGENT, "تقسيط رنين • سهولة", "خلال 3 أيام", "جديد ضمان العربي", "https://www.raneen.com/ar/catalogsearch/result/?q=غسالة+توشيبا+10+كيلو"),
                PriceOffer("ustores_eg", 15650, 90, true, WarrantyType.AGENT, "تقسيط بنكي • بدون مقدم", "توصيل خلال 3 أيام", "جديد ضمان العربي", "https://ustoreseg.com/search?q=toshiba+washer+10kg"),
                PriceOffer("btech", 15999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان العربي", "https://btech.com/ar/catalogsearch/result/?q=toshiba+washer+10kg"),
                PriceOffer("amazon_eg", 16250, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=toshiba+washing+machine+10kg"),
                PriceOffer("jumia_eg", 16999, 120, true, WarrantyType.AGENT, "فاليو", "خلال 3-4 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=غسالة+توشيبا+10+كيلو")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 17600),
                PricePoint("أغسطس", 17100),
                PricePoint("سبتمبر", 16600),
                PricePoint("أكتوبر", 16100),
                PricePoint("نوفمبر", 15500),
                PricePoint("ديسمبر", 14999)
            )
        ),
        ElectronicDevice(
            id = "lg_washer_9kg",
            nameAr = "غسالة إل جي فول أوتوماتيك 9 كيلو بالبخار",
            nameEn = "LG Vivace F4V5VYP2T 9kg",
            brandAr = "إل جي",
            brandEn = "LG",
            searchKeywords = "غسالة غساله ال جي فول اوتوماتيك 9 كيلو بخار انفرتر lg washer steam",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "9 كجم • 1400 لفة • سيلفر • AI DD",
            imageRes = R.drawable.img_washer_front,
            rating = 4.9,
            reviewCount = 387,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "سعة 9 كيلو جرام • سرعة عصر 1400 لفة/دقيقة",
                processorAr = "محرك Direct Drive إنفرتر مع ذكاء اصطناعي AI DD",
                memoryAr = "باب زجاج أسود فاخر • جسم ستانلس سيلفر",
                cameraAr = "تعقيم بالبخار Steam+ يزيل 99.9% من البكتيريا",
                batteryAr = "فئة كفاءة الطاقة A+++ موفرة للماء والكهرباء",
                osAr = "ضمان إل جي مصر 10 سنوات على الموتور",
                extraAr = "دورة TurboWash في 39 دقيقة • تحكم عبر ThinQ"
            ),
            offers = listOf(
                PriceOffer("sharaf_dg", 29499, 0, true, WarrantyType.AGENT, "فاليو • سهولة • بنوك", "توصيل خلال 2-3 أيام", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=lg+f4v5vyp2t"),
                PriceOffer("lg_eg", 29899, 0, true, WarrantyType.AGENT, "تقسيط بنكي • ضمان إل جي مصر", "توصيل مباشر خلال 2-4 أيام", "جديد من متجر إل جي الرسمي", "https://www.lg.com/eg_ar/washing-machines"),
                PriceOffer("ustores_eg", 30400, 100, true, WarrantyType.AGENT, "تقسيط بنكي • عروض بدون مقدم", "خلال 3 أيام", "جديد ضمان الوكيل", "https://ustoreseg.com/search?q=lg+washer+9kg"),
                PriceOffer("btech", 30999, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=lg+9kg+washer"),
                PriceOffer("amazon_eg", 31450, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=lg+9kg+washing+machine"),
                PriceOffer("raneen", 31999, 120, true, WarrantyType.AGENT, "تقسيط رنين • أمان", "خلال 3 أيام", "جديد", "https://www.raneen.com/ar/catalogsearch/result/?q=غسالة+ال+جي+9+كيلو"),
                PriceOffer("raya", 32600, 100, true, WarrantyType.AGENT, "تقسيط راية", "خلال 3 أيام", "جديد ضمان الوكيل", "https://www.rayashop.com/ar/catalogsearch/result/?q=lg+9kg+washer")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 34200),
                PricePoint("أغسطس", 33400),
                PricePoint("سبتمبر", 32500),
                PricePoint("أكتوبر", 31600),
                PricePoint("نوفمبر", 30500),
                PricePoint("ديسمبر", 29499)
            )
        ),
        ElectronicDevice(
            id = "samsung_washer_8kg",
            nameAr = "غسالة سامسونج إيكو بابل 8 كيلو",
            nameEn = "Samsung EcoBubble WW80TA046AX 8kg",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "غسالة غساله سامسونج فول اوتوماتيك 8 كيلو ايكو بابل samsung washer ecobubble",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "8 كجم • 1400 لفة • إنفرتر",
            imageRes = R.drawable.img_washer_front,
            rating = 4.7,
            reviewCount = 276,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "سعة 8 كيلو جرام • عصر 1400 لفة/دقيقة",
                processorAr = "محرك Digital Inverter هادئ",
                memoryAr = "لون رمادي معدني • حلة الماس Diamond Drum",
                cameraAr = "تقنية EcoBubble + بخار Hygiene Steam",
                batteryAr = "فئة كفاءة الطاقة A++",
                osAr = "ضمان سامسونج مصر الرسمي 5 سنوات",
                extraAr = "تنظيف الحلة تلقائياً Drum Clean • شاشة رقمية"
            ),
            offers = listOf(
                PriceOffer("sharaf_dg", 22999, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "توصيل خلال 2-3 أيام", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=samsung+ww80ta046ax"),
                PriceOffer("raneen", 23500, 100, true, WarrantyType.AGENT, "تقسيط رنين • فاليو", "خلال 3 أيام", "جديد", "https://www.raneen.com/ar/catalogsearch/result/?q=غسالة+سامسونج+8+كيلو"),
                PriceOffer("ustores_eg", 23950, 90, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد ضمان الوكيل", "https://ustoreseg.com/search?q=samsung+washer+8kg"),
                PriceOffer("btech", 24299, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=samsung+washer+8kg"),
                PriceOffer("amazon_eg", 24800, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=samsung+ecobubble+8kg"),
                PriceOffer("noon_eg", 25400, 120, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 3 أيام", "جديد", "https://www.noon.com/egypt-ar/search/?q=غسالة+سامسونج+8+كيلو")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 26500),
                PricePoint("أغسطس", 25900),
                PricePoint("سبتمبر", 25200),
                PricePoint("أكتوبر", 24500),
                PricePoint("نوفمبر", 23700),
                PricePoint("ديسمبر", 22999)
            )
        ),

        // ==================== بوتاجازات (Gas Cookers) ====================
        ElectronicDevice(
            id = "fresh_cooker_jumbo",
            nameAr = "بوتاجاز فريش جامبو 5 شعلة 90×60",
            nameEn = "Fresh Jumbo 90x60 Stainless",
            brandAr = "فريش",
            brandEn = "Fresh",
            searchKeywords = "بوتاجاز بوتجاز فريش جامبو 5 شعلة استانلس 90 60 fresh jumbo gas cooker",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "5 شعلات • حوامل زهر • أمان كامل",
            imageRes = R.drawable.img_gas_cooker,
            rating = 4.6,
            reviewCount = 615,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "مقاس 90×60 سم • فرن واسع عائلي",
                processorAr = "5 شعلات غاز إيطالية عالية الكفاءة",
                memoryAr = "ستانلس ستيل كامل مع حوامل ظهر زهر تقيلة",
                cameraAr = "أمان كامل للشعلات والفرن + مروحة توزيع حرارة",
                batteryAr = "إشعال ذاتي بالمفاتيح + لمبة فرن + شواية بالموتور",
                osAr = "ضمان فريش مصر الرسمي 5 سنوات",
                extraAr = "تايمر ديجيتال • درج تسخين سفلي • باب زجاج عاكس"
            ),
            offers = listOf(
                PriceOffer("fresh_eg", 15499, 0, true, WarrantyType.AGENT, "تقسيط بنكي • ضمان فريش الرسمي", "توصيل مباشر خلال 2-4 أيام", "جديد من متجر فريش الرسمي", "https://fresh.com.eg"),
                PriceOffer("raneen", 15499, 100, true, WarrantyType.AGENT, "تقسيط رنين • فاليو • أمان", "توصيل خلال 2-3 أيام", "جديد ضمان فريش", "https://www.raneen.com/ar/catalogsearch/result/?q=بوتاجاز+فريش+جامبو"),
                PriceOffer("ustores_eg", 15850, 90, true, WarrantyType.AGENT, "تقسيط بنكي • بدون مقدم", "توصيل خلال 3 أيام", "جديد ضمان فريش", "https://ustoreseg.com/search?q=fresh+jumbo"),
                PriceOffer("btech", 15999, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان فريش", "https://btech.com/ar/catalogsearch/result/?q=fresh+jumbo+cooker"),
                PriceOffer("amazon_eg", 16350, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد ضمان الوكيل", "https://www.amazon.eg/s?k=fresh+jumbo+cooker"),
                PriceOffer("noon_eg", 16800, 120, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 3 أيام", "جديد", "https://www.noon.com/egypt-ar/search/?q=بوتاجاز+فريش+جامبو"),
                PriceOffer("jumia_eg", 17499, 150, true, WarrantyType.AGENT, "فاليو", "خلال 3-5 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=بوتاجاز+فريش")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 18100),
                PricePoint("أغسطس", 17600),
                PricePoint("سبتمبر", 17100),
                PricePoint("أكتوبر", 16600),
                PricePoint("نوفمبر", 16000),
                PricePoint("ديسمبر", 15499)
            )
        ),
        ElectronicDevice(
            id = "zanussi_cooker_90",
            nameAr = "بوتاجاز زانوسي كول ماكس 5 شعلة",
            nameEn = "Zanussi ColleMax 90x60 ZCG94396XA",
            brandAr = "زانوسي",
            brandEn = "Zanussi",
            searchKeywords = "بوتاجاز بوتجاز زانوسي كول ماكس 5 شعلة zanussi gas cooker",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "90×60 • ستانلس • تبريد ذكي للأزرار",
            imageRes = R.drawable.img_gas_cooker,
            rating = 4.8,
            reviewCount = 342,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "مقاس 90×60 سم • سعة فرن 114 لتر",
                processorAr = "5 شعلات غاز + شعلة ثلاثية للطهي السريع",
                memoryAr = "ستانلس ستيل مصقول • حوامل زهر عريضة",
                cameraAr = "أمان كامل • مروحة تبريد تحمي المفاتيح من الحرارة",
                batteryAr = "إشعال ذاتي بيد واحدة + تايمر رقمي",
                osAr = "ضمان زانوسي / إلكترولوكس مصر 7 سنوات",
                extraAr = "باب فرن زجاج ثلاثي بارد الملمس • شواية دوارة"
            ),
            offers = listOf(
                PriceOffer("btech", 19999, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=zanussi+collemax"),
                PriceOffer("raneen", 20450, 120, true, WarrantyType.AGENT, "تقسيط رنين • سهولة", "خلال 3 أيام", "جديد ضمان الوكيل", "https://www.raneen.com/ar/catalogsearch/result/?q=بوتاجاز+زانوسي+5+شعلة"),
                PriceOffer("ustores_eg", 20799, 100, true, WarrantyType.AGENT, "تقسيط بنكي • عروض بدون مقدم", "خلال 3 أيام", "جديد ضمان الوكيل", "https://ustoreseg.com/search?q=zanussi+cooker"),
                PriceOffer("sharaf_dg", 20999, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 2-3 أيام", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=zanussi+cooker"),
                PriceOffer("amazon_eg", 21300, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=zanussi+cooker+5+burners"),
                PriceOffer("noon_eg", 21950, 120, true, WarrantyType.AGENT, "فاليو", "خلال 3 أيام", "جديد", "https://www.noon.com/egypt-ar/search/?q=بوتاجاز+زانوسي")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 23200),
                PricePoint("أغسطس", 22600),
                PricePoint("سبتمبر", 21900),
                PricePoint("أكتوبر", 21300),
                PricePoint("نوفمبر", 20600),
                PricePoint("ديسمبر", 19999)
            )
        ),
        ElectronicDevice(
            id = "lagermania_cooker_90",
            nameAr = "بوتاجاز لاجيرمانيا 5 شعلة إيطالي 90×60",
            nameEn = "La Germania 95C61B2X Stainless",
            brandAr = "لاجيرمانيا",
            brandEn = "La Germania",
            searchKeywords = "بوتاجاز بوتجاز لاجيرمانيا العربي 5 شعلة ايطالي la germania cooker",
            category = DeviceCategory.APPLIANCES,
            variantLabelAr = "90×60 • مكونات إيطالية • ضمان العربي",
            imageRes = R.drawable.img_gas_cooker,
            rating = 4.9,
            reviewCount = 228,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "مقاس 90×60 سم • فرن غاز واسع",
                processorAr = "5 شعلات ساباف إيطالي بتحكم دقيق باللهب",
                memoryAr = "ستانلس ستيل 304 ثقيل • حوامل زهر",
                cameraAr = "أمان إيطالي كامل • مروحة تبريد وتوزيع",
                batteryAr = "إشعال ذاتي • ثرموستات للتحكم الدقيق بحرارة الفرن",
                osAr = "ضمان العربي جروب 5 سنوات شامل",
                extraAr = "موتور شواية • سهل التنظيف • باب زجاجي مزدوج"
            ),
            offers = listOf(
                PriceOffer("elaraby", 26499, 0, true, WarrantyType.AGENT, "فاليو • تقسيط بنكي 0%", "توصيل خلال 2-3 أيام", "جديد ضمان العربي", "https://www.elarabygroup.com/ar/catalogsearch/result/?q=la+germania+95c61"),
                PriceOffer("raneen", 27200, 150, true, WarrantyType.AGENT, "تقسيط رنين • أمان", "خلال 3 أيام", "جديد ضمان العربي", "https://www.raneen.com/ar/catalogsearch/result/?q=بوتاجاز+لاجيرمانيا"),
                PriceOffer("ustores_eg", 27650, 100, true, WarrantyType.AGENT, "تقسيط بنكي", "خلال 3 أيام", "جديد ضمان العربي", "https://ustoreseg.com/search?q=la+germania+cooker"),
                PriceOffer("btech", 27999, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان العربي", "https://btech.com/ar/catalogsearch/result/?q=la+germania+cooker"),
                PriceOffer("raya", 28600, 150, true, WarrantyType.AGENT, "تقسيط راية", "خلال 3 أيام", "جديد ضمان العربي", "https://www.rayashop.com/ar/catalogsearch/result/?q=la+germania"),
                PriceOffer("amazon_eg", 29100, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=la+germania+cooker")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 30400),
                PricePoint("أغسطس", 29700),
                PricePoint("سبتمبر", 28900),
                PricePoint("أكتوبر", 28100),
                PricePoint("نوفمبر", 27300),
                PricePoint("ديسمبر", 26499)
            )
        ),

        // ==================== بلايستيشن وألعاب (PlayStation & Gaming) ====================
        ElectronicDevice(
            id = "ps5_slim_disc",
            nameAr = "بلايستيشن 5 سليم نسخة الديسك",
            nameEn = "Sony PlayStation 5 Slim Disc 1TB",
            brandAr = "سوني",
            brandEn = "Sony",
            searchKeywords = "بلايستيشن بلاي ستيشن 5 سليم ديسك سوني ps5 slim disc 1tb العاب",
            category = DeviceCategory.GAMING,
            variantLabelAr = "1 تيرابايت SSD • قارئ أسطوانات • ذراع DualSense",
            imageRes = R.drawable.img_playstation_console,
            rating = 4.9,
            reviewCount = 734,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "دقة 4K حتى 120 إطار/ثانية • تتبع الأشعة Ray Tracing",
                processorAr = "AMD Ryzen Zen 2 (8 أنوية) • رسوميات RDNA 2",
                memoryAr = "1 تيرابايت SSD فائق السرعة • 16 جيجا GDDR6",
                cameraAr = "مشغل أسطوانات 4K Blu-ray قابل للفك + ذراع DualSense",
                batteryAr = "صوت ثلاثي الأبعاد Tempest 3D • Wi-Fi 6 • HDMI 2.1",
                osAr = "PlayStation 5 OS",
                extraAr = "يدعم ألعاب PS4 • شحن سريع لليد عبر USB-C"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 26999, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "خلال 24 ساعة", "جديد نسخة عالمية", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=ps5+slim+disc"),
                PriceOffer("noon_eg", 27499, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=ps5+slim+disc"),
                PriceOffer("amazon_eg", 27950, 0, true, WarrantyType.INTERNATIONAL, "تقسيط بنكي 0%", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=ps5+slim+disc"),
                PriceOffer("sharaf_dg", 28999, 0, true, WarrantyType.LOCAL, "تقسيط بنكي • فاليو", "خلال 24-48 ساعة", "جديد ضمان محلي", "https://egypt.sharafdg.com/?q=ps5+slim+disc"),
                PriceOffer("twob", 29400, 0, true, WarrantyType.LOCAL, "فاليو • أمان", "استلام فوري", "جديد", "https://2b.com.eg/ar/catalogsearch/result/?q=ps5+slim"),
                PriceOffer("btech", 30499, 0, true, WarrantyType.AGENT, "ميني كاش حتى 48 شهر", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=ps5+slim+disc")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 32200),
                PricePoint("أغسطس", 31200),
                PricePoint("سبتمبر", 30100),
                PricePoint("أكتوبر", 29200),
                PricePoint("نوفمبر", 28100),
                PricePoint("ديسمبر", 26999)
            )
        ),
        ElectronicDevice(
            id = "ps5_slim_digital",
            nameAr = "بلايستيشن 5 سليم نسخة الديجيتال",
            nameEn = "Sony PlayStation 5 Slim Digital 1TB",
            brandAr = "سوني",
            brandEn = "Sony",
            searchKeywords = "بلايستيشن بلاي ستيشن 5 ديجيتال سليم سوني ps5 slim digital",
            category = DeviceCategory.GAMING,
            variantLabelAr = "1 تيرابايت SSD • بدون قارئ أسطوانات",
            imageRes = R.drawable.img_playstation_console,
            rating = 4.8,
            reviewCount = 412,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "دقة 4K حتى 120 إطار/ثانية • HDR10",
                processorAr = "AMD Ryzen Zen 2 • رسوميات RDNA 2",
                memoryAr = "1 تيرابايت SSD • 16 جيجا GDDR6",
                cameraAr = "نسخة رقمية بالكامل + ذراع DualSense لاسلكي",
                batteryAr = "Wi-Fi 6 • Bluetooth 5.1 • منفذ HDMI 2.1",
                osAr = "PlayStation 5 OS",
                extraAr = "إمكانية تركيب قارئ أسطوانات مستقبلاً"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 23750, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=ps5+slim+digital"),
                PriceOffer("noon_eg", 24200, 0, true, WarrantyType.INTERNATIONAL, "فاليو", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=ps5+slim+digital"),
                PriceOffer("amazon_eg", 24650, 0, true, WarrantyType.INTERNATIONAL, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=ps5+slim+digital"),
                PriceOffer("sharaf_dg", 25499, 0, true, WarrantyType.LOCAL, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد ضمان محلي", "https://egypt.sharafdg.com/?q=ps5+digital"),
                PriceOffer("btech", 26899, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=ps5+digital")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 28500),
                PricePoint("أغسطس", 27600),
                PricePoint("سبتمبر", 26600),
                PricePoint("أكتوبر", 25600),
                PricePoint("نوفمبر", 24700),
                PricePoint("ديسمبر", 23750)
            )
        ),
        ElectronicDevice(
            id = "ps5_pro_2tb",
            nameAr = "بلايستيشن 5 برو",
            nameEn = "Sony PlayStation 5 Pro 2TB",
            brandAr = "سوني",
            brandEn = "Sony",
            searchKeywords = "بلايستيشن بلاي ستيشن 5 برو 2 تيرا ps5 pro sony",
            category = DeviceCategory.GAMING,
            variantLabelAr = "2 تيرابايت SSD • رسوميات مطورة PSSR",
            imageRes = R.drawable.img_playstation_console,
            rating = 4.9,
            reviewCount = 186,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "دقة 4K ثابتة 60/120 إطار + دعم 8K",
                processorAr = "معالج رسوميات مطوّر أسرع 45% + تتبع أشعة متقدم",
                memoryAr = "2 تيرابايت SSD • تقنية رفع الدقة PSSR بالذكاء الاصطناعي",
                cameraAr = "ذراع DualSense + دعم تركيب قارئ أسطوانات",
                batteryAr = "Wi-Fi 7 فائق السرعة • صوت Tempest 3D",
                osAr = "PlayStation 5 OS",
                extraAr = "أقوى أداء منزلي من سوني لتشغيل الألعاب الثقيلة"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 42499, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "خلال 24 ساعة", "جديد إصدار 2024", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=ps5+pro"),
                PriceOffer("noon_eg", 43500, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=ps5+pro"),
                PriceOffer("amazon_eg", 44200, 0, true, WarrantyType.INTERNATIONAL, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=ps5+pro+2tb"),
                PriceOffer("sharaf_dg", 45999, 0, true, WarrantyType.LOCAL, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد ضمان محلي", "https://egypt.sharafdg.com/?q=ps5+pro"),
                PriceOffer("btech", 47500, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 2-3 أيام", "جديد", "https://btech.com/ar/catalogsearch/result/?q=ps5+pro")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 49500),
                PricePoint("أغسطس", 48200),
                PricePoint("سبتمبر", 46800),
                PricePoint("أكتوبر", 45300),
                PricePoint("نوفمبر", 43900),
                PricePoint("ديسمبر", 42499)
            )
        ),
        ElectronicDevice(
            id = "ps4_slim_1tb",
            nameAr = "بلايستيشن 4 سليم",
            nameEn = "Sony PlayStation 4 Slim 1TB",
            brandAr = "سوني",
            brandEn = "Sony",
            searchKeywords = "بلايستيشن بلاي ستيشن 4 سليم سوني ps4 slim 1tb اقتصادي",
            category = DeviceCategory.GAMING,
            variantLabelAr = "1 تيرابايت • ذراع DualShock 4",
            imageRes = R.drawable.img_playstation_console,
            rating = 4.6,
            reviewCount = 918,
            releaseYear = 2023,
            specs = DeviceSpec(
                screenAr = "دقة Full HD 1080p مع دعم HDR",
                processorAr = "AMD Jaguar (8 أنوية) • رسوميات Radeon",
                memoryAr = "1 تيرابايت HDD • 8 جيجا GDDR5",
                cameraAr = "قارئ Blu-ray + ذراع تحكم DualShock 4",
                batteryAr = "Wi-Fi • Bluetooth 4.0 • منفذ HDMI",
                osAr = "PlayStation 4 OS",
                extraAr = "مكتبة ضخمة من الألعاب الاقتصادية والشهيرة"
            ),
            offers = listOf(
                PriceOffer("jumia_eg", 14499, 60, true, WarrantyType.LOCAL, "فاليو", "خلال 2-3 أيام", "جديد", "https://www.jumia.com.eg/ar/catalog/?q=ps4+slim+1tb"),
                PriceOffer("noon_eg", 14950, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=ps4+slim+1tb"),
                PriceOffer("amazon_eg", 15300, 0, true, WarrantyType.LOCAL, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=ps4+slim+1tb"),
                PriceOffer("raneen", 15800, 80, true, WarrantyType.LOCAL, "تقسيط رنين • أمان", "خلال 3 أيام", "جديد", "https://www.raneen.com/ar/catalogsearch/result/?q=ps4+slim"),
                PriceOffer("btech", 16499, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=ps4+slim")
            ),
            priceHistory6M = listOf(
                PricePoint("يوليو", 17400),
                PricePoint("أغسطس", 16900),
                PricePoint("سبتمبر", 16300),
                PricePoint("أكتوبر", 15700),
                PricePoint("نوفمبر", 15100),
                PricePoint("ديسمبر", 14499)
            )
        )
    )
}
