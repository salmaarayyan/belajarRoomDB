package com.example.belajarucp2.room
//Menghubungkan entity dan DAO menjadi 1 database room
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Penonton::class], version = 1, exportSchema = false)
abstract class DatabasePenonton : RoomDatabase() {

    abstract fun penontonDao(): PenontonDao

    companion object {
        @Volatile
        private var Instance: DatabasePenonton? = null

        fun getDatabase(context: Context): DatabasePenonton {
            // Singleton pattern: hanya buat satu instance database
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    DatabasePenonton::class.java,
                    "penonton_database"
                )
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
