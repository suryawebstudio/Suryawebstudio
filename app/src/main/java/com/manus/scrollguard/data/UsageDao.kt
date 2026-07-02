package com.manus.scrollguard.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UsageDao {
    @Insert
    suspend fun insertRecord(record: UsageRecord)

    @Update
    suspend fun updateRecord(record: UsageRecord)

    @Query("SELECT * FROM usage_records WHERE timestamp >= :startOfDay ORDER BY timestamp DESC")
    fun getTodayRecords(startOfDay: Long): Flow<List<UsageRecord>>

    @Query("SELECT * FROM usage_records WHERE packageName = :packageName AND timestamp >= :startOfDay")
    suspend fun getTodayRecordsForApp(packageName: String, startOfDay: Long): List<UsageRecord>

    @Query("SELECT * FROM usage_records WHERE timestamp >= :since")
    fun getRecordsSince(since: Long): Flow<List<UsageRecord>>

    @Query("SELECT * FROM usage_records ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLastRecord(): UsageRecord?
}

@Dao
interface ConfigDao {
    @Query("SELECT * FROM app_configs")
    fun getAllConfigs(): Flow<List<AppConfig>>

    @Query("SELECT * FROM app_configs WHERE packageName = :packageName")
    suspend fun getConfigForApp(packageName: String): AppConfig?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveConfig(config: AppConfig)
}
