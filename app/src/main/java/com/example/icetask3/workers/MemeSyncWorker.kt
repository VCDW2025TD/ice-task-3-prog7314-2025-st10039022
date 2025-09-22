package com.example.icetask3.workers

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.icetask3.data.MemeRepository

class MemeSyncWorker(
    context: Context,
    params: WorkerParameters,
    private val repository: MemeRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            repository.refreshMemes() // fetch memes from API & save to Room
            Result.success()
        } catch (e: Exception) {
            Result.retry() // retry if fails (network issues)
        }
    }
}
