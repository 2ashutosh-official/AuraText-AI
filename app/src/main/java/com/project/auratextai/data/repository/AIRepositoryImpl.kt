package com.project.auratextai.data.repository

import android.content.Context
import android.util.Log
import com.google.common.util.concurrent.ListenableFuture
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.app
import com.google.mlkit.genai.rewriting.RewriterOptions
import com.google.mlkit.genai.rewriting.Rewriting
import com.google.mlkit.genai.rewriting.RewritingRequest
import com.project.auratextai.data.model.Language
import com.project.auratextai.data.model.ToneType
import com.project.auratextai.data.promts.PromptBuilder
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException



class AIRepositoryImpl(val context: Context):AIRepository {


//

     override suspend fun rewriteText(
        text: String,
        tone: ToneType,
        language: Language
    ): Result<String> {
        //1️⃣ Map ToneType → MLKit OutputType
        val outputType = when (tone) {
            ToneType.PROFESSIONAL -> RewriterOptions.OutputType.PROFESSIONAL
            ToneType.POETIC, ToneType.ROMANTIC -> RewriterOptions.OutputType.ELABORATE
            ToneType.DRAMATIC -> RewriterOptions.OutputType.ELABORATE
            ToneType.GRAMMAR -> RewriterOptions.OutputType.REPHRASE
            ToneType.SIMPLE -> RewriterOptions.OutputType.SHORTEN
        }


        val options = RewriterOptions.builder(context)
            .setOutputType(outputType)
            .build()
        val client = Rewriting.getClient(options)

         return try {
//             val request = RewritingRequest.builder(text).build()
//             // 2️⃣do model call with runInference Convert ListenableFuture to coroutine
//             val result = client.runInference(request).await()
//
//             val rewritten = result.results.firstOrNull()?.text ?: text
//             Result.success(rewritten)
             rewriteWithFirebase(text,tone,language)
         } catch (e: Exception) {
             //3️⃣ fallback with firebase gemini api
             if (e.message?.contains("AI core",ignoreCase = true) == true){

                 Log.e("AIRepository", "AI Core missing — falling back to Gemini Flash.")

                 rewriteWithFirebase(text,tone,language)

             }else{
                 Log.e("AIRepository", "Rewrite failed: ${e.localizedMessage}")
                 Result.failure(e)
             }

         } finally {
             client.close()
         }
        }


    }

private suspend fun rewriteWithFirebase(
    text: String,
    tone: ToneType,
    language: Language
): Result<String> = /*repeat(3){ attempt->*/
    try {
        val prompt = PromptBuilder.buildPrompt(tone,text)
        // Create Vertex AI client using Gemini Flash model

        val model = vertexModel()

        val response = model.generateContent(prompt)
        val rewritten = response.text ?: text

        Result.success(rewritten)
    }catch (e: Exception){
        Result.failure(e)
    }

private fun vertexModel(): GenerativeModel{

    val config = generationConfig {
        maxOutputTokens =768
        stopSequences = listOf("boob")
        temperature =0.6f
        topK = 16
        topP =0.1f
    }
    return Firebase.ai.generativeModel(
        modelName = "gemini-2.5-flash-lite",
        generationConfig = config
    )
}

//😅for applying coroutines to listenable as job

@OptIn(ExperimentalCoroutinesApi::class)
private suspend fun <V> ListenableFuture<V>.await(): V=
    suspendCancellableCoroutine { cont->
        this.addListener(
            {
                try {
                    cont.resume(this.get())
                } catch (e: Exception) {
                    cont.resumeWithException(e)
                }
            },
            { runnable -> runnable.run() } // run on current thread
        )

        cont.invokeOnCancellation {
            this.cancel(true)
        }
    }






