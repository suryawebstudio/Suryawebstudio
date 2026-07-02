package com.manus.scrollguard

import android.app.Application
import androidx.work.*
import com.manus.scrollguard.data.AppConfig
import com.manus.scrollguard.data.AppDatabase
import com.manus.scrollguard.service.QuotaResetWorker
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.concurrent.TimeUnit

class ScrollGuardApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        scheduleDailyReset()
        initializeDefaultConfigs()
    }

    private fun scheduleDailyReset() {
        val resetRequest = PeriodicWorkRequestBuilder<QuotaResetWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(calculateDelayToMidnight(), TimeUnit.MILLISECONDS)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "DailyQuotaReset",
            ExistingPeriodicWorkPolicy.KEEP,
            resetRequest
        )
    }

    private fun calculateDelayToMidnight(): Long {
        val calendar = Calendar.getInstance()
        val now = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_YEAR, 1)
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis - now
    }

    private fun initializeDefaultConfigs() {
        val db = AppDatabase.getDatabase(this)
        val configDao = db.configDao()
        CoroutineScope(Dispatchers.IO).launch {
            val apps = listOf(
                "com.instagram.android",
                "com.google.android.youtube",
                "com.snapchat.android"
            )
            apps.forEach { pkg ->
                if (configDao.getConfigForApp(pkg) == null) {
                    configDao.saveConfig(AppConfig(packageName = pkg))
                }
            }
        }
    }
}
