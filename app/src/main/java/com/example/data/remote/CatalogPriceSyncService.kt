package com.example.data.remote

import com.example.data.local.PriceOverrideEntity
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.QuerySnapshot
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

data class CatalogSyncResult(
    val overrides: List<PriceOverrideEntity>,
    val docsCount: Int,
    val syncedAtMs: Long
)

/**
 * Streams real-time store price updates from the public read-only `/catalog_prices`
 * collection in Firestore. No client writes are performed or permitted.
 */
class CatalogPriceSyncService(
    private val db: FirebaseFirestore
) {
    fun observeLatestPrices(): Flow<CatalogSyncResult> = flow {
        emitAll(
            db.collection(COLLECTION_CATALOG_PRICES)
                .snapshots()
                .map { snapshot -> parseSnapshot(snapshot) }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    handleFirestoreError(firestoreError ?: error, OperationType.LIST, COLLECTION_CATALOG_PRICES)
                    throw error
                }
        )
    }

    suspend fun fetchLatestPrices(): Result<CatalogSyncResult> {
        return try {
            val snapshot = db.collection(COLLECTION_CATALOG_PRICES)
                .get()
                .await()
            Result.success(parseSnapshot(snapshot))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, COLLECTION_CATALOG_PRICES)
            Result.failure(e)
        }
    }

    private fun parseSnapshot(snapshot: QuerySnapshot): CatalogSyncResult {
        val nowMs = System.currentTimeMillis()
        val overrides = mutableListOf<PriceOverrideEntity>()
        var validDocs = 0

        for (doc in snapshot.documents) {
            val deviceId = doc.getString("deviceId")?.takeIf { it.isNotBlank() } ?: doc.id
            @Suppress("UNCHECKED_CAST")
            val offersMap = doc.get("offers") as? Map<String, Any?> ?: continue
            val updatedAtMs = doc.getTimestamp(
                "updatedAt",
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            )?.toDate()?.time ?: nowMs

            var addedForDoc = false
            for ((storeId, rawPrice) in offersMap) {
                val price = (rawPrice as? Number)?.toInt() ?: continue
                if (storeId.isBlank() || price !in MIN_VALID_PRICE_EGP..MAX_VALID_PRICE_EGP) continue
                overrides.add(
                    PriceOverrideEntity(
                        overrideKey = "${deviceId}_$storeId",
                        deviceId = deviceId,
                        storeId = storeId,
                        priceEgp = price,
                        updatedAt = updatedAtMs
                    )
                )
                addedForDoc = true
            }
            if (addedForDoc) validDocs++
        }

        return CatalogSyncResult(
            overrides = overrides,
            docsCount = validDocs,
            syncedAtMs = nowMs
        )
    }

    companion object {
        const val COLLECTION_CATALOG_PRICES = "catalog_prices"
        private const val MIN_VALID_PRICE_EGP = 100
        private const val MAX_VALID_PRICE_EGP = 5_000_000
    }
}
