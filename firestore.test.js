const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";
const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write profile, favorites, or price alerts", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 2000);
  await assertFails(unauthDb.doc(`users/${ALICE_UID}/private/profile`).get());
  await assertFails(
    unauthDb.doc(`users/${ALICE_UID}/private/profile`).set({
      userId: ALICE_UID,
      displayName: "Guest",
      cityRegion: "ALL",
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertFails(unauthDb.collection(`users/${ALICE_UID}/favorites`).get());
  await assertFails(unauthDb.collection(`users/${ALICE_UID}/price_alerts`).get());
});

test("Owner can create, read, and partially update private profile with phone and email", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);
  const profileRef = aliceDb.doc(`users/${ALICE_UID}/private/profile`);

  await assertSucceeds(
    profileRef.set({
      userId: ALICE_UID,
      displayName: "أحمد محمد",
      email: "ahmed@example.com",
      phoneNumber: "01012345678",
      cityRegion: "CAIRO_GIZA",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(profileRef.get());

  await assertSucceeds(
    profileRef.update({
      phoneNumber: "01122334455",
      cityRegion: "ALEX",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject shadow/unknown field
  await assertFails(
    profileRef.update({
      role: "admin",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject immutable createdAt modification
  await assertFails(
    profileRef.update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject future timestamp
  await assertFails(
    profileRef.update({
      displayName: "تم التعديل",
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Cross-user isolation protects private PII profile, favorites, and alerts", async () => {
  const now = new Date(Date.now() - 5000);
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx.firestore().doc(`users/${BOB_UID}/private/profile`).set({
      userId: BOB_UID,
      displayName: "Bob",
      email: "bob@example.com",
      phoneNumber: "01200000000",
      cityRegion: "DELTA",
      createdAt: now,
      updatedAt: now,
    });
    await ctx.firestore().doc(`users/${BOB_UID}/favorites/iphone_15`).set({
      userId: BOB_UID,
      deviceId: "iphone_15",
      createdAt: now,
    });
    await ctx.firestore().doc(`users/${BOB_UID}/price_alerts/iphone_15`).set({
      userId: BOB_UID,
      deviceId: "iphone_15",
      targetPriceEgp: 36000,
      active: true,
      createdAt: now,
      updatedAt: now,
    });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.doc(`users/${BOB_UID}/private/profile`).get());
  await assertFails(aliceDb.doc(`users/${BOB_UID}/private/profile`).update({ phoneNumber: "01000000000" }));
  await assertFails(aliceDb.collection(`users/${BOB_UID}/favorites`).get());
  await assertFails(aliceDb.doc(`users/${BOB_UID}/price_alerts/iphone_15`).delete());
});

test("Owner can manage favorites and price alerts with strict validation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 8000);

  // Favorites create, list, delete
  const favRef = aliceDb.doc(`users/${ALICE_UID}/favorites/samsung_s24_ultra`);
  await assertSucceeds(
    favRef.set({
      userId: ALICE_UID,
      deviceId: "samsung_s24_ultra",
      createdAt: created,
    })
  );
  await assertSucceeds(aliceDb.collection(`users/${ALICE_UID}/favorites`).get());
  await assertFails(favRef.update({ deviceId: "iphone_15" }));
  await assertSucceeds(favRef.delete());

  // Price alerts create, partial update, list, delete
  const alertRef = aliceDb.doc(`users/${ALICE_UID}/price_alerts/samsung_s24_ultra`);
  await assertSucceeds(
    alertRef.set({
      userId: ALICE_UID,
      deviceId: "samsung_s24_ultra",
      targetPriceEgp: 48000,
      active: true,
      createdAt: created,
      updatedAt: created,
    })
  );
  await assertSucceeds(aliceDb.collection(`users/${ALICE_UID}/price_alerts`).get());
  await assertSucceeds(
    alertRef.update({
      active: false,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  // Reject invalid target price below 500
  await assertFails(
    alertRef.update({
      targetPriceEgp: 100,
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertSucceeds(alertRef.delete());
});

test("Catalog prices are publicly readable by guests and users, and strictly read-only to clients", async () => {
  const now = new Date(Date.now() - 2000);
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx.firestore().doc("catalog_prices/iphone_16_pro_max").set({
      deviceId: "iphone_16_pro_max",
      offers: { dubaiphone: 72999, amazon_eg: 75800 },
      sourceNote: "تحديث آلي",
      updatedAt: now,
    });
  });

  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();

  await assertSucceeds(unauthDb.doc("catalog_prices/iphone_16_pro_max").get());
  await assertSucceeds(unauthDb.collection("catalog_prices").get());
  await assertSucceeds(aliceDb.doc("catalog_prices/iphone_16_pro_max").get());

  await assertFails(
    unauthDb.doc("catalog_prices/iphone_16_pro_max").set({
      deviceId: "iphone_16_pro_max",
      offers: { dubaiphone: 100 },
      updatedAt: now,
    })
  );
  await assertFails(
    aliceDb.doc("catalog_prices/iphone_16_pro_max").update({
      offers: { dubaiphone: 100 },
    })
  );
  await assertFails(aliceDb.doc("catalog_prices/iphone_16_pro_max").delete());
});
