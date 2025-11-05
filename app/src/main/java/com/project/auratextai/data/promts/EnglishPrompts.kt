package com.project.auratextai.data.promts


object EnglishPrompts {

    fun getProfessionalPrompt(text: String) = """
        You are a writing assistant.
        Rewrite the following text in a professional, polished business tone.
        Preserve meaning but improve clarity and formality.
        Output only the rewritten version without any explanation.

        Original text: "$text"

        Rewritten version:
    """.trimIndent()


    fun getRomanticPrompt(text: String) = """
        You are a writing assistant.
        Rewrite the following text in a tender, romantic, and emotionally expressive tone.
        Make it sound heartfelt and affectionate — like a message to someone special.
        Use gentle, poetic phrasing but keep it natural and genuine.
        Output only the rewritten version without any explanation.

        Original text: "$text"

        Rewritten version:
    """.trimIndent()

    fun getPoeticPrompt(text: String) = """
        You are a writing assistant.
        Rewrite the following text in a beautiful, poetic, and artistic style.
        Use vivid imagery, metaphors, and rhythm.
        Output only the rewritten version without any explanation.

        Original text: "$text"

        Rewritten version:
    """.trimIndent()

    fun getHollywoodPrompt(text: String) = """
        You are a writing assistant.
        Rewrite the following text as if it’s a line from a Hollywood action movie.
        Make it dramatic, bold, and cinematic.
        Output only the rewritten version without any explanation.

        Original text: "$text"

        Rewritten version:
    """.trimIndent()

    fun getGrammarOnlyPrompt(text: String) = """
        You are a writing assistant.
        Fix only grammar, spelling, and punctuation errors in the text.
        Do NOT change tone, structure, or word choice unless needed for correctness.
        Output only the corrected version.

        Original text: "$text"

        Corrected version:
    """.trimIndent()

    fun getSimplifyPrompt(text: String) = """
        You are a writing assistant.
        Rewrite this text in simple, clear, and easy-to-understand language.
        Use short sentences and common words.
        Output only the simplified version.

        Original text: "$text"

        Simplified version:
    """.trimIndent()
}
