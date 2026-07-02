package com.manus.scrollguard.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_configs")
data class AppConfig(
    @PrimaryKey val packageName: String,
    val isBlockingEnabled: Boolean = true,
    val dailyQuotaCount: Int = 10,
    val dailyQuotaMinutes: Int = 30,
    val blockStartTime: String = "09:00", // HH:mm
    val blockEndTime: String = "18:00"    // HH:mm
)
