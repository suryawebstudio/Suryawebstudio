package com.manus.scrollguard.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usage_records")
data class UsageRecord(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val packageName: String,
    val timestamp: Long, // milliseconds
    val durationSeconds: Long = 0,
    val type: String // "reel", "short", "spotlight"
)
