package com.smartstore.aicompanion.domain.model

data class AisleRoute(
    val title: String,
    val steps: List<String>,
    val estimatedMinutes: Int
)
