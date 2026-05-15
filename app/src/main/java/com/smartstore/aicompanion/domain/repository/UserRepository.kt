package com.smartstore.aicompanion.domain.repository

import com.smartstore.aicompanion.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun observeProfile(): Flow<UserProfile>
}
