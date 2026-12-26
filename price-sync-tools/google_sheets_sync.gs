/**
 * سكريبت Google Sheets (Apps Script) لرفع الأسعار مباشرة إلى Firestore
 * في مجموعة catalog_prices لتحديث تطبيق "على كام" لحظياً.
 *
 * طريقة الاستخدام:
 * 1) افتح Google Sheet جديد واستورد ملف prices_template.csv
 * 2) من القائمة: Extensions -> Apps Script والصق هذا الكود
 * 3) من Project Settings -> Script Properties أضف:
 *    - FIREBASE_PROJECT_ID = gen-lang-client-0262571425
 *    - FIREBASE_DATABASE_ID = ai-studio-android-6d6e94fb-cd55-454f-b4be-2fc902a83aa0
 *    - FIREBASE_ACCESS_TOKEN = (OAuth2 access token بصلاحية datastore/firestore)
 *      أو استخدم دالة Firebase Admin / Cloud Function آمنة
 * 4) أعد فتح الشيت وستظهر قائمة "على كام" -> "رفع الأسعار إلى التطبيق"
 */

function onOpen() {
  SpreadsheetApp.getUi()
    .createMenu("على كام")
    .addItem("رفع الأسعار إلى التطبيق", "syncSheetPricesToFirestore")
    .addToUi();
}

function syncSheetPricesToFirestore() {
  var props = PropertiesService.getScriptProperties();
  var projectId = props.getProperty("FIREBASE_PROJECT_ID");
  var databaseId = props.getProperty("FIREBASE_DATABASE_ID");
  var accessToken = props.getProperty("FIREBASE_ACCESS_TOKEN");

  if (!projectId || !databaseId || !accessToken) {
    SpreadsheetApp.getUi().alert(
      "يرجى ضبط FIREBASE_PROJECT_ID و FIREBASE_DATABASE_ID و FIREBASE_ACCESS_TOKEN في Script Properties أولاً."
    );
    return;
  }

  var sheet = SpreadsheetApp.getActiveSpreadsheet().getActiveSheet();
  var data = sheet.getDataRange().getValues();
  if (data.length < 2) return;

  var headers = data[0];
  var deviceIdIdx = headers.indexOf("deviceId");
  if (deviceIdIdx === -1) {
    SpreadsheetApp.getUi().alert("العمود deviceId غير موجود في الصف الأول.");
    return;
  }

  var updatedCount = 0;
  var nowIso = new Date().toISOString();

  for (var r = 1; r < data.length; r++) {
    var row = data[r];
    var deviceId = String(row[deviceIdIdx] || "").trim();
    if (!deviceId) continue;

    var offersFields = {};
    var hasPrice = false;

    for (var c = 0; c < headers.length; c++) {
      var colName = String(headers[c] || "").trim();
      if (!colName || colName === "deviceId" || colName === "nameAr") continue;
      var num = Number(String(row[c] || "").replace(/[^\d.]/g, ""));
      if (!isNaN(num) && num >= 100 && num <= 5000000) {
        offersFields[colName] = { integerValue: String(Math.round(num)) };
        hasPrice = true;
      }
    }

    if (!hasPrice) continue;

    var url =
      "https://firestore.googleapis.com/v1/projects/" +
      encodeURIComponent(projectId) +
      "/databases/" +
      encodeURIComponent(databaseId) +
      "/documents/catalog_prices/" +
      encodeURIComponent(deviceId);

    var payload = {
      fields: {
        deviceId: { stringValue: deviceId },
        offers: { mapValue: { fields: offersFields } },
        updatedAt: { timestampValue: nowIso },
      },
    };

    var res = UrlFetchApp.fetch(url, {
      method: "patch",
      contentType: "application/json",
      headers: { Authorization: "Bearer " + accessToken },
      payload: JSON.stringify(payload),
      muteHttpExceptions: true,
    });

    if (res.getResponseCode() >= 200 && res.getResponseCode() < 300) {
      updatedCount++;
    } else {
      Logger.log("Failed for " + deviceId + ": " + res.getContentText());
    }
  }

  SpreadsheetApp.getUi().alert("تم رفع أسعار " + updatedCount + " منتج بنجاح.");
}
