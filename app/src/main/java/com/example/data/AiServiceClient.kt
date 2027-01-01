package com.example.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.util.UUID
import java.util.concurrent.TimeUnit

class AiServiceClient {

    private val jsonMediaType = "application/json; charset=utf-8".toMediaType()

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(35, TimeUnit.SECONDS)
        .writeTimeout(15, TimeUnit.SECONDS)
        .build()

    suspend fun fetchOnlineModels(settings: ApiSettings): Result<List<String>> =
        withContext(Dispatchers.IO) {
            runCatching {
                if (settings.provider == ApiProvider.BUILTIN) {
                    throw IllegalStateException("Pilih provider Gemini atau Custom untuk memuat model online.")
                }
                if (settings.activeApiKey.isBlank() && !settings.isLocalCustomEndpoint) {
                    throw IllegalStateException("Masukkan API key terlebih dahulu untuk memuat daftar model online.")
                }

                val extraHeaders = parseExtraHeaders(settings.extraHeadersJson)

                if (settings.provider == ApiProvider.GEMINI) {
                    val base = normalizeGeminiBaseUrl(settings.geminiBaseUrl)
                    val builder = Request.Builder()
                        .url("${base}models?pageSize=200")
                        .addHeader("x-goog-api-key", settings.geminiApiKey.trim())
                        .get()
                    extraHeaders.forEach { (k, v) -> builder.addHeader(k, v) }

                    client.newCall(builder.build()).execute().use { response ->
                        val bodyStr = response.body?.string().orEmpty()
                        if (!response.isSuccessful) {
                            throw IOException(extractApiError(response.code, bodyStr))
                        }
                        parseGeminiModels(bodyStr)
                    }
                } else {
                    val base = normalizeCustomBaseUrl(settings.customBaseUrl)
                    val builder = Request.Builder()
                    if (isGeminiEndpoint(base)) {
                        val geminiBase = normalizeGeminiBaseUrl(base)
                        builder.url("${geminiBase}models?pageSize=200")
                        if (settings.customApiKey.isNotBlank()) {
                            builder.addHeader("x-goog-api-key", settings.customApiKey.trim())
                        }
                        extraHeaders.forEach { (k, v) -> builder.addHeader(k, v) }
                        client.newCall(builder.get().build()).execute().use { response ->
                            val bodyStr = response.body?.string().orEmpty()
                            if (!response.isSuccessful) {
                                throw IOException(extractApiError(response.code, bodyStr))
                            }
                            parseGeminiModels(bodyStr)
                        }
                    } else {
                        builder.url("$base/models")
                        if (settings.customApiKey.isNotBlank()) {
                            builder.addHeader("Authorization", "Bearer ${settings.customApiKey.trim()}")
                        }
                        extraHeaders.forEach { (k, v) -> builder.addHeader(k, v) }
                        client.newCall(builder.get().build()).execute().use { response ->
                            val bodyStr = response.body?.string().orEmpty()
                            if (!response.isSuccessful) {
                                throw IOException(extractApiError(response.code, bodyStr))
                            }
                            parseOpenAiModels(bodyStr)
                        }
                    }
                }
            }
        }

    suspend fun testConnection(settings: ApiSettings): Result<String> =
        withContext(Dispatchers.IO) {
            runCatching {
                if (settings.provider == ApiProvider.BUILTIN) {
                    return@runCatching "Mode Bawaan (Offline / Gratis) siap digunakan."
                }
                val startMs = System.currentTimeMillis()
                val reply = sendPromptInternal(
                    settings = settings,
                    systemInstruction = "Reply strictly with OK.",
                    history = emptyList(),
                    userMessage = "Reply OK"
                )
                val latency = System.currentTimeMillis() - startMs
                if (reply.isBlank()) {
                    throw IOException("Respons kosong dari server.")
                }
                "Terhubung (${latency} ms) • Model: ${settings.activeModel}"
            }
        }

