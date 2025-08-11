package com.hyperverge.notificationagent.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NotificationDao {
    @Insert
    suspend fun insert(notification: NotificationEntity)

    @Query("SELECT * FROM notifications ORDER BY timestamp DESC")
    suspend fun getAll(): List<NotificationEntity>

    @Query("UPDATE notifications SET processed = 1 WHERE id = :id")
    suspend fun markProcessed(id: Long)
}
