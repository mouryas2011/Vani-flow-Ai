package com.example.service

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object AIService {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    fun isGeminiConfigured(): Boolean {
        val key = BuildConfig.GEMINI_API_KEY
        return key.isNotBlank() && key != "MY_GEMINI_API_KEY"
    }

    suspend fun generateAgentResponse(
        systemInstructions: String,
        userMessage: String,
        language: String = "Hinglish",
        history: List<Pair<String, String>> = emptyList() // Pair("user"/"agent", text)
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY

        if (!isGeminiConfigured()) {
            return@withContext getMockResponse(userMessage, language)
        }

        try {
            val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key=$apiKey"

            val contentsArray = JSONArray()

            // System prompt + history
            val systemPart = JSONObject().put("text", "You are VaaniFlow AI voice assistant. Speak naturally in $language. System prompt: $systemInstructions")
            contentsArray.put(JSONObject().put("role", "user").put("parts", JSONArray().put(systemPart)))
            contentsArray.put(JSONObject().put("role", "model").put("parts", JSONArray().put(JSONObject().put("text", "Understood. Main $language mein saaf aur madadgar baatein karunga."))))

            for ((sender, text) in history) {
                val role = if (sender == "user") "user" else "model"
                contentsArray.put(JSONObject().put("role", role).put("parts", JSONArray().put(JSONObject().put("text", text))))
            }

            contentsArray.put(JSONObject().put("role", "user").put("parts", JSONArray().put(JSONObject().put("text", userMessage))))

            val payload = JSONObject().put("contents", contentsArray)

            val mediaType = "application/json; charset=utf-8".toMediaType()
            val requestBody = payload.toString().toRequestBody(mediaType)

            val request = Request.Builder()
                .url(url)
                .post(requestBody)
                .build()

            client.newCall(request).execute().use { response ->
                if (response.isSuccessful) {
                    val responseStr = response.body?.string() ?: ""
                    val json = JSONObject(responseStr)
                    val candidates = json.optJSONArray("candidates")
                    if (candidates != null && candidates.length() > 0) {
                        val content = candidates.getJSONObject(0).optJSONObject("content")
                        val parts = content?.optJSONArray("parts")
                        if (parts != null && parts.length() > 0) {
                            return@withContext parts.getJSONObject(0).optString("text", getMockResponse(userMessage, language))
                        }
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        return@withContext getMockResponse(userMessage, language)
    }

    private fun getMockResponse(input: String, language: String): String {
        val lower = input.lowercase()
        return when {
            lower.contains("namaste") || lower.contains("hello") || lower.contains("hi") ->
                "Namaste! VaaniFlow AI mein aapka swagat hai. Main aapki kya sahayata kar sakta hoon?"

            lower.contains("appointment") || lower.contains("book") || lower.contains("slot") ->
                "Aapke appointment ke liye kaunsa din aur samay sabse behter rahega? Main aapka slot confirm kar deta hoon."

            lower.contains("price") || lower.contains("cost") || lower.contains("rate") || lower.contains("budget") ->
                "Hamare plans Free (₹0) se shuru hote hain aur Starter plan ₹999/month ka hai. Kya aapko custom quote chahiye?"

            lower.contains("address") || lower.contains("location") || lower.contains("kahan") ->
                "Hamara office Sector 44 Gurgaon mein hai. Main aapko Google Maps link WhatsApp par bhej raha hoon."

            lower.contains("real estate") || lower.contains("flat") || lower.contains("plot") ->
                "Hamare paas Golf Course Road aur Sohna Road par premium 2BHK aur 3BHK flats available hain. Aapka target budget kitna hai?"

            else ->
                "Aapka request samajh aa gaya hai. VaaniFlow AI voice agent isse automatically process kar raha hai. Kya aapko aur koi jankari chahiye?"
        }
    }
}
