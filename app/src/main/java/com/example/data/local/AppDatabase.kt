package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        UnitProgressEntity::class,
        ReviewItemEntity::class,
        UserStatsEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun deutschDao(): DeutschDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE unit_progress ADD COLUMN learnDone INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE unit_progress ADD COLUMN practiceDone INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE unit_progress ADD COLUMN lastWeakTagsCsv TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE unit_progress ADD COLUMN testAttemptCount INTEGER NOT NULL DEFAULT 0")
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "deutsch_safar.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
