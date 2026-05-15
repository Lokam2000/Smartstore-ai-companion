package com.smartstore.aicompanion.presentation.scanner

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class ScannerUiState(
    val status: String = "CameraX barcode scanner placeholder",
    val sampleBarcode: String = "SS-AI-00042",
    val lastScan: String? = null
)

class ScannerViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ScannerUiState())
    val uiState: StateFlow<ScannerUiState> = _uiState

    // TODO: Wire CameraX PreviewView, ML Kit barcode scanning, and runtime permission UX.

    fun simulateScan() {
        _uiState.update {
            it.copy(
                status = "Demo barcode recognized",
                lastScan = "${it.sampleBarcode} - Organic Honeycrisp Apples"
            )
        }
    }
}
