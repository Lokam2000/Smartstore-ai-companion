package com.smartstore.aicompanion.domain.model

data class UserProfile(
    val name: String,
    val email: String,
    val loyaltyTier: String,
    val points: Int,
    val preferences: List<String>
)