    suspend fun sendTutorMessage(
        settings: ApiSettings,
        exercise: ExerciseItem?,
        theme: LessonTheme?,
        history: List<ChatMessage>,
        userMessage: String
    ): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val contextBlock = buildString {
                append("Kamu adalah Tutor Bahasa Inggris profesional yang sabar, jelas, dan ramah. ")
                append("Jawab dalam Bahasa Indonesia yang rapi dan mudah dipahami, disertai contoh kalimat bahasa Inggris bila relevan. ")
                append("Level pembelajar: ${settings.cefrLevel.fullLabel}. ")
                if (theme != null) {
                    append("Tema aktif: ${theme.title} (Tata bahasa: ${theme.grammarFocus}). ")
                }
                if (exercise != null) {
                    append("Soal aktif: \"${exercise.indonesianPrompt}\" ")
                    append("Ungkapan utama: \"${exercise.keyPhrase}\" (arti: ${exercise.keyPhraseMeaning}). ")
                    append("Jawaban rujukan: \"${exercise.englishAnswer}\". ")
                }
            }
            sendPromptInternal(
                settings = settings,
                systemInstruction = contextBlock,
                history = history.filterNot { it.isNotice }.takeLast(12),
                userMessage = userMessage
            )
        }
    }

    suspend fun generateExercise(
        settings: ApiSettings,
        theme: LessonTheme
    ): Result<ExerciseItem> = withContext(Dispatchers.IO) {
        runCatching {
            val chosenTense = ExerciseItem.FIVE_ENGLISH_TENSES.random()
            val prompt = """
                Buatkan 1 soal latihan percakapan bahasa Inggris baru untuk pembelajar Indonesia.
                Tema: ${theme.title}
                WAJIB gunakan SATU tense ini saja: $chosenTense
                (Aplikasi hanya mengizinkan 5 tense: Simple Present, Present Continuous, Simple Past, Present Perfect, Simple Future).
                Tingkat Kesulitan: ${settings.cefrLevel.fullLabel}
                Kembalikan HANYA JSON valid tanpa markdown dengan struktur persis:
                {
                  "roleName": "Nama peran singkat, mis. Barista",
                  "keyPhrase": "ungkapan inti 2-4 kata bahasa Inggris",
                  "keyPhraseMeaning": "arti bahasa Indonesia singkat",
                  "indonesianPrompt": "1 kalimat bahasa Indonesia natural",
                  "englishAnswer": "terjemahan bahasa Inggris natural tanpa tanda titik akhir",
                  "distractors": ["kata1", "kata2", "kata3"],
                  "tenseLabel": "$chosenTense",
                  "isPassive": false,
                  "isIdiom": false,
                  "idiomExplanation": "jika isIdiom true, jelaskan arti harfiah vs makna idiom + contoh kalimat; jika false isi string kosong",
                  "grammarNote": "penjelasan singkat dalam Bahasa Indonesia",
                  "formula": "Rumus pola kalimat singkat",
                  "mappings": [
                    {"english": "frasa 1", "indonesian": "arti 1"},
                    {"english": "frasa 2", "indonesian": "arti 2"}
                  ],
                  "reasons": ["alasan grammar 1", "alasan grammar 2"],
                  "quickTip": "tips hafalan cepat"
                }
            """.trimIndent()

            val rawText = sendPromptInternal(
                settings = settings,
                systemInstruction = "Output strictly valid JSON object only. No code fences or commentary.",
                history = emptyList(),
                userMessage = prompt
            )

            val obj = JSONObject(extractJsonObject(rawText))
            val distractorsArray = obj.optJSONArray("distractors") ?: JSONArray()
            val distractors = buildList {
                for (i in 0 until distractorsArray.length()) {
                    val value = distractorsArray.optString(i).trim()
                    if (value.isNotBlank()) add(value)
                }
            }
            val mappingsArray = obj.optJSONArray("mappings") ?: JSONArray()
            val mappings = buildList {
                for (i in 0 until mappingsArray.length()) {
                    val m = mappingsArray.optJSONObject(i) ?: continue
                    val en = m.optString("english").trim()
                    val id = m.optString("indonesian").trim()
                    if (en.isNotBlank() && id.isNotBlank()) add(WordMapping(en, id))
                }
            }
            val reasonsArray = obj.optJSONArray("reasons") ?: JSONArray()
            val reasons = buildList {
                for (i in 0 until reasonsArray.length()) {
                    val r = reasonsArray.optString(i).trim()
                    if (r.isNotBlank()) add(r)
                }
            }
            val answer = obj.getString("englishAnswer").trim().removeSuffix(".")
            val rawTense = obj.optString("tenseLabel", chosenTense).trim()
            val validatedTense = ExerciseItem.FIVE_ENGLISH_TENSES
                .firstOrNull { it.equals(rawTense, ignoreCase = true) } ?: chosenTense
            val isIdiom = obj.optBoolean("isIdiom", false)
            val idiomExplanation = obj.optString("idiomExplanation", "").trim().takeIf { it.isNotBlank() }
            val formula = obj.optString("formula").trim()
                .ifBlank { "Pola $validatedTense" }
            val breakdown = if (mappings.isNotEmpty() || reasons.isNotEmpty()) {
                GrammarBreakdown(
                    formula = formula,
                    mappings = mappings,
                    reasons = reasons.ifEmpty { listOf(obj.optString("grammarNote")) },
                    quickTip = obj.optString("quickTip", "Latih pengucapan kalimat ini bersama penutur asli.")
                )
            } else {
                null
            }

            ExerciseItem(
                id = "custom_${UUID.randomUUID()}",
                themeId = theme.id,
                roleName = obj.optString("roleName", "Rekan Bicara").ifBlank { "Rekan Bicara" },
                keyPhrase = obj.getString("keyPhrase").trim(),
                keyPhraseMeaning = obj.getString("keyPhraseMeaning").trim(),
                indonesianPrompt = obj.getString("indonesianPrompt").trim(),
                englishAnswer = answer,
                distractors = distractors.ifEmpty { listOf("was", "in", "very") },
                grammarNote = obj.optString("grammarNote", "Susun kata sesuai pola $validatedTense."),
                breakdown = breakdown,
                tenseLabel = validatedTense,
                isPassive = obj.optBoolean("isPassive", false),
                isIdiom = isIdiom,
                idiomExplanation = idiomExplanation,
                isCustomGenerated = true
            )
        }
    }

    private fun sendPromptInternal(
        settings: ApiSettings,
        systemInstruction: String,
        history: List<ChatMessage>,
        userMessage: String
    ): String {
        val apiKey = settings.activeApiKey.trim()
        val model = normalizeModelName(settings.activeModel)
        if (apiKey.isBlank() && !(settings.provider == ApiProvider.CUSTOM && settings.isLocalCustomEndpoint)) {
            throw IllegalStateException("API key belum diisi. Buka menu Pengaturan untuk mengaturnya.")
        }
        if (model.isBlank()) {
            throw IllegalStateException("Nama model belum diisi di Pengaturan.")
        }

        val extraHeaders = parseExtraHeaders(settings.extraHeadersJson)
        val useGeminiProtocol = settings.provider == ApiProvider.GEMINI ||
            isGeminiEndpoint(settings.customBaseUrl)

        return if (useGeminiProtocol) {
            val base = normalizeGeminiBaseUrl(
                if (settings.provider == ApiProvider.GEMINI) settings.geminiBaseUrl else settings.customBaseUrl
            )
            callGeminiGenerateContent(base, apiKey, model, systemInstruction, history, userMessage, extraHeaders)
        } else {
            val base = normalizeCustomBaseUrl(settings.customBaseUrl)
            callOpenAiChatCompletions(base, apiKey, model, systemInstruction, history, userMessage, extraHeaders)
        }
    }

    private fun callGeminiGenerateContent(
        baseUrl: String,
        apiKey: String,
        model: String,
        systemInstruction: String,
        history: List<ChatMessage>,
        userMessage: String,
        extraHeaders: Map<String, String>
    ): String {
        val url = "${baseUrl}models/${model}:generateContent"
        val contents = JSONArray()
        history.forEach { msg ->
            contents.put(
                JSONObject()
                    .put("role", if (msg.isUser) "user" else "model")
                    .put("parts", JSONArray().put(JSONObject().put("text", msg.text)))
            )
        }
        contents.put(
            JSONObject()
                .put("role", "user")
                .put("parts", JSONArray().put(JSONObject().put("text", userMessage)))
        )

        val payload = JSONObject()
            .put(
                "systemInstruction",
                JSONObject().put("parts", JSONArray().put(JSONObject().put("text", systemInstruction)))
            )
            .put("contents", contents)
            .put(
                "generationConfig",
                JSONObject()
                    .put("temperature", 0.6)
                    .put("maxOutputTokens", 1400)
            )

        val builder = Request.Builder()
            .url(url)
            .addHeader("Content-Type", "application/json")
            .post(payload.toString().toRequestBody(jsonMediaType))
        if (apiKey.isNotBlank()) {
            builder.addHeader("x-goog-api-key", apiKey)
        }
        extraHeaders.forEach { (k, v) -> builder.addHeader(k, v) }

        client.newCall(builder.build()).execute().use { response ->
            val bodyStr = response.body?.string().orEmpty()
            if (!response.isSuccessful) {
                throw IOException(extractApiError(response.code, bodyStr))
            }
            val json = JSONObject(bodyStr)
            val candidates = json.optJSONArray("candidates")
                ?: throw IOException("Server tidak mengembalikan kandidat jawaban.")
            val first = candidates.optJSONObject(0)
                ?: throw IOException("Jawaban dari model kosong.")
            val parts = first.optJSONObject("content")?.optJSONArray("parts")
                ?: throw IOException("Isi jawaban model tidak tersedia.")
            val text = buildString {
                for (i in 0 until parts.length()) {
                    val part = parts.optJSONObject(i)
                    if (part != null && !part.optBoolean("thought", false)) {
                        append(part.optString("text", ""))
                    }
                }
            }.trim()
            if (text.isBlank()) {
                throw IOException("Model mengembalikan teks kosong.")
            }
            return text
        }
    }

    private fun callOpenAiChatCompletions(
        baseUrl: String,
        apiKey: String,
        model: String,
        systemInstruction: String,
        history: List<ChatMessage>,
        userMessage: String,
        extraHeaders: Map<String, String>
    ): String {
        val url = if (baseUrl.endsWith("/chat/completions")) baseUrl else "$baseUrl/chat/completions"
        val messages = JSONArray()
            .put(JSONObject().put("role", "system").put("content", systemInstruction))
        history.forEach { msg ->
            messages.put(
                JSONObject()
                    .put("role", if (msg.isUser) "user" else "assistant")
                    .put("content", msg.text)
            )
        }
        messages.put(JSONObject().put("role", "user").put("content", userMessage))

        val payload = JSONObject()
            .put("model", model)
            .put("messages", messages)
            .put("temperature", 0.6)

        val builder = Request.Builder()
            .url(url)
            .addHeader("Content-Type", "application/json")
            .post(payload.toString().toRequestBody(jsonMediaType))
        if (apiKey.isNotBlank()) {
            builder.addHeader("Authorization", "Bearer $apiKey")
        }
        extraHeaders.forEach { (k, v) -> builder.addHeader(k, v) }

        client.newCall(builder.build()).execute().use { response ->
            val bodyStr = response.body?.string().orEmpty()
            if (!response.isSuccessful) {
                throw IOException(extractApiError(response.code, bodyStr))
            }
            val json = JSONObject(bodyStr)
            val choices = json.optJSONArray("choices")
                ?: throw IOException("Server tidak mengembalikan pilihan jawaban.")
            val first = choices.optJSONObject(0)
                ?: throw IOException("Respons choices kosong.")
            val content = first.optJSONObject("message")?.optString("content", "").orEmpty().trim()
            if (content.isBlank()) {
                throw IOException("Model mengembalikan teks kosong.")
            }
            return content
        }
    }

    companion object {
        fun parseExtraHeaders(raw: String): Map<String, String> {
            val trimmed = raw.trim()
            if (trimmed.isBlank()) return emptyMap()
            return runCatching {
                val obj = JSONObject(trimmed)
                val map = linkedMapOf<String, String>()
                val keys = obj.keys()
                while (keys.hasNext()) {
                    val key = keys.next().trim()
                    val value = obj.optString(key, "").trim()
                    if (key.isNotBlank() && value.isNotBlank()) {
                        map[key] = value
                    }
                }
                map
            }.getOrDefault(emptyMap())
        }

        fun normalizeGeminiBaseUrl(raw: String): String {
            var cleaned = raw.trim()
            if (cleaned.isBlank()) {
                return ApiSettings.DEFAULT_GEMINI_BASE_URL
            }
            if (!cleaned.startsWith("http://") && !cleaned.startsWith("https://")) {
                cleaned = "https://$cleaned"
            }
            if (cleaned.startsWith("http://generativelanguage.googleapis.com")) {
                cleaned = cleaned.replaceFirst("http://", "https://")
            }
            cleaned = cleaned.substringBefore("?").trimEnd('/')
            val modelsIndex = cleaned.indexOf("/models")
            if (modelsIndex > 0) {
                cleaned = cleaned.substring(0, modelsIndex).trimEnd('/')
            }
            if (cleaned.contains("generativelanguage.googleapis.com") && cleaned.endsWith("/openai")) {
                cleaned = cleaned.removeSuffix("/openai").trimEnd('/')
            }
            if (cleaned.equals("https://generativelanguage.googleapis.com", ignoreCase = true)) {
                cleaned = "https://generativelanguage.googleapis.com/v1beta"
            } else if (cleaned.contains("generativelanguage.googleapis.com") &&
                !cleaned.endsWith("/v1beta") && !cleaned.endsWith("/v1")
            ) {
                cleaned = "$cleaned/v1beta"
            }
            return "$cleaned/"
        }

        fun normalizeCustomBaseUrl(raw: String): String {
            var cleaned = raw.trim()
            if (cleaned.isBlank()) {
                throw IllegalArgumentException("Base URL Custom belum diisi.")
            }
            if (!cleaned.startsWith("http://") && !cleaned.startsWith("https://")) {
                cleaned = "https://$cleaned"
            }
            cleaned = cleaned.substringBefore("?").trimEnd('/')
            if (cleaned.endsWith("/chat/completions")) {
                cleaned = cleaned.removeSuffix("/chat/completions").trimEnd('/')
            }
            return cleaned
        }

        fun normalizeModelName(raw: String): String {
            return raw.trim().removePrefix("models/")
        }

        fun isGeminiEndpoint(rawUrl: String): Boolean {
            return rawUrl.contains("generativelanguage.googleapis.com", ignoreCase = true)
        }

        fun parseGeminiModels(body: String): List<String> {
            val json = JSONObject(body)
            val models = json.optJSONArray("models") ?: return emptyList()
            val excludedFragments = listOf("embedding", "aqa", "imagen", "veo", "tts", "audio", "robotics", "computer-use")
            val result = mutableListOf<String>()
            for (i in 0 until models.length()) {
                val item = models.optJSONObject(i) ?: continue
                val name = item.optString("name", "").removePrefix("models/").trim()
                if (!name.startsWith("gemini-")) continue
                if (excludedFragments.any { it in name.lowercase() }) continue
                val methods = item.optJSONArray("supportedGenerationMethods")
                val supportsGenerate = if (methods == null) {
                    true
                } else {
                    (0 until methods.length()).any { methods.optString(it) == "generateContent" }
                }
                if (supportsGenerate) {
                    result.add(name)
                }
            }
            return result.distinct().sortedWith(
                compareByDescending<String> { modelPriorityScore(it) }
                    .thenBy { it }
            )
        }

        private fun modelPriorityScore(name: String): Int {
            val lower = name.lowercase()
            return when {
                "gemini-4" in lower -> 100
                "gemini-3.8" in lower -> 95
                "gemini-3.6" in lower -> 90
                "gemini-3.5-flash-lite" in lower -> 88
                "gemini-3.5" in lower -> 85
                "gemini-3.1-pro" in lower -> 82
                "gemini-3" in lower -> 80
                "gemini-2.5" in lower -> 60
                "gemini-2.0" in lower -> 40
                else -> 10
            } + if ("preview" !in lower && "exp" !in lower) 2 else 0
        }

        fun parseOpenAiModels(body: String): List<String> {
            val json = JSONObject(body)
            val data = json.optJSONArray("data") ?: return emptyList()
            return buildList {
                for (i in 0 until data.length()) {
                    val id = data.optJSONObject(i)?.optString("id", "").orEmpty().trim()
                    if (id.isNotBlank()) add(id)
                }
            }.distinct().sorted()
        }

        fun extractJsonObject(raw: String): String {
            val start = raw.indexOf('{')
            val end = raw.lastIndexOf('}')
            if (start == -1 || end == -1 || end <= start) {
                throw IOException("Format data dari model tidak berupa JSON yang valid.")
            }
            return raw.substring(start, end + 1)
        }

        private fun extractApiError(code: Int, body: String): String {
            val parsed = runCatching {
                val obj = JSONObject(body)
                obj.optJSONObject("error")?.optString("message")
                    ?.takeIf { it.isNotBlank() }
                    ?: obj.optString("message").takeIf { it.isNotBlank() }
            }.getOrNull()
            return when {
                parsed != null -> "HTTP $code: $parsed"
                body.isNotBlank() -> "HTTP $code: ${body.take(180)}"
                else -> "Koneksi gagal (HTTP $code)."
            }
        }
    }
}
