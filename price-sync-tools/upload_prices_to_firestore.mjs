/**
 * يرفع أسعار المتاجر من ملف prices_template.csv مباشرة إلى Firestore
 * في مجموعة catalog_prices/{deviceId} لتظهر فوراً في تطبيق "على كام".
 *
 * المتطلبات:
 *   npm install firebase-admin
 *   export GOOGLE_APPLICATION_CREDENTIALS=/path/to/service-account.json
 *   node price-sync-tools/upload_prices_to_firestore.mjs [optional-csv-path]
 */

import fs from "node:fs";
import path from "node:path";
import process from "node:process";
import admin from "firebase-admin";
import { getFirestore, FieldValue } from "firebase-admin/firestore";

const PROJECT_ID = process.env.FIREBASE_PROJECT_ID || "gen-lang-client-0262571425";
const DATABASE_ID =
  process.env.FIREBASE_DATABASE_ID || "ai-studio-android-6d6e94fb-cd55-454f-b4be-2fc902a83aa0";
const COLLECTION = "catalog_prices";
const MIN_PRICE = 100;
const MAX_PRICE = 5_000_000;

const csvPath = path.resolve(
  process.argv[2] || "price-sync-tools/prices_template.csv"
);

if (!process.env.GOOGLE_APPLICATION_CREDENTIALS) {
  console.error(
    "يرجى ضبط المتغير GOOGLE_APPLICATION_CREDENTIALS لمسار ملف Service Account JSON."
  );
  process.exit(1);
}

admin.initializeApp({
  credential: admin.credential.applicationDefault(),
  projectId: PROJECT_ID,
});

const db = getFirestore(DATABASE_ID);

function parseCsvLine(line) {
  const result = [];
  let current = "";
  let inQuotes = false;
  for (let i = 0; i < line.length; i++) {
    const ch = line[i];
    if (ch === '"') {
      if (inQuotes && line[i + 1] === '"') {
        current += '"';
        i++;
      } else {
        inQuotes = !inQuotes;
      }
    } else if (ch === "," && !inQuotes) {
      result.push(current.trim());
      current = "";
    } else {
      current += ch;
    }
  }
  result.push(current.trim());
  return result;
}

async function main() {
  const raw = fs.readFileSync(csvPath, "utf8").replace(/^\uFEFF/, "");
  const lines = raw.split(/\r?\n/).filter((l) => l.trim().length > 0);
  if (lines.length < 2) {
    console.error("الملف فارغ أو لا يحتوي على صفوف منتجات.");
    process.exit(1);
  }

  const headers = parseCsvLine(lines[0]);
  const deviceIdIdx = headers.indexOf("deviceId");
  if (deviceIdIdx === -1) {
    console.error("العمود deviceId غير موجود في السطر الأول.");
    process.exit(1);
  }

  const storeColumns = headers
    .map((h, idx) => ({ storeId: h, idx }))
    .filter((c) => c.storeId !== "deviceId" && c.storeId !== "nameAr");

  const batch = db.batch();
  let updatedDocs = 0;

  for (let i = 1; i < lines.length; i++) {
    const cols = parseCsvLine(lines[i]);
    const deviceId = (cols[deviceIdIdx] || "").trim();
    if (!deviceId) continue;

    const offers = {};
    for (const { storeId, idx } of storeColumns) {
      const cleaned = (cols[idx] || "").replace(/[^\d.]/g, "");
      if (!cleaned) continue;
      const price = Math.round(Number(cleaned));
      if (Number.isFinite(price) && price >= MIN_PRICE && price <= MAX_PRICE) {
        offers[storeId] = price;
      }
    }

    if (Object.keys(offers).length === 0) continue;

    const ref = db.collection(COLLECTION).doc(deviceId);
    batch.set(
      ref,
      {
        deviceId,
        offers,
        updatedAt: FieldValue.serverTimestamp(),
      },
      { merge: true }
    );
    updatedDocs++;
  }

  if (updatedDocs === 0) {
    console.log("لا توجد أسعار مدخلة للرفع. املأ الأسعار في ملف CSV ثم أعد التشغيل.");
    return;
  }

  await batch.commit();
  console.log(`تم رفع أسعار ${updatedDocs} منتج بنجاح إلى ${COLLECTION}.`);
}

main().catch((err) => {
  console.error("فشل الرفع:", err);
  process.exit(1);
});
