package com.example.memestreamproto.db.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.memestreamproto.db.entities.MemeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MemeDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeme(meme: MemeEntity)

//    @Query("SELECT * FROM memes ORDER BY timestamp DESC")
//    suspend fun getAllMemes(): List<MemeEntity>

    @Query("SELECT * FROM memes ORDER BY timestamp DESC")
    fun getAllMemes(): Flow<List<MemeEntity>>

//    error: Not sure how to convert a Cursor to this method's return type (java.lang.Object).
//    public abstract java.laStore Locally First, Then Sync with Remote Server
//Store on Remote Server First, Then Cache Locally
//Hybrid Approachng.Object getUnsyncedMemes(@org.jetbrains.annotations.NotNull()
//    ^
//    @Query("SELECT * FROM memes WHERE synced = 0")
//    suspend fun getUnsyncedMemes(): List<MemeEntity>

    @Query("SELECT * FROM memes WHERE synced = 0")
    fun getUnsyncedMemes(): Flow<List<MemeEntity>>


    @Update
    suspend fun updateMeme(meme: MemeEntity)

    @Delete
    suspend fun deleteMeme(meme: MemeEntity)
}