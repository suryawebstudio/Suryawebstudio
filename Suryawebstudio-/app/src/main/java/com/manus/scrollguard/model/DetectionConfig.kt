package com.manus.scrollguard.model

import com.google.gson.annotations.SerializedName

data class DetectionConfig(
    @SerializedName("apps") val apps: List<AppDetection>
)

data class AppDetection(
    @SerializedName("package_name") val packageName: String,
    @SerializedName("name") val name: String,
    @SerializedName("detection_patterns") val patterns: List<DetectionPattern>
)

data class DetectionPattern(
    @SerializedName("view_id") val viewId: String,
    @SerializedName("description") val description: String
)
