package com.example.data.remote

import com.example.data.model.CityRegion
import com.example.data.model.PriceAlert
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class CloudUserRepository(
    private val db: FirebaseFirestore,
    private val currentUserId: String
) {
    private val auth = Firebase.auth

    private fun requireUserId(): String {
        val uid = auth.currentUser?.uid
            ?: throw IllegalStateException("يجب تسجيل الدخول بحساب جوجل أولاً.")
        check(uid == currentUserId) { "تغير حساب المستخدم الحالي؛ تم إيقاف العملية." }
        return uid
    }

    private fun profileDoc(uid: String) =
        db.collection("users").document(uid).collection("private").document("profile")

    private fun favoritesCol(uid: String) =
        db.collection("users").document(uid).collection("favorites")

    private fun alertsCol(uid: String) =
        db.collection("users").document(uid).collection("price_alerts")

    fun observeProfile(): Flow<CloudUserProfile?> = flow {
        val path = "users/$currentUserId/private/profile"
        emitAll(
            profileDoc(currentUserId)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            CloudUserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else null
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == currentUserId) {
                        handleFirestoreError(firestoreError ?: error, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeFavoriteIds(): Flow<Set<String>> = flow {
        val path = "users/$currentUserId/favorites"
        emitAll(
            favoritesCol(currentUserId)
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.mapNotNull { doc ->
                        doc.toObject(
                            CloudFavorite::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )?.deviceId?.takeIf { it.isNotBlank() } ?: doc.id
                    }.toSet()
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == currentUserId) {
                        handleFirestoreError(firestoreError ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observePriceAlerts(): Flow<List<PriceAlert>> = flow {
        val path = "users/$currentUserId/price_alerts"
        emitAll(
            alertsCol(currentUserId)
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.mapNotNull { doc ->
                        val data = doc.toObject(
                            CloudPriceAlert::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        ) ?: return@mapNotNull null
                        val ts = data.createdAt?.toDate()?.time ?: 0L
                        PriceAlert(
                            deviceId = data.deviceId.ifBlank { doc.id },
                            targetPriceEgp = data.targetPriceEgp.toInt(),
                            isActive = data.active,
                            createdAt = ts
                        )
                    }.sortedByDescending { it.createdAt }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == currentUserId) {
                        handleFirestoreError(firestoreError ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureProfileExists(
        defaultName: String,
        defaultEmail: String
    ): Result<Unit> {
        var docPath = "users/$currentUserId/private/profile"
        return try {
            val uid = requireUserId()
            val ref = profileDoc(uid)
            docPath = ref.path
            val snap = ref.get().await()
            if (!snap.exists()) {
                val cleanName = defaultName.trim().ifBlank { "مستخدم على كام" }.take(80)
                val cleanEmail = defaultEmail.trim().take(120)
                val payload = mutableMapOf<String, Any>(
                    "userId" to uid,
                    "displayName" to cleanName,
                    "cityRegion" to CityRegion.ALL.name,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                if (cleanEmail.isNotEmpty()) payload["email"] = cleanEmail
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveProfile(
        displayName: String,
        email: String,
        phoneNumber: String,
        cityRegion: CityRegion
    ): Result<Unit> {
        var docPath = "users/$currentUserId/private/profile"
        return try {
            val uid = requireUserId()
            val cleanName = displayName.trim().ifBlank { "مستخدم على كام" }.take(80)
            val cleanEmail = email.trim().take(120)
            val cleanPhone = phoneNumber.trim().take(20)
            val ref = profileDoc(uid)
            docPath = ref.path
            val snap = ref.get().await()
            if (snap.exists()) {
                ref.update(
                    mapOf(
                        "displayName" to cleanName,
                        "email" to cleanEmail,
                        "phoneNumber" to cleanPhone,
                        "cityRegion" to cityRegion.name,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = mutableMapOf<String, Any>(
                    "userId" to uid,
                    "displayName" to cleanName,
                    "email" to cleanEmail,
                    "phoneNumber" to cleanPhone,
                    "cityRegion" to cityRegion.name,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateRegion(region: CityRegion, fallbackName: String, fallbackEmail: String): Result<Unit> {
        var docPath = "users/$currentUserId/private/profile"
        return try {
            val uid = requireUserId()
            val ref = profileDoc(uid)
            docPath = ref.path
            val snap = ref.get().await()
            if (snap.exists()) {
                ref.update(
                    mapOf(
                        "cityRegion" to region.name,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = mutableMapOf<String, Any>(
                    "userId" to uid,
                    "displayName" to fallbackName.trim().ifBlank { "مستخدم على كام" }.take(80),
                    "cityRegion" to region.name,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                val cleanEmail = fallbackEmail.trim().take(120)
                if (cleanEmail.isNotEmpty()) payload["email"] = cleanEmail
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleFavorite(deviceId: String, currentlyFavorite: Boolean): Result<Unit> {
        var docPath = "users/$currentUserId/favorites/$deviceId"
        return try {
            val uid = requireUserId()
            val ref = favoritesCol(uid).document(deviceId)
            docPath = ref.path
            if (currentlyFavorite) {
                ref.delete().await()
            } else {
                ref.set(
                    mapOf(
                        "userId" to uid,
                        "deviceId" to deviceId,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(
                e,
                if (currentlyFavorite) OperationType.DELETE else OperationType.CREATE,
                docPath
            )
            Result.failure(e)
        }
    }

    suspend fun savePriceAlert(deviceId: String, targetPriceEgp: Int): Result<Unit> {
        var docPath = "users/$currentUserId/price_alerts/$deviceId"
        return try {
            val uid = requireUserId()
            val clampedTarget = targetPriceEgp.coerceIn(500, 1_000_000)
            val ref = alertsCol(uid).document(deviceId)
            docPath = ref.path
            val snap = ref.get().await()
            if (snap.exists()) {
                ref.update(
                    mapOf(
                        "targetPriceEgp" to clampedTarget.toLong(),
                        "active" to true,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                ref.set(
                    mapOf(
                        "userId" to uid,
                        "deviceId" to deviceId,
                        "targetPriceEgp" to clampedTarget.toLong(),
                        "active" to true,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleAlertActive(deviceId: String, active: Boolean): Result<Unit> {
        var docPath = "users/$currentUserId/price_alerts/$deviceId"
        return try {
            val uid = requireUserId()
            val ref = alertsCol(uid).document(deviceId)
            docPath = ref.path
            ref.update(
                mapOf(
                    "active" to active,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deletePriceAlert(deviceId: String): Result<Unit> {
        var docPath = "users/$currentUserId/price_alerts/$deviceId"
        return try {
            val uid = requireUserId()
            val ref = alertsCol(uid).document(deviceId)
            docPath = ref.path
            ref.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
