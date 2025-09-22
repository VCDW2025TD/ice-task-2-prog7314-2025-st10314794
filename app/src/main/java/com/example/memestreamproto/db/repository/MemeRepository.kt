package com.example.memestreamproto.db.repository

import com.example.memestreamproto.apiService.ApiService
import com.example.memestreamproto.apiService.MemeApiService
import com.example.memestreamproto.data.Gif
import com.example.memestreamproto.data.MemePost
import com.example.memestreamproto.db.daos.MemeDao
import com.example.memestreamproto.db.entities.MemeEntity

//class MemeRepository(
//    private val memeDao: MemeDAO
//) {
//    suspend fun getMemes(): List<MemeEntity> {
//        return try {
//            // Try online
//            val response = MemeRetrofitObject.instance.getMemes()
//            if (response.isSuccessful) {
//                val memes = response.body()!!
//                // Save/replace in local DB
//                memes.forEach {
//                    memeDao.insertMeme(
//                        MemeEntity(
//                            userId = it.userId,
//                            imageUrl = it.imageUrl,
//                            caption = it.caption,
//                            lat = it.lat,
//                            lng = it.lng,
//                            timestamp = it.timestamp.toLong(),
//                            synced = true
//                        )
//                    )
//                }
//                memes.map { it.toEntity() } // Convert to MemeEntity
//            } else {
//                memeDao.getAllMemes() // Fallback offline
//            }
//        } catch (e: Exception) {
//            memeDao.getAllMemes() // Offline fallback
//        }
//    }
//
//    suspend fun addMemeOffline(meme: MemeEntity) {
//        memeDao.insertMeme(meme.copy(synced = false))
//    }
//
//    suspend fun syncMemes() {
//        val unsynced = memeDao.getUnsyncedMemes()
//        unsynced.forEach { meme ->
//            try {
//                val response = MemeRetrofitObject.instance.postMeme(
//                    meme.toApiModel()
//                )
//                if (response.isSuccessful) {
//                    memeDao.updateMeme(meme.copy(synced = true))
//                }
//            } catch (_: Exception) {}
//        }
//    }
//}



class MemeRepository(
    private val memeDao: MemeDao,
    private val apiService: ApiService,
    private val postApiService: MemeApiService

) {

    suspend fun getAllMemes() = memeDao.getAllMemes()

//    suspend fun fetchMemes(isOnline: Boolean): List<MemeEntity> {
//        return if (isOnline) {
//            try {
//                val response = apiService.getTrending()
//                if (response.isSuccessful) {
//                    val memes = response.body() ?: emptyList()
//
//                    // Save to Room
//                    memes.forEach { memeDao.insertMeme(it.toEntity(isSynced = true)) }
//
//                    memes.map { it.toEntity(isSynced = true) }
//                } else {
//                    memeDao.getAllMemes().first() // fallback
//                }
//            } catch (e: Exception) {
//                memeDao.getAllMemes().first() // fallback
//            }
//        } else {
//            // Offline → just use cached memes
//            memeDao.getAllMemes().first()
//        }
//    }

    fun Gif.toEntity(): MemeEntity {
        return MemeEntity(
            userId = "giphy",
            imageUrl = this.images.original.url,
            caption = this.title,
            lat = null,
            lng = null,
            timestamp = System.currentTimeMillis(),
            synced = true
        )
    }
//    suspend fun fetchMemes(isOnline: Boolean): List<MemeEntity> {
//        return if (isOnline) {
//            try {
//                val response = apiService.getTrending()
//                val gifs = response.data
//
//                // Save to Room
//                gifs.forEach { memeDao.insertMeme(it.toEntity()) }
//
//                gifs.map { it.toEntity() }
//            } catch (e: Exception) {
//                memeDao.getAllMemes().first() // offline fallback
//            }
//        } else {
//            memeDao.getAllMemes().first()
//        }
//    }


//    suspend fun createMeme(meme: MemeEntity, isOnline: Boolean) {
//        if (isOnline) {
//            try {
//                val response = postApiService.postMeme(
//                    MemePost(
//                        meme.userId,
//                        meme.imageUrl,
//                        meme.caption,
//                        meme.lat,
//                        meme.lng,
//                        meme.timestamp.toString()
//                    )
//                )
//                if (response.isSuccessful) {
//                    memeDao.insertMeme(meme.copy(synced = true))
//                } else {
//                    memeDao.insertMeme(meme) // save as unsynced
//                }
//            } catch (e: Exception) {
//                memeDao.insertMeme(meme) // offline fallback
//            }
//        } else {
//            memeDao.insertMeme(meme) // offline
//        }
//    }

//    suspend fun syncMemes() {
////        val unsynced = memeDao.getUnsyncedMemes()
//        //With Flow
//        val unsynced = memeDao.getUnsyncedMemes().first() // collect first emission
//        for (meme in unsynced) {
//            try {
//                val response = postApiService.postMeme(
//                    MemePost(
//                        meme.userId,
//                        meme.imageUrl,
//                        meme.caption,
//                        meme.lat,
//                        meme.lng,
//                        meme.timestamp.toString()
//                    )
//                )
//                if (response.isSuccessful) {
//                    memeDao.updateMeme(meme.copy(synced = true))
//                }
//            } catch (e: Exception) {
//                // keep unsynced
//            }
//        }
//    }



    //added tjghfjdhfjdfhn
    suspend fun getMemes(isOnline: Boolean): List<MemePost> {
        return if (isOnline) {
            try {
                val response = apiService.getTrending()
                val memes = response.data.map { gif ->
                    MemePost(
                        userId = "giphy",
                        imageUrl = gif.images.original.url,
                        caption = gif.title ?: "",
                        lat = null,
                        lng = null,
                        timestamp = System.currentTimeMillis().toString(),
                        synced = true
                    )
                }
                // cache in DB
                memeDao.insertAll(memes)
                memes
            } catch (e: Exception) {
                // fallback to DB
                memeDao.getAllMemes()
            }
        } else {
            memeDao.getAllMemes()
        }
    }
}
