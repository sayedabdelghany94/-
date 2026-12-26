package com.example.data.catalog

import com.example.R
import com.example.data.model.DeviceCategory
import com.example.data.model.DeviceSpec
import com.example.data.model.ElectronicDevice
import com.example.data.model.PriceOffer
import com.example.data.model.PricePoint
import com.example.data.model.WarrantyType

internal object ExtendedElectronicsCatalog {

    private fun stdHistory(current: Int, step: Int = 700): List<PricePoint> = listOf(
        PricePoint("يوليو", current + step * 5),
        PricePoint("أغسطس", current + step * 4),
        PricePoint("سبتمبر", current + step * 3),
        PricePoint("أكتوبر", current + step * 2),
        PricePoint("نوفمبر", current + step),
        PricePoint("ديسمبر", current)
    )

    val devices: List<ElectronicDevice> = listOf(
        // ==================== موبايلات إضافية ====================
        ElectronicDevice(
            id = "iphone_16",
            nameAr = "آبل آيفون 16",
            nameEn = "Apple iPhone 16 128GB",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ايفون 16 ابل موبايل apple iphone 16 128gb",
            category = DeviceCategory.PHONES,
            variantLabelAr = "128 جيجابايت • شريحة A18 • زر الكاميرا",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.8,
            reviewCount = 412,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "6.1 بوصة Super Retina XDR OLED",
                processorAr = "Apple A18 (3 نانومتر)",
                memoryAr = "8 جيجا رام • 128 جيجا تخزين",
                cameraAr = "مزدوجة 48MP + 12MP Ultra Wide",
                batteryAr = "3561 مللي أمبير • شحن MagSafe سريع",
                osAr = "iOS 18",
                extraAr = "زر Camera Control • دعم Apple Intelligence"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 47999, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=iphone+16"),
                PriceOffer("sharaf_dg", 49499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=iphone+16"),
                PriceOffer("amazon_eg", 49950, 0, true, WarrantyType.AGENT, "تقسيط بنكي 12 شهر", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=iphone+16+128gb"),
                PriceOffer("noon_eg", 50400, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=iphone+16"),
                PriceOffer("btech", 52200, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://btech.com/ar/catalogsearch/result/?q=iphone+16")
            ),
            priceHistory6M = stdHistory(47999, 950)
        ),
        ElectronicDevice(
            id = "samsung_s24_fe",
            nameAr = "سامسونج جالاكسي S24 FE",
            nameEn = "Samsung Galaxy S24 FE 5G",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "سامسونج جالاكسي s24 fe موبايل samsung galaxy s24 fe",
            category = DeviceCategory.PHONES,
            variantLabelAr = "256 جيجابايت • 8 جيجا رام • Galaxy AI",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.7,
            reviewCount = 264,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "6.7 بوصة Dynamic AMOLED 2X • 120Hz",
                processorAr = "Exynos 2400e (4 نانومتر)",
                memoryAr = "8 جيجا رام • 256 جيجا تخزين",
                cameraAr = "ثلاثية 50MP + 12MP + 8MP Telephoto",
                batteryAr = "4700 مللي أمبير • شحن 25W ولاسلكي",
                osAr = "One UI 6.1 • تحديثات 7 سنوات",
                extraAr = "مقاوم للماء IP68 • مزايا Galaxy AI الكاملة"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 29499, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=s24+fe"),
                PriceOffer("dream2000", 29999, 0, true, WarrantyType.AGENT, "فاليو • حالاً", "خلال 24 ساعة", "جديد ضمان محلي", "https://www.dream2000.com/search?q=s24+fe"),
                PriceOffer("noon_eg", 30450, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=samsung+s24+fe"),
                PriceOffer("amazon_eg", 30900, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=samsung+s24+fe"),
                PriceOffer("btech", 31999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=s24+fe")
            ),
            priceHistory6M = stdHistory(29499, 650)
        ),
        ElectronicDevice(
            id = "samsung_a35",
            nameAr = "سامسونج جالاكسي A35 5G",
            nameEn = "Samsung Galaxy A35 5G",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "سامسونج جالاكسي a35 موبايل samsung galaxy a35 5g",
            category = DeviceCategory.PHONES,
            variantLabelAr = "128 جيجابايت • 8 جيجا رام • IP67",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.6,
            reviewCount = 528,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "6.6 بوصة Super AMOLED • 120Hz",
                processorAr = "Exynos 1380 (5 نانومتر)",
                memoryAr = "8 جيجا رام • 128 جيجا تخزين",
                cameraAr = "ثلاثية 50MP مع مثبت بصري OIS",
                batteryAr = "5000 مللي أمبير • شحن 25W",
                osAr = "Android 14 • One UI 6.1",
                extraAr = "ظهر زجاجي Gorilla Glass Victus+ • مقاوم للماء IP67"
            ),
            offers = listOf(
                PriceOffer("dream2000", 13650, 0, true, WarrantyType.LOCAL, "فاليو • حالاً", "خلال 24 ساعة", "جديد ضمان محلي", "https://www.dream2000.com/search?q=galaxy+a35"),
                PriceOffer("noon_eg", 13999, 0, true, WarrantyType.LOCAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=samsung+a35"),
                PriceOffer("amazon_eg", 14250, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=samsung+galaxy+a35"),
                PriceOffer("raya", 14799, 40, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد", "https://www.rayashop.com/ar/catalogsearch/result/?q=samsung+a35")
            ),
            priceHistory6M = stdHistory(13650, 400)
        ),
        ElectronicDevice(
            id = "honor_200_pro",
            nameAr = "هونر 200 برو 5G",
            nameEn = "Honor 200 Pro 5G",
            brandAr = "هونر",
            brandEn = "Honor",
            searchKeywords = "هونر 200 برو موبايل كاميرا بورتريه honor 200 pro 5g",
            category = DeviceCategory.PHONES,
            variantLabelAr = "512 جيجابايت • 12 جيجا رام • شحن 100W",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.8,
            reviewCount = 219,
            releaseYear = 2024,
            isTrending = true,
            specs = DeviceSpec(
                screenAr = "6.78 بوصة OLED منحنية • 120Hz",
                processorAr = "Snapdragon 8s Gen 3 (4 نانومتر)",
                memoryAr = "12 جيجا رام • 512 جيجا تخزين",
                cameraAr = "ثلاثية 50MP بورتريه استوديو Harcourt + 50MP تليفوتو",
                batteryAr = "5200 مللي أمبير • شحن سلكي 100W ولاسلكي 66W",
                osAr = "MagicOS 8 • Android 14",
                extraAr = "أداء فلاجشيب قاتل بسعر متوسط مرتفع"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 29999, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=honor+200+pro"),
                PriceOffer("dream2000", 30499, 0, true, WarrantyType.AGENT, "فاليو • حالاً", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dream2000.com/search?q=honor+200+pro"),
                PriceOffer("sharaf_dg", 31200, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد", "https://egypt.sharafdg.com/?q=honor+200+pro"),
                PriceOffer("btech", 31999, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=honor+200+pro")
            ),
            priceHistory6M = stdHistory(29999, 600)
        ),
        ElectronicDevice(
            id = "poco_x6_pro",
            nameAr = "شاومي بوكو X6 برو 5G",
            nameEn = "Xiaomi Poco X6 Pro 5G",
            brandAr = "شاومي",
            brandEn = "Xiaomi",
            searchKeywords = "شاومي بوكو x6 برو جيمنج العاب موبايل poco x6 pro 5g",
            category = DeviceCategory.PHONES,
            variantLabelAr = "512 جيجابايت • 12 جيجا رام • Dimensity 8300",
            imageRes = R.drawable.img_phone_flagship,
            rating = 4.7,
            reviewCount = 463,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "6.67 بوصة AMOLED 1.5K • 120Hz",
                processorAr = "Dimensity 8300 Ultra (4 نانومتر)",
                memoryAr = "12 جيجا رام • 512 جيجا UFS 4.0",
                cameraAr = "ثلاثية 64MP مع مثبت بصري OIS",
                batteryAr = "5000 مللي أمبير • شحن سريع 67W",
                osAr = "HyperOS • Android 14",
                extraAr = "أقوى معالج في فئته السعرية للألعاب الثقيلة"
            ),
            offers = listOf(
                PriceOffer("noon_eg", 18499, 0, true, WarrantyType.LOCAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=poco+x6+pro"),
                PriceOffer("amazon_eg", 18950, 0, true, WarrantyType.LOCAL, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=poco+x6+pro+5g"),
                PriceOffer("dream2000", 19399, 0, true, WarrantyType.AGENT, "فاليو • حالاً", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dream2000.com/search?q=poco+x6+pro"),
                PriceOffer("dubaiphone", 19800, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=poco+x6+pro")
            ),
            priceHistory6M = stdHistory(18499, 500)
        ),

        // ==================== لابتوبات إضافية ====================
        ElectronicDevice(
            id = "hp_victus_15",
            nameAr = "إتش بي فيكتوس 15 للألعاب RTX 4050",
            nameEn = "HP Victus 15 Gaming RTX 4050",
            brandAr = "إتش بي",
            brandEn = "HP",
            searchKeywords = "لابتوب اتش بي فيكتوس العاب hp victus 15 rtx 4050 laptop",
            category = DeviceCategory.LAPTOPS,
            variantLabelAr = "Core i5-13420H • 16GB RAM • 512GB SSD",
            imageRes = R.drawable.img_laptop_pro,
            rating = 4.6,
            reviewCount = 247,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "15.6 بوصة FHD IPS • 144Hz",
                processorAr = "Intel Core i5-13420H + RTX 4050 6GB",
                memoryAr = "16 جيجا DDR4 • 512 جيجا NVMe SSD",
                cameraAr = "كاميرا HD مع عزل ضوضاء للمكالمات",
                batteryAr = "70Wh • شحن سريع HP Fast Charge",
                osAr = "Windows 11 Home / FreeDOS",
                extraAr = "تبريد مزدوج • كيبورد مضاء • صوت B&O"
            ),
            offers = listOf(
                PriceOffer("twob", 41999, 0, true, WarrantyType.AGENT, "فاليو • أمان", "استلام فوري", "جديد ضمان الوكيل", "https://2b.com.eg/ar/catalogsearch/result/?q=hp+victus+4050"),
                PriceOffer("amazon_eg", 42700, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=hp+victus+15+rtx+4050"),
                PriceOffer("sharaf_dg", 43500, 0, true, WarrantyType.AGENT, "تقسيط بنكي • فاليو", "خلال 48 ساعة", "جديد", "https://egypt.sharafdg.com/?q=hp+victus"),
                PriceOffer("btech", 44800, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=hp+victus")
            ),
            priceHistory6M = stdHistory(41999, 850)
        ),
        ElectronicDevice(
            id = "asus_vivobook_15",
            nameAr = "أسوس فيفوبوك 15 Core i5",
            nameEn = "Asus VivoBook 15 X1504 Core i5",
            brandAr = "أسوس",
            brandEn = "Asus",
            searchKeywords = "لابتوب اسوس فيفوبوك دراسة عمل asus vivobook 15 core i5",
            category = DeviceCategory.LAPTOPS,
            variantLabelAr = "Core i5 الجيل 13 • 8GB RAM • 512GB SSD",
            imageRes = R.drawable.img_laptop_pro,
            rating = 4.5,
            reviewCount = 192,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "15.6 بوصة FHD مضادة للانعكاس",
                processorAr = "Intel Core i5-1335U",
                memoryAr = "8 جيجا رام • 512 جيجا SSD",
                cameraAr = "كاميرا HD بغالق خصوصية",
                batteryAr = "42Wh • شحن 60% خلال 49 دقيقة",
                osAr = "Windows 11 / FreeDOS",
                extraAr = "وزن خفيف 1.7 كجم • مفصلة تفتح 180 درجة"
            ),
            offers = listOf(
                PriceOffer("twob", 22499, 0, true, WarrantyType.AGENT, "فاليو • أمان", "استلام فوري", "جديد ضمان أسوس", "https://2b.com.eg/ar/catalogsearch/result/?q=asus+vivobook+15"),
                PriceOffer("amazon_eg", 22999, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=asus+vivobook+15+i5"),
                PriceOffer("raya", 23600, 50, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد", "https://www.rayashop.com/ar/catalogsearch/result/?q=asus+vivobook+15"),
                PriceOffer("btech", 24200, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=asus+vivobook+15")
            ),
            priceHistory6M = stdHistory(22499, 550)
        ),
        ElectronicDevice(
            id = "macbook_pro_14_m3",
            nameAr = "آبل ماك بوك برو 14 شريحة M3",
            nameEn = "Apple MacBook Pro 14 M3 512GB",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ابل ماك بوك برو 14 لابتوب apple macbook pro 14 m3",
            category = DeviceCategory.LAPTOPS,
            variantLabelAr = "8GB RAM • 512GB SSD • Liquid Retina XDR",
            imageRes = R.drawable.img_laptop_pro,
            rating = 4.9,
            reviewCount = 143,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "14.2 بوصة Liquid Retina XDR • 120Hz",
                processorAr = "Apple M3 (8 أنوية معالج • 10 رسوميات)",
                memoryAr = "8 جيجا موحدة • 512 جيجا SSD",
                cameraAr = "كاميرا FaceTime HD 1080p",
                batteryAr = "بطارية حتى 22 ساعة عمل متواصل",
                osAr = "macOS Sequoia",
                extraAr = "منافذ HDMI و SDXC و MagSafe 3 • صوت 6 سماعات"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 84999, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=macbook+pro+14+m3"),
                PriceOffer("sharaf_dg", 87500, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=macbook+pro+14+m3"),
                PriceOffer("amazon_eg", 88900, 0, true, WarrantyType.AGENT, "تقسيط بنكي 12 شهر", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=macbook+pro+14+m3"),
                PriceOffer("btech", 91400, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=macbook+pro+14+m3")
            ),
            priceHistory6M = stdHistory(84999, 1400)
        ),

        // ==================== تابلت إضافي ====================
        ElectronicDevice(
            id = "xiaomi_pad_6",
            nameAr = "شاومي باد 6",
            nameEn = "Xiaomi Pad 6 256GB",
            brandAr = "شاومي",
            brandEn = "Xiaomi",
            searchKeywords = "تابلت شاومي باد 6 للدراسة xiaomi pad 6 256gb",
            category = DeviceCategory.TABLETS,
            variantLabelAr = "11 بوصة • 8GB RAM • 256GB",
            imageRes = R.drawable.img_accessories,
            rating = 4.7,
            reviewCount = 298,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "11 بوصة 2.8K • 144Hz Dolby Vision",
                processorAr = "Snapdragon 870",
                memoryAr = "8 جيجا رام • 256 جيجا تخزين",
                cameraAr = "خلفية 13MP • أمامية 8MP للاجتماعات",
                batteryAr = "8840 مللي أمبير • شحن 33W",
                osAr = "HyperOS • Android",
                extraAr = "هيكل معدني أنيق • 4 سماعات Dolby Atmos"
            ),
            offers = listOf(
                PriceOffer("noon_eg", 15999, 0, true, WarrantyType.LOCAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=xiaomi+pad+6"),
                PriceOffer("amazon_eg", 16450, 0, true, WarrantyType.LOCAL, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=xiaomi+pad+6"),
                PriceOffer("dubaiphone", 16900, 0, true, WarrantyType.AGENT, "فاليو", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=xiaomi+pad+6"),
                PriceOffer("twob", 17499, 0, true, WarrantyType.AGENT, "فاليو • أمان", "استلام فوري", "جديد", "https://2b.com.eg/ar/catalogsearch/result/?q=xiaomi+pad+6")
            ),
            priceHistory6M = stdHistory(15999, 450)
        ),
        ElectronicDevice(
            id = "ipad_10th_gen",
            nameAr = "آبل آيباد الجيل العاشر",
            nameEn = "Apple iPad 10th Gen 64GB Wi-Fi",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ايباد 10 ابل تابلت apple ipad 10th gen",
            category = DeviceCategory.TABLETS,
            variantLabelAr = "10.9 بوصة • 64 جيجابايت • Wi-Fi",
            imageRes = R.drawable.img_accessories,
            rating = 4.8,
            reviewCount = 372,
            releaseYear = 2023,
            specs = DeviceSpec(
                screenAr = "10.9 بوصة Liquid Retina IPS",
                processorAr = "Apple A14 Bionic",
                memoryAr = "4 جيجا رام • 64 جيجا تخزين",
                cameraAr = "خلفية 12MP • أمامية أفقية 12MP",
                batteryAr = "حتى 10 ساعات تصفح ومشاهدة",
                osAr = "iPadOS 18",
                extraAr = "منفذ USB-C • دعم قلم Apple Pencil"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 19499, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=ipad+10th+gen"),
                PriceOffer("amazon_eg", 19950, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=ipad+10th+gen"),
                PriceOffer("sharaf_dg", 20600, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد", "https://egypt.sharafdg.com/?q=ipad+10th+gen"),
                PriceOffer("btech", 21499, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=ipad+10")
            ),
            priceHistory6M = stdHistory(19499, 500)
        ),

        // ==================== سماعات وساعات وإكسسوارات ====================
        ElectronicDevice(
            id = "sony_wh1000xm5",
            nameAr = "سماعة سوني WH-1000XM5",
            nameEn = "Sony WH-1000XM5 ANC Headphones",
            brandAr = "سوني",
            brandEn = "Sony",
            searchKeywords = "سماعة سوني عزل ضوضاء sony wh-1000xm5 headphones",
            category = DeviceCategory.AUDIO,
            variantLabelAr = "عزل ضوضاء رائد • 30 ساعة بطارية",
            imageRes = R.drawable.img_accessories,
            rating = 4.9,
            reviewCount = 289,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "تصميم خفيف فوق الأذن • تحكم باللمس",
                processorAr = "معالج عزل ضوضاء مزدوج V1 + QN1",
                memoryAr = "اقتران بجهازين في نفس الوقت Multipoint",
                cameraAr = "8 ميكروفونات لمكالمات فائقة الوضوح",
                batteryAr = "30 ساعة مع ANC • شحن سريع USB-C",
                osAr = "Bluetooth 5.2 • LDAC",
                extraAr = "أفضل سماعة لعزل الضوضاء أثناء السفر والعمل"
            ),
            offers = listOf(
                PriceOffer("noon_eg", 16499, 0, true, WarrantyType.LOCAL, "فاليو • سهولة", "توصيل غداً", "جديد أصلي", "https://www.noon.com/egypt-ar/search/?q=sony+wh-1000xm5"),
                PriceOffer("amazon_eg", 16999, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=sony+wh-1000xm5"),
                PriceOffer("sharaf_dg", 17499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد", "https://egypt.sharafdg.com/?q=wh-1000xm5"),
                PriceOffer("dubaiphone", 17900, 0, true, WarrantyType.AGENT, "فاليو", "خلال 24 ساعة", "جديد", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=wh-1000xm5")
            ),
            priceHistory6M = stdHistory(16499, 450)
        ),
        ElectronicDevice(
            id = "galaxy_buds3_pro",
            nameAr = "سامسونج جالاكسي بادز 3 برو",
            nameEn = "Samsung Galaxy Buds3 Pro",
            brandAr = "سامسونج",
            brandEn = "Samsung",
            searchKeywords = "سماعة سامسونج بادز 3 برو samsung galaxy buds 3 pro",
            category = DeviceCategory.AUDIO,
            variantLabelAr = "عزل ضوضاء تكيفي • Galaxy AI",
            imageRes = R.drawable.img_accessories,
            rating = 4.7,
            reviewCount = 174,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "تصميم مزود بإضاءة Blade Lights • مقاوم IP57",
                processorAr = "صوت Hi-Fi 24-bit بمكبرين مستقلين",
                memoryAr = "اقتران فوري بأجهزة سامسونج",
                cameraAr = "عزل ضوضاء ذكي + ترجمة فورية بالذكاء الاصطناعي",
                batteryAr = "حتى 30 ساعة مع العلبة",
                osAr = "Bluetooth 5.4",
                extraAr = "مقاومة للمطر والغبار ومناسبة للجيم"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 9799, 0, true, WarrantyType.AGENT, "فاليو • سهولة", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=buds3+pro"),
                PriceOffer("noon_eg", 10150, 0, true, WarrantyType.LOCAL, "فاليو", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=galaxy+buds3+pro"),
                PriceOffer("amazon_eg", 10499, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=galaxy+buds3+pro"),
                PriceOffer("raya", 10999, 30, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد", "https://www.rayashop.com/ar/catalogsearch/result/?q=buds+3+pro")
            ),
            priceHistory6M = stdHistory(9799, 300)
        ),
        ElectronicDevice(
            id = "apple_watch_s10",
            nameAr = "آبل واتش سيريس 10",
            nameEn = "Apple Watch Series 10 46mm GPS",
            brandAr = "آبل",
            brandEn = "Apple",
            searchKeywords = "ساعة ابل واتش 10 apple watch series 10 46mm",
            category = DeviceCategory.WATCHES,
            variantLabelAr = "مقاس 46 مم • GPS • ألمنيوم",
            imageRes = R.drawable.img_accessories,
            rating = 4.9,
            reviewCount = 204,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "شاشة OLED واسعة الزاوية • سطوع 2000 نيت",
                processorAr = "Apple S10 SiP",
                memoryAr = "64 جيجا تخزين • مقاوم للماء 50 متر",
                cameraAr = "—",
                batteryAr = "شحن سريع 80% خلال 30 دقيقة",
                osAr = "watchOS 11",
                extraAr = "استشعار حرارة الماء والعمق • تخطيط قلب ECG"
            ),
            offers = listOf(
                PriceOffer("dubaiphone", 21499, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "خلال 24 ساعة", "جديد أصلي", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=apple+watch+10"),
                PriceOffer("sharaf_dg", 22499, 0, true, WarrantyType.AGENT, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد ضمان الوكيل", "https://egypt.sharafdg.com/?q=apple+watch+series+10"),
                PriceOffer("amazon_eg", 22900, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=apple+watch+series+10"),
                PriceOffer("btech", 23800, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=apple+watch+10")
            ),
            priceHistory6M = stdHistory(21499, 550)
        ),
        ElectronicDevice(
            id = "huawei_watch_gt5",
            nameAr = "هواوي واتش GT 5",
            nameEn = "Huawei Watch GT 5 46mm",
            brandAr = "هواوي",
            brandEn = "Huawei",
            searchKeywords = "ساعة هواوي واتش gt 5 huawei watch gt5 46mm",
            category = DeviceCategory.WATCHES,
            variantLabelAr = "مقاس 46 مم • بطارية 14 يوم • GPS",
            imageRes = R.drawable.img_accessories,
            rating = 4.7,
            reviewCount = 246,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "1.43 بوصة AMOLED • إطار معدني مثمن",
                processorAr = "معمارية TruSense لمراقبة الصحة",
                memoryAr = "تدعم أندرويد وآيفون بالكامل",
                cameraAr = "—",
                batteryAr = "بطارية عملاقة حتى 14 يوم استخدام",
                osAr = "HarmonyOS",
                extraAr = "مقاومة للماء 5ATM • خرائط و GPS دقيق للجري"
            ),
            offers = listOf(
                PriceOffer("noon_eg", 10499, 0, true, WarrantyType.LOCAL, "فاليو • سهولة", "توصيل غداً", "جديد", "https://www.noon.com/egypt-ar/search/?q=huawei+watch+gt+5"),
                PriceOffer("amazon_eg", 10850, 0, true, WarrantyType.AGENT, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=huawei+watch+gt+5"),
                PriceOffer("dubaiphone", 11100, 0, true, WarrantyType.AGENT, "فاليو", "خلال 24 ساعة", "جديد ضمان الوكيل", "https://www.dubaiphone.net/ar/catalogsearch/result/?q=huawei+gt+5"),
                PriceOffer("raya", 11499, 30, true, WarrantyType.AGENT, "تقسيط راية", "خلال 48 ساعة", "جديد", "https://www.rayashop.com/ar/catalogsearch/result/?q=huawei+watch+gt+5")
            ),
            priceHistory6M = stdHistory(10499, 300)
        ),
        ElectronicDevice(
            id = "ps5_dualsense_edge",
            nameAr = "ذراع تحكم بلايستيشن DualSense Edge",
            nameEn = "Sony DualSense Edge Pro Controller",
            brandAr = "سوني",
            brandEn = "Sony",
            searchKeywords = "ذراع يد بلايستيشن 5 برو سوني duallsense edge ps5 controller",
            category = DeviceCategory.GAMING,
            variantLabelAr = "أزرار خلفية قابلة للتخصيص • حقيبة حمل",
            imageRes = R.drawable.img_playstation_console,
            rating = 4.8,
            reviewCount = 132,
            releaseYear = 2024,
            specs = DeviceSpec(
                screenAr = "يد احترافية متوافقة مع PS5 والكمبيوتر",
                processorAr = "وحدات أنالوج قابلة للتغيير بالكامل",
                memoryAr = "حفظ عدة بروفايلات تحكم والتبديل بينها فوراً",
                cameraAr = "أزرار خلفية + قفل مدى ضغط التريجرز",
                batteryAr = "كابل USB-C مجدول مع قفل أمان",
                osAr = "PS5 / PC",
                extraAr = "حقيبة صلبة فاخرة مع قطع غيار إضافية"
            ),
            offers = listOf(
                PriceOffer("noon_eg", 9899, 0, true, WarrantyType.INTERNATIONAL, "فاليو • سهولة", "توصيل غداً", "جديد أصلي", "https://www.noon.com/egypt-ar/search/?q=dualsense+edge"),
                PriceOffer("amazon_eg", 10200, 0, true, WarrantyType.INTERNATIONAL, "تقسيط بنكي", "توصيل مجاني", "جديد", "https://www.amazon.eg/s?k=dualsense+edge+ps5"),
                PriceOffer("sharaf_dg", 10999, 0, true, WarrantyType.LOCAL, "تقسيط بنكي 0%", "خلال 48 ساعة", "جديد", "https://egypt.sharafdg.com/?q=dualsense+edge"),
                PriceOffer("btech", 11499, 0, true, WarrantyType.AGENT, "ميني كاش", "خلال 48 ساعة", "جديد", "https://btech.com/ar/catalogsearch/result/?q=dualsense+edge")
            ),
            priceHistory6M = stdHistory(9899, 300)
        )
    )
}
