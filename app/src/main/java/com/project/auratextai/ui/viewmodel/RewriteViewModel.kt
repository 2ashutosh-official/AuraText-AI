package com.project.auratextai.ui.viewmodel

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.project.auratextai.data.model.ToneType
import com.project.auratextai.data.repository.AIRepository
import com.project.auratextai.ui.screens.RewriteUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RewriteViewModel(
    private val aiRepository: AIRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RewriteUiState())
    val uiState: StateFlow<RewriteUiState> = _uiState.asStateFlow()

    fun updateInputText(text: String) {
        _uiState.update { it.copy(inputText = text) }
    }

    fun rewriteText(toneType: ToneType) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val result = aiRepository.rewriteText(
                text = _uiState.value.inputText,
                tone = toneType,
//                useCloud = !aiRepository.isOnDeviceAvailable()
            )

            result.onSuccess { rewritten ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        rewrittenText = rewritten,
                        lastToneUsed = toneType
                    )
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Unknown error"
                    )
                }
            }
        }
    }

    fun copyToClipboard(context: Context) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Rewritten Text", _uiState.value.rewrittenText)
        clipboard.setPrimaryClip(clip)
    }
    fun clearResult(){
        _uiState.update {
            it.copy(
                rewrittenText = "",
                error = null,
                lastToneUsed = null
            )
        }
    }
    fun clearError(){
        _uiState.update {
            it.copy(
                error = null,
            )
        }
    }
}

