package com.example.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class AppPreferences(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadSettings(): ApiSettings {
        val providerName = prefs.getString(KEY_PROVIDER, ApiProvider.BUILTIN.name)
        val provider = runCatching { ApiProvider.valueOf(providerName ?: ApiProvider.BUILTIN.name) }
            .getOrDefault(ApiProvider.BUILTIN)
        val cefrName = prefs.getString(KEY_CEFR_LEVEL, CefrLevel.B2.name)
        val cefr = runCatching { CefrLevel.valueOf(cefrName ?: CefrLevel.B2.name) }
            .getOrDefault(CefrLevel.B2)
        return ApiSettings(
            provider = provider,
            geminiBaseUrl = prefs.getString(KEY_GEMINI_BASE_URL, ApiSettings.DEFAULT_GEMINI_BASE_URL)
                ?.takeIf { it.isNotBlank() } ?: ApiSettings.DEFAULT_GEMINI_BASE_URL,
            geminiApiKey = prefs.getString(KEY_GEMINI_API_KEY, "") ?: "",
            geminiModel = prefs.getString(KEY_GEMINI_MODEL, ApiSettings.DEFAULT_GEMINI_MODEL)
                ?.takeIf { it.isNotBlank() } ?: ApiSettings.DEFAULT_GEMINI_MODEL,
            customBaseUrl = prefs.getString(KEY_CUSTOM_BASE_URL, "") ?: "",
            customApiKey = prefs.getString(KEY_CUSTOM_API_KEY, "") ?: "",
            customModel = prefs.getString(KEY_CUSTOM_MODEL, "") ?: "",
            extraHeadersJson = prefs.getString(KEY_EXTRA_HEADERS_JSON, "") ?: "",
            fallbackToBuiltIn = prefs.getBoolean(KEY_FALLBACK_BUILTIN, true),
            cefrLevel = cefr
        )
    }

    fun saveSettings(settings: ApiSettings) {
        prefs.edit()
            .putString(KEY_PROVIDER, settings.provider.name)
            .putString(KEY_GEMINI_BASE_URL, settings.geminiBaseUrl.trim())
            .putString(KEY_GEMINI_API_KEY, settings.geminiApiKey.trim())
            .putString(KEY_GEMINI_MODEL, settings.geminiModel.trim())
            .putString(KEY_CUSTOM_BASE_URL, settings.customBaseUrl.trim())
            .putString(KEY_CUSTOM_API_KEY, settings.customApiKey.trim())
            .putString(KEY_CUSTOM_MODEL, settings.customModel.trim())
            .putString(KEY_EXTRA_HEADERS_JSON, settings.extraHeadersJson.trim())
            .putBoolean(KEY_FALLBACK_BUILTIN, settings.fallbackToBuiltIn)
            .putString(KEY_CEFR_LEVEL, settings.cefrLevel.name)
            .apply()
    }

    fun loadXp(): Int = prefs.getInt(KEY_XP, 150)
    fun saveXp(xp: Int) = prefs.edit().putInt(KEY_XP, xp).apply()

    fun loadTotalCompleted(): Int = prefs.getInt(KEY_TOTAL_COMPLETED, 10)
    fun saveTotalCompleted(count: Int) = prefs.edit().putInt(KEY_TOTAL_COMPLETED, count).apply()

    fun loadSelectedThemeId(): Int = prefs.getInt(KEY_SELECTED_THEME, 1)
    fun saveSelectedThemeId(themeId: Int) = prefs.edit().putInt(KEY_SELECTED_THEME, themeId).apply()

    fun loadRoundNumber(): Int = prefs.getInt(KEY_ROUND_NUMBER, 1)
    fun saveRoundNumber(round: Int) = prefs.edit().putInt(KEY_ROUND_NUMBER, round).apply()

    fun loadSelectedSpeakerId(): String =
        prefs.getString(KEY_SELECTED_SPEAKER, "liam_us") ?: "liam_us"
    fun saveSelectedSpeakerId(id: String) =
        prefs.edit().putString(KEY_SELECTED_SPEAKER, id).apply()

    fun loadAutoRotateSpeaker(): Boolean = prefs.getBoolean(KEY_AUTO_ROTATE_SPEAKER, false)
    fun saveAutoRotateSpeaker(enabled: Boolean) =
        prefs.edit().putBoolean(KEY_AUTO_ROTATE_SPEAKER, enabled).apply()

    fun loadSpeechRate(): Float = prefs.getFloat(KEY_SPEECH_RATE, 1.0f)
    fun saveSpeechRate(rate: Float) = prefs.edit().putFloat(KEY_SPEECH_RATE, rate).apply()

    fun loadPitchOffset(): Float = prefs.getFloat(KEY_PITCH_OFFSET, 0.10f)
    fun savePitchOffset(offset: Float) = prefs.edit().putFloat(KEY_PITCH_OFFSET, offset).apply()

    fun loadShowLinkingMarks(): Boolean = prefs.getBoolean(KEY_SHOW_LINKING_MARKS, true)
    fun saveShowLinkingMarks(enabled: Boolean) =
        prefs.edit().putBoolean(KEY_SHOW_LINKING_MARKS, enabled).apply()

    fun loadSpeakWordOnTap(): Boolean = prefs.getBoolean(KEY_SPEAK_WORD_ON_TAP, true)
    fun saveSpeakWordOnTap(enabled: Boolean) =
        prefs.edit().putBoolean(KEY_SPEAK_WORD_ON_TAP, enabled).apply()

    fun loadCompletedExerciseIds(): Set<String> {
        val raw = prefs.getStringSet(KEY_COMPLETED_IDS, null)
        return raw?.toSet() ?: setOf("t2_e1", "t2_e2", "t2_e3", "t2_e4")
    }

    fun saveCompletedExerciseIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_COMPLETED_IDS, ids).apply()
    }

    fun loadChatMessages(): List<ChatMessage> {
        val raw = prefs.getString(KEY_CHAT_HISTORY, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        ChatMessage(
                            id = obj.optString("id"),
                            isUser = obj.optBoolean("isUser", false),
                            text = obj.optString("text", ""),
                            timestampMillis = obj.optLong("timestamp", System.currentTimeMillis()),
                            isNotice = obj.optBoolean("isNotice", false)
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveChatMessages(messages: List<ChatMessage>) {
        val array = JSONArray()
        messages.forEach { msg ->
            array.put(
                JSONObject()
                    .put("id", msg.id)
                    .put("isUser", msg.isUser)
                    .put("text", msg.text)
                    .put("timestamp", msg.timestampMillis)
                    .put("isNotice", msg.isNotice)
            )
        }
        prefs.edit().putString(KEY_CHAT_HISTORY, array.toString()).apply()
    }

    fun clearChatMessages() {
        prefs.edit().remove(KEY_CHAT_HISTORY).apply()
    }

    companion object {
        private const val PREFS_NAME = "belajar_inggris_prefs"
        private const val KEY_PROVIDER = "api_provider"
        private const val KEY_GEMINI_BASE_URL = "gemini_base_url"
        private const val KEY_GEMINI_API_KEY = "gemini_api_key"
        private const val KEY_GEMINI_MODEL = "gemini_model"
        private const val KEY_CUSTOM_BASE_URL = "custom_base_url"
        private const val KEY_CUSTOM_API_KEY = "custom_api_key"
        private const val KEY_CUSTOM_MODEL = "custom_model"
        private const val KEY_EXTRA_HEADERS_JSON = "extra_headers_json"
        private const val KEY_FALLBACK_BUILTIN = "fallback_to_builtin"
        private const val KEY_CEFR_LEVEL = "cefr_level"
        private const val KEY_XP = "user_xp"
        private const val KEY_TOTAL_COMPLETED = "total_completed"
        private const val KEY_SELECTED_THEME = "selected_theme_id"
        private const val KEY_ROUND_NUMBER = "endless_round_number"
        private const val KEY_SELECTED_SPEAKER = "selected_speaker_id"
        private const val KEY_AUTO_ROTATE_SPEAKER = "auto_rotate_speaker"
        private const val KEY_SPEECH_RATE = "speech_rate"
        private const val KEY_PITCH_OFFSET = "pitch_offset"
        private const val KEY_SHOW_LINKING_MARKS = "show_linking_marks"
        private const val KEY_SPEAK_WORD_ON_TAP = "speak_word_on_tap"
        private const val KEY_COMPLETED_IDS = "completed_exercise_ids"
        private const val KEY_CHAT_HISTORY = "tutor_chat_history"
    }
}
