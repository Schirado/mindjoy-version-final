package com.mindjoy.app.models

data class TherapyVideo(
    val id: String,
    val title: String,
    val description: String,
    val youtubeId: String,
    val thumbnailResId: Int,
    val startTime: Int = 0
)
