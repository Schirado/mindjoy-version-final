package com.mindjoy.app.models

data class Condition(
    val id: Int,
    val name: String,
    val description: String,
    val imageResId: Int,
    val type: ConditionType
)

enum class ConditionType {
    AUTISM,
    TDA,
    TDAH,
    MINDFULNESS // Added MINDFULNESS type
}
