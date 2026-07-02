package com.manus.scrollguard.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.manus.scrollguard.data.AppConfig
import com.manus.scrollguard.data.UsageRecord
import com.manus.scrollguard.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: MainViewModel) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val todayRecords by viewModel.todayRecords.collectAsState(initial = emptyList())
    val allConfigs by viewModel.allConfigs.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("ScrollGuard") })
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.ShowChart, contentDescription = "Stats") },
                    label = { Text("Stats") },
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") },
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 }
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            if (selectedTab == 0) {
                StatsTab(todayRecords)
            } else {
                SettingsTab(allConfigs, viewModel::updateConfig)
            }
        }
    }
}

@Composable
fun StatsTab(records: List<UsageRecord>) {
    val stats = records.groupBy { it.packageName }.mapValues { entry ->
        val count = entry.value.size
        val minutes = entry.value.sumOf { it.durationSeconds } / 60
        Pair(count, minutes)
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text("Today's Usage", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
        }
        items(stats.toList()) { (pkg, data) ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(pkg.split(".").last().capitalize(), fontWeight = FontWeight.Bold)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Reels Viewed: ${data.first}")
                        Text("Time: ${data.second}m")
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsTab(configs: List<AppConfig>, onUpdate: (AppConfig) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text("Blocking Settings", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
        }
        items(configs) { config ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(config.packageName.split(".").last().capitalize(), modifier = Modifier.weight(1), fontWeight = FontWeight.Bold)
                        Switch(checked = config.isBlockingEnabled, onCheckedChange = { 
                            onUpdate(config.copy(isBlockingEnabled = it))
                        })
                    }
                    Text("Daily Quota: ${config.dailyQuotaCount} reels / ${config.dailyQuotaMinutes} mins")
                    Text("Active: ${config.blockStartTime} - ${config.blockEndTime}")
                }
            }
        }
    }
}
