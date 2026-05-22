package com.mejia.nodocivico.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mejia.nodocivico.data.local.ReporteEntity
import com.mejia.nodocivico.data.local.local.ReporteDao
@Database(
    entities = [ReporteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ReportDatabase : RoomDatabase() {

    abstract fun reportDao(): ReporteDao

    companion object {

        @Volatile
        private var INSTANCE: ReportDatabase? = null

        fun getDatabase(context: Context): ReportDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ReportDatabase::class.java,
                    "report_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}