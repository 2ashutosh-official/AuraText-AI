package com.project.auratextai.data.promts

import com.project.auratextai.data.model.ToneType


object PromptBuilder {

    fun buildPrompt(toneType: ToneType?,text:String?): String {

        val safeText =text?.takeIf { it.isNotBlank() }?:return ""
        val safeToneType = toneType?:ToneType.SIMPLE
       return when(safeToneType){
            ToneType.PROFESSIONAL -> EnglishPrompts.getProfessionalPrompt(safeText)
            ToneType.POETIC -> EnglishPrompts.getPoeticPrompt(safeText)
            ToneType.ROMANTIC -> EnglishPrompts.getRomanticPrompt(safeText)
            ToneType.DRAMATIC -> EnglishPrompts.getHollywoodPrompt(safeText)
            ToneType.GRAMMAR -> EnglishPrompts.getGrammarOnlyPrompt(safeText)
            ToneType.SIMPLE -> EnglishPrompts.getSimplifyPrompt(safeText)

        }
    }
}