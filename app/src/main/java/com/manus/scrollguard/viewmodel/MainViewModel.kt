package com.manus.scrollguard.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.manus.scrollguard.data.AppConfig
import com.manus.scrollguard.data.AppDatabase
import com.manus.scrollguard.data.ScrollGuardRepository
import com.manus.scrollguard.data.UsageRecord
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ScrollGuardRepository

    val todayRecords: Flow<List<UsageRecord>>
    val allConfigs: Flow<List<AppConfig>>

    init {
        val db = AppDatabase.getDatabase(application)
        repository = ScrollGuardRepository(db.usageDao(), db.configDao())
        todayRecords = repository.todayRecords
        allConfigs = repository.allConfigs
    }

    fun updateConfig(config: AppConfig) {
        viewModelScope.launch {
            repository.saveConfig(config)
        }
    }
}
