package com.manus.scrollguard.service

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.graphics.PixelFormat
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.widget.Button
import android.widget.TextView
import com.google.gson.Gson
import com.manus.scrollguard.R
import com.manus.scrollguard.data.AppDatabase
import com.manus.scrollguard.data.ScrollGuardRepository
import com.manus.scrollguard.data.UsageRecord
import com.manus.scrollguard.model.DetectionConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.Calendar

class ScrollGuardService : AccessibilityService() {

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private lateinit var repository: ScrollGuardRepository
    private lateinit var detectionConfig: DetectionConfig
    
    private var windowManager: WindowManager? = null
    private var overlayView: View? = null
    private var isOverlayShowing = false

    private var currentTrackingPackage: String? = null
    private var lastDetectionTime: Long = 0
    private val handler = Handler(Looper.getMainLooper())

    override fun onServiceConnected() {
        val db = AppDatabase.getDatabase(this)
        repository = ScrollGuardRepository(db.usageDao(), db.configDao())
        loadDetectionConfig()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
    }

    private fun loadDetectionConfig() {
        try {
            val json = assets.open("detection_config.json").bufferedReader().use { it.readText() }
            detectionConfig = Gson().fromJson(json, DetectionConfig::class.java)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        val packageName = event.packageName?.toString() ?: return
        val rootNode = rootInActiveWindow ?: return

        val appDetection = detectionConfig.apps.find { it.packageName == packageName } ?: return

        var isWatchingShortForm = false
        for (pattern in appDetection.patterns) {
            val nodes = rootNode.findAccessibilityNodeInfosByViewId(pattern.viewId)
            if (nodes != null && nodes.isNotEmpty()) {
                isWatchingShortForm = true
                break
            }
        }

        if (isWatchingShortForm) {
            checkBlocking(packageName)
            trackUsage(packageName)
        } else {
            stopTracking()
        }
    }

    private fun checkBlocking(packageName: String) {
        serviceScope.launch {
            val config = repository.getConfig(packageName) ?: return@launch
            if (!config.isBlockingEnabled) return@launch

            val now = Calendar.getInstance()
            val currentTime = String.format("%02d:%02d", now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE))
            
            val isWithinTimeWindow = currentTime >= config.blockStartTime && currentTime <= config.blockEndTime
            val todayCount = repository.getTodayCount(packageName)
            val todayMinutes = repository.getTodayMinutes(packageName)
            
            val isOverQuota = todayCount >= config.dailyQuotaCount || todayMinutes >= config.dailyQuotaMinutes

            if (isWithinTimeWindow || isOverQuota) {
                handler.post { showOverlay(packageName) }
            }
        }
    }

    private fun trackUsage(packageName: String) {
        val now = System.currentTimeMillis()
        if (currentTrackingPackage == packageName) {
            val duration = (now - lastDetectionTime) / 1000
            if (duration > 0) {
                serviceScope.launch {
                    repository.updateLastRecordDuration(duration)
                }
                lastDetectionTime = now
            }
        } else {
            currentTrackingPackage = packageName
            lastDetectionTime = now
            serviceScope.launch {
                repository.insertRecord(UsageRecord(
                    packageName = packageName,
                    timestamp = now,
                    type = getAppType(packageName)
                ))
            }
        }
    }

    private fun stopTracking() {
        currentTrackingPackage = null
    }

    private fun getAppType(packageName: String): String {
        return when (packageName) {
            "com.instagram.android" -> "reel"
            "com.google.android.youtube" -> "short"
            "com.snapchat.android" -> "spotlight"
            else -> "unknown"
        }
    }

    private fun showOverlay(packageName: String) {
        if (isOverlayShowing) return

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )
        params.gravity = Gravity.CENTER

        overlayView = LayoutInflater.from(this).inflate(R.layout.overlay_block, null)
        val btnBack = overlayView?.findViewById<Button>(R.id.btn_back_home)
        val tvMessage = overlayView?.findViewById<TextView>(R.id.tv_block_message)
        
        tvMessage?.text = "You're trying to watch Reels on ${packageName.split(".").last().capitalize()}.\nFocus on your goals!"

        btnBack?.setOnClickListener {
            performGlobalAction(GLOBAL_ACTION_HOME)
            hideOverlay()
        }

        windowManager?.addView(overlayView, params)
        isOverlayShowing = true
    }

    private fun hideOverlay() {
        if (isOverlayShowing && overlayView != null) {
            windowManager?.removeView(overlayView)
            overlayView = null
            isOverlayShowing = false
        }
    }

    override fun onInterrupt() {}
}
