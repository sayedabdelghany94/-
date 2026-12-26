package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface SearakDao {
    @Query("SELECT deviceId FROM favorites ORDER BY addedAt DESC")
    fun observeFavoriteIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE deviceId = :deviceId")
    suspend fun deleteFavorite(deviceId: String)

    @Query("SELECT * FROM price_alerts ORDER BY createdAt DESC")
    fun observePriceAlerts(): Flow<List<PriceAlertEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPriceAlert(alert: PriceAlertEntity)

    @Query("UPDATE price_alerts SET isActive = :isActive WHERE deviceId = :deviceId")
    suspend fun setAlertActive(deviceId: String, isActive: Boolean)

    @Query("DELETE FROM price_alerts WHERE deviceId = :deviceId")
    suspend fun deletePriceAlert(deviceId: String)

    @Query("SELECT value FROM preferences WHERE key = :key LIMIT 1")
    fun observePreference(key: String): Flow<String?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setPreference(preference: PreferenceEntity)

    @Query("SELECT query FROM recent_searches ORDER BY searchedAt DESC LIMIT 6")
    fun observeRecentSearches(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecentSearch(entry: RecentSearchEntity)

    @Query("DELETE FROM recent_searches")
    suspend fun clearRecentSearches()

    @Query("SELECT * FROM price_overrides")
    fun observePriceOverrides(): Flow<List<PriceOverrideEntity>>

    @Query("DELETE FROM price_overrides")
    suspend fun clearPriceOverrides()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPriceOverrides(items: List<PriceOverrideEntity>)

    @Transaction
    suspend fun replacePriceOverrides(items: List<PriceOverrideEntity>) {
        clearPriceOverrides()
        if (items.isNotEmpty()) {
            insertPriceOverrides(items)
        }
    }
}
