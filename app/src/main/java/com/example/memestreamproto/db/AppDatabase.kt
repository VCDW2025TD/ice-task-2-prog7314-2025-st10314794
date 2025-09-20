package com.example.memestreamproto.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.memestreamproto.db.daos.MemeDAO
import com.example.memestreamproto.db.entities.MemeEntity

@Database(entities = [MemeEntity::class], version = 1, exportSchema = false)

abstract class AppDatabase : RoomDatabase(){

    abstract fun memeDAO(): MemeDAO

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase{

            return INSTANCE?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "meme_db"
                ).fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

}