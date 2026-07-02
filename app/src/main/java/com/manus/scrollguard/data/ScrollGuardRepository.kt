package com.manus.scrollguard.data

import kotlinx.coroutines.flow.Flow
import java.util.Calendar

class ScrollGuardRepository(private val usageDao: UsageDao, private val configDao: ConfigDao) {

    private fun getStartOfDay(): Long {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }

    val todayRecords: Flow<List<UsageRecord>> = usageDao.getTodayRecords(getStartOfDay())
    val allConfigs: Flow<List<AppConfig>> = configDao.getAllConfigs()

    suspend fun insertRecord(record: UsageRecord) = usageDao.insertRecord(record)
    
    suspend fun updateLastRecordDuration(durationSeconds: Long) {
        val lastRecord = usageDao.getLastRecord()
        if (lastRecord != null) {
            usageDao.updateRecord(lastRecord.copy(durationSeconds = lastRecord.durationSeconds + durationSeconds))
        }
    }

    suspend fun getConfig(packageName: String) = configDao.getConfigForApp(packageName)
    
    suspend fun saveConfig(config: AppConfig) = configDao.saveConfig(config)

    suspend fun getTodayCount(packageName: String): Int {
        return usageDao.getTodayRecordsForApp(packageName, getStartOfDay()).size
    }

    suspend fun getTodayMinutes(packageName: String): Int {
        val records = usageDao.getTodayRecordsForApp(packageName, getStartOfDay())
        return (records.sumOf { it.durationSeconds } / 60).toInt()
    }
}
