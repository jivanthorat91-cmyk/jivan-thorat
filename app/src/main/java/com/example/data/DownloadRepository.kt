package com.example.data

import kotlinx.coroutines.flow.Flow

class DownloadRepository(
    private val downloadHistoryDao: DownloadHistoryDao,
    private val userDao: UserDao
) {
    val allHistory: Flow<List<DownloadHistory>> = downloadHistoryDao.getAllHistory()
    val allItems: Flow<List<DownloadHistory>> = allHistory

    fun getHistoryByUser(userId: String): Flow<List<DownloadHistory>> {
        return downloadHistoryDao.getHistoryByUser(userId)
    }

    suspend fun associateGuestDownloads(userId: String) {
        downloadHistoryDao.associateGuestDownloads(userId)
    }

    suspend fun insert(history: DownloadHistory) {
        downloadHistoryDao.insertHistory(history)
    }

    suspend fun delete(history: DownloadHistory) {
        downloadHistoryDao.deleteHistory(history)
    }

    suspend fun deleteById(id: Int) {
        downloadHistoryDao.deleteHistoryById(id)
    }

    suspend fun clearAll() {
        downloadHistoryDao.clearAllHistory()
    }

    suspend fun clearHistoryByUser(userId: String) {
        downloadHistoryDao.clearHistoryByUser(userId)
    }

    // User Operations
    suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)
    }

    suspend fun registerUser(user: User) {
        userDao.registerUser(user)
    }

    suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }

    suspend fun deleteUser(user: User) {
        userDao.deleteUser(user)
    }
}
