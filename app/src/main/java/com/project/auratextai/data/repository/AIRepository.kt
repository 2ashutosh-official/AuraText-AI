package com.project.auratextai.data.repository

import com.project.auratextai.data.model.Language
import com.project.auratextai.data.model.RewriteResult
import com.project.auratextai.data.model.ToneType
/**
 * Rewrites the given text using the specified tone and language.
 *
 * @param text The input text to be rewritten.
 * @param tone The desired tone for the rewritten text.
 * @param language The language of the input text (currently only supports ENGLISH).
 * @return A RewriteResult object containing the result or error details.
 */
interface AIRepository {


        suspend fun rewriteText(
            text: String,
            tone: ToneType,
            language: Language = Language.ENGLISH
        ): Result<String>



}