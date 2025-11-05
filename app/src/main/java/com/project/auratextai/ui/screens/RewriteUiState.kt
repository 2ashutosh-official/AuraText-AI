package com.project.auratextai.ui.screens

import com.project.auratextai.data.model.ToneType

data class RewriteUiState(
    val inputText: String = "",
    val rewrittenText: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val lastToneUsed: ToneType? = null
)
