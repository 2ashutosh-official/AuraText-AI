package com.project.auratextai.data.model




data class RewriteResult(
    val originalText:String,
    val generatedText:String,
    val toneType: ToneType,
    val language: Language,
    val source:AIModelSource =AIModelSource.LOCAL,
    val timestamp: Long = System.currentTimeMillis(),
    val success:Boolean=true,
    val errorMsg:String?=null
)

enum class AIModelSource {
    LOCAL,   // Gemini Nano (on-device)
    CLOUD    // Gemini Flash via Firebase
}
