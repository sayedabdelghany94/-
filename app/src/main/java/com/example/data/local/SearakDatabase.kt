package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        FavoriteEntity::class,
        PriceAlertEntity::class,
        PreferenceEntity::class,
        RecentSearchEntity::class,
        PriceOverrideEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class SearakDatabase : RoomDatabase() {
    abstract fun searakDao(): SearakDao

    companion object {
        @Volatile
        private var INSTANCE: SearakDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `price_overrides` (
                        `overrideKey` TEXT NOT NULL,
                        `deviceId` TEXT NOT NULL,
                        `storeId` TEXT NOT NULL,
                        `priceEgp` INTEGER NOT NULL,
                        `updatedAt` INTEGER NOT NULL,
                        PRIMARY KEY(`overrideKey`)
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): SearakDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SearakDatabase::class.java,
                    "searak_egypt.db"
                ).addMigrations(MIGRATION_1_2)
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
