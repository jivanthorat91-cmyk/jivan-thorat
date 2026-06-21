package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "download_history")
data class DownloadHistory(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String = "", // empty means offline / local-only
    val originalUrl: String,
    val shortcode: String,
    val mediaType: String, // "video", "image", "carousel"
    val title: String,
    val thumbnailUrl: String,
    val timestamp: Long = System.currentTimeMillis(),
    val downloadSize: String, // "12.4 MB", "3.1 MB", etc.
    val quality: String // "1080p", "720p", "Original"
)
