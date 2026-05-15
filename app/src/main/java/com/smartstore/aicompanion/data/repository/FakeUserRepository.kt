package com.smartstore.aicompanion.data.repository

import com.smartstore.aicompanion.domain.model.UserProfile
import com.smartstore.aicompanion.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeUserRepository @Inject constructor() : UserRepository {
    override fun observeProfile(): Flow<UserProfile> =
        flowOf(
            UserProfile(
                name = "Maya Patel",
                email = "maya.patel@example.com",
                loyaltyTier = "Platinum",
                points = 8420,
                preferences = listOf("High protein", "Organic produce", "Weekly meal prep")
            )
        )
}
