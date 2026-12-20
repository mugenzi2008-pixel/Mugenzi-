package com.mugenzi.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ChatMessage::class],
    version = 1,
    exportSchema = false
)
abstract class MugenziDatabase : RoomDatabase() {

    abstract fun chatDao(): ChatDao

    companion object {
        @Volatile
        private var INSTANCE: MugenziDatabase? = null

        fun getDatabase(context: Context): MugenziDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MugenziDatabase::class.java,
                    "mugenzi_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
