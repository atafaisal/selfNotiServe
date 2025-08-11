package com.hyperverge.notificationagent.data

import android.content.Context

class NotificationRepository private constructor(private val context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val dao = db.notificationDao()

    companion object {
        @Volatile private var instance: NotificationRepository? = null
        fun getInstance(context: Context) =
            instance ?: synchronized(this) { instance ?: NotificationRepository(context).also { instance = it } }
    }

    suspend fun insert(entity: NotificationEntity) = dao.insert(entity)
    suspend fun getAll() = dao.getAll()
    suspend fun markProcessed(id: Long) = dao.markProcessed(id)
}
