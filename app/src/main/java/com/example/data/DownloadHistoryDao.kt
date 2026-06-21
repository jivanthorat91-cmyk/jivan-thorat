package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DownloadHistoryDao {
    @Query("SELECT * FROM download_history ORDER BY timestamp DESC")
    fun getAllHistory(): Flow<List<DownloadHistory>>

    @Query("SELECT * FROM download_history WHERE userId = :userId ORDER BY timestamp DESC")
    fun getHistoryByUser(userId: String): Flow<List<DownloadHistory>>

    @Query("UPDATE download_history SET userId = :userId WHERE userId = ''")
    suspend fun associateGuestDownloads(userId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: DownloadHistory)

    @Delete
    suspend fun deleteHistory(history: DownloadHistory)

    @Query("DELETE FROM download_history WHERE id = :id")
    suspend fun deleteHistoryById(id: Int)

    @Query("DELETE FROM download_history")
    suspend fun clearAllHistory()

    @Query("DELETE FROM download_history WHERE userId = :userId")
    suspend fun clearHistoryByUser(userId: String)
}
