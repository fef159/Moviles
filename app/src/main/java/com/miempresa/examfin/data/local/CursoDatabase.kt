package com.miempresa.examfin.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CursoEntity::class], version = 1)
abstract class CursoDatabase : RoomDatabase() {
    abstract fun cursoDao(): CursoDao

    companion object {
        @Volatile
        private var INSTANCE: CursoDatabase? = null

        fun getDatabase(context: Context): CursoDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    CursoDatabase::class.java,
                    "cursos_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}