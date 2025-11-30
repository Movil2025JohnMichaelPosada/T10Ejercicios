package com.example.busschedule.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [BusSchedule::class],
    version = 1,
    exportSchema = false
) // Declara que esta base de datos contiene la entidad BusSchedule.
abstract class AppDatabase : RoomDatabase() {

    abstract fun busScheduleDao(): BusScheduleDao
    /*
    Room generará la implementación del DAO automáticamente.
    Este método nos permite acceder al DAO desde la DB.
     */

    companion object { // companion crea un objeto singleton perteneciente a la clase, similar a static en java.
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "bus_schedule.db"
                )
                    .createFromAsset("database/bus_schedule.db") // createFromAsset permite inicializar la base de datos con un archivo preexistente en assets
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
