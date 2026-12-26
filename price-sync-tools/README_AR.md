# أدوات تحديث الأسعار الحقيقية — تطبيق «على كام»

يستمع التطبيق لحظياً إلى مجموعة **`catalog_prices`** داخل قاعدة بيانات Firestore:
- **المشروع:** `gen-lang-client-0262571425`
- **قاعدة البيانات:** `ai-studio-android-6d6e94fb-cd55-454f-b4be-2fc902a83aa0`

بمجرد نشر أسعار حقيقية لأي منتج في `catalog_prices/{deviceId}`، تتحول الشارة داخل التطبيق تلقائياً من **أسعار مرجعية تقديرية** إلى **تحديث لحظي** بتاريخ ووقت التحديث بتوقيت مصر.

---

## الملفات المجهزة في هذا المجلد
1. **`prices_template.csv`**  
   قالب جاهز يضم الـ **57 منتجاً** و الـ **14 متجراً** (اترك أي خلية فارغة إذا لم ترغب في تغيير سعر ذلك المتجر).
2. **`upload_prices_to_firestore.mjs`**  
   سكريبت Node.js لرفع ملف `prices_template.csv` بالكامل دفعة واحدة إلى Firestore باستخدام **Firebase Admin SDK**.
3. **`google_sheets_sync.gs`**  
   سكريبت جاهز للربط مع **Google Sheets** لإضافة زر **«رفع الأسعار إلى التطبيق»** داخل الشيت.

---

## الطريقة 1: الرفع السريع عبر Node.js (الأنسب للأتمتة أو GitHub Actions)
1. املأ الأسعار الفعلية بالجنيه المصري في `prices_template.csv`.
2. نزّل ملف **Service Account JSON** من Firebase Console → Project Settings → Service accounts.
3. شغّل الأوامر التالية (لا ترفع ملف المفاتيح أبداً إلى GitHub):
   ```bash
   npm install firebase-admin
   export GOOGLE_APPLICATION_CREDENTIALS="/path/to/service-account.json"
   node price-sync-tools/upload_prices_to_firestore.mjs
   ```

## الطريقة 2: إدارة الأسعار من Google Sheets
1. افتح Google Sheet جديد → File → Import → اختر `prices_template.csv`.
2. من Extensions → Apps Script الصق محتوى `google_sheets_sync.gs`.
3. اضبط المتغيرات في **Script Properties** كما هو موضح في أعلى الملف.
4. أعد فتح الشيت واستخدم القائمة **على كام → رفع الأسعار إلى التطبيق**.

## الطريقة 3: التحديث المباشر من Firebase Console (بدون أي كود)
افتح **Firestore Database** → مجموعة `catalog_prices` → أضف مستنداً يحمل `deviceId` (مثال: `sharp_fridge_18`) وبداخله:
- `deviceId` (string): `sharp_fridge_18`
- `offers` (map):
  - `elaraby` (number): `37500`
  - `btech` (number): `38900`
- `updatedAt` (timestamp): تاريخ ووقت التحديث الحالي.
