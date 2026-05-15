package com.smartstore.aicompanion.presentation.navigation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smartstore.aicompanion.domain.model.AisleRoute
import com.smartstore.aicompanion.domain.repository.CartRepository
import com.smartstore.aicompanion.domain.usecase.GetAisleRouteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class StoreNavigationViewModel @Inject constructor(
    cartRepository: CartRepository,
    getAisleRoute: GetAisleRouteUseCase
) : ViewModel() {
    val route = cartRepository.observeCart()
        .map { getAisleRoute(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = AisleRoute("Loading route", emptyList(), 0)
        )
}
