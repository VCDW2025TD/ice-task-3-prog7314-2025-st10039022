package com.example.icetask3.data

import kotlinx.coroutines.flow.Flow

class MemeRepository(private val dao: MemeDao, private val api: MemeApi? = null) {

    val memes: Flow<List<Meme>> = dao.getAllMemes()

    suspend fun refreshMemes() {
        try {
            api?.let {
                val remoteMemes = it.getMemes() // Retrofit call
                dao.insertMemes(remoteMemes)
            }
        } catch (e: Exception) {
            // Network unavailable → fallback to cached data
        }
    }

    suspend fun addMeme(meme: Meme) {
        dao.insertMeme(meme)
    }
}
