package com.nemesis.laprakpmob4

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [DataKtp::class], version = 1, exportSchema = false)
abstract class DatabaseKtp : RoomDatabase() {
    abstract fun KtpDao(): KtpDao
    companion object {
        @Volatile
        private var INSTANCE: DatabaseKtp? = null
        fun getDatabase(context: Context): DatabaseKtp {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseKtp::class.java,
                    "db_ktp"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
