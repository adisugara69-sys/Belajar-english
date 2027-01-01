package com.example.data

import java.util.UUID

enum class ApiProvider(val label: String, val subtitle: String) {
    BUILTIN("Bawaan", "Offline / Gratis"),
    GEMINI("Gemini", "Google Studio"),
    CUSTOM("Custom", "OpenAI-Compatible")
}

enum class CefrLevel(val code: String, val title: String, val description: String) {
    A1("A1", "A1 Pemula", "Kalimat pendek & mudah"),
    A2("A2", "A2 Dasar", "Percakapan harian"),
    B1("B1", "B1 Menengah", "Lebih natural & kaya kosakata"),
    B2("B2", "B2 Mahir", "Ekspresi luwes seperti native");

    val fullLabel: String get() = "$title ($description)"
}

data class ProviderPreset(
    val id: String,
    val label: String,
    val baseUrl: String,
    val defaultModel: String
)

data class SpeakerVoice(
    val id: String,
    val name: String,
    val regionCode: String,
    val styleLabel: String,
    val description: String,
    val languageTag: String,
    val basePitch: Float = 1.0f,
    val isMale: Boolean = true
) {
    val shortChipLabel: String get() = "$name · $regionCode"
    val fullLabel: String get() = "$name ($regionCode ${styleLabel.substringAfter("$regionCode ")})"
    val genderBadge: String get() = "${if (isMale) "♂" else "♀"} $regionCode"
}

data class WordToken(
    val id: String = UUID.randomUUID().toString(),
    val text: String
)

data class BankSlot(
    val slotId: String = UUID.randomUUID().toString(),
    val token: WordToken,
    val isUsed: Boolean = false
)

data class LinkingPair(
    val afterWordIndex: Int,
    val firstWord: String,
    val secondWord: String,
    val displayLabel: String
)

data class WordMapping(
    val english: String,
    val indonesian: String
)

data class GrammarBreakdown(
    val formula: String,
    val mappings: List<WordMapping>,
    val reasons: List<String>,
    val quickTip: String
)

data class ExerciseItem(
    val id: String,
    val themeId: Int,
    val roleName: String,
    val keyPhrase: String,
    val keyPhraseMeaning: String,
    val keyPhraseLinkFirst: String? = null,
    val keyPhraseLinkSecond: String? = null,
    val indonesianPrompt: String,
    val englishAnswer: String,
    val acceptedAlternatives: List<String> = emptyList(),
    val distractors: List<String> = emptyList(),
    val grammarNote: String,
    val breakdown: GrammarBreakdown? = null,
    val tenseLabel: String = "Simple Present",
    val isPassive: Boolean = false,
    val isIdiom: Boolean = false,
    val idiomExplanation: String? = null,
    val isCustomGenerated: Boolean = false
) {
    val answerWords: List<String>
        get() = tokenizeSentence(englishAnswer)

    val formattedKeyPhraseWithLink: String
        get() {
            val first = keyPhraseLinkFirst
            val second = keyPhraseLinkSecond
            if (first.isNullOrBlank() || second.isNullOrBlank()) return keyPhrase
            return keyPhrase.replace("$first $second", "$first ‿ $second", ignoreCase = true)
        }

    companion object {
        val FIVE_ENGLISH_TENSES: List<String> = listOf(
            "Simple Present",
            "Present Continuous",
            "Simple Past",
            "Present Perfect",
            "Simple Future"
        )

        fun tokenizeSentence(sentence: String): List<String> {
            return sentence
                .trim()
                .replace(Regex("[.?!,;:]+$"), "")
                .split(Regex("\\s+"))
                .filter { it.isNotBlank() }
        }

        fun normalizeForCompare(sentence: String): String {
            return sentence
                .lowercase()
                .replace(Regex("[^a-z0-9'\\s]"), " ")
                .replace(Regex("\\s+"), " ")
                .trim()
        }

        /**
         * Detects natural English connected speech linking pairs between adjacent words:
         * consonant->vowel linking (e.g., "imported_coffee", "cup_of") and
         * geminate/stop linking (e.g., "tasted_that", "that_imported", "hit_the").
         */
        fun detectLinkingPairs(words: List<String>): List<LinkingPair> {
            val result = mutableListOf<LinkingPair>()
            val vowels = setOf('a', 'e', 'i', 'o', 'u')
            for (i in 0 until words.size - 1) {
                val w1 = words[i].lowercase().replace(Regex("[^a-z]"), "")
                val w2 = words[i + 1].lowercase().replace(Regex("[^a-z]"), "")
                if (w1.length < 2 || w2.isEmpty()) continue
                val last = w1.last()
                val first = w2.first()

                val isConsonantToVowel = last !in vowels && first in vowels
                val isStopToDental = (last == 'd' || last == 't') && (first == 't' || first == 'i')
                val isSameConsonant = last !in vowels && last == first

                if (isStopToDental || isConsonantToVowel || isSameConsonant) {
                    val label = when {
                        last == 't' && first == 'i' && w1.length >= 3 ->
                            "${w1.dropLast(1)}-${last}${w2}"
                        last == first ->
                            "${w1.dropLast(1)}-$w2"
                        else ->
                            "$w1-$w2"
                    }
                    result.add(
                        LinkingPair(
                            afterWordIndex = i,
                            firstWord = words[i],
                            secondWord = words[i + 1],
                            displayLabel = label
                        )
                    )
                }
            }
            return result
        }
    }
}

data class LessonTheme(
    val id: Int,
    val title: String,
    val grammarFocus: String,
    val subtitle: String,
    val exercises: List<ExerciseItem>
)

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val isUser: Boolean,
    val text: String,
    val timestampMillis: Long = System.currentTimeMillis(),
    val isNotice: Boolean = false
)

data class ApiSettings(
    val provider: ApiProvider = ApiProvider.BUILTIN,
    val geminiBaseUrl: String = DEFAULT_GEMINI_BASE_URL,
    val geminiApiKey: String = "",
    val geminiModel: String = DEFAULT_GEMINI_MODEL,
    val customBaseUrl: String = "",
    val customApiKey: String = "",
    val customModel: String = "",
    val extraHeadersJson: String = "",
    val fallbackToBuiltIn: Boolean = true,
    val cefrLevel: CefrLevel = CefrLevel.B2
) {
    val activeBaseUrl: String
        get() = when (provider) {
            ApiProvider.BUILTIN -> ""
            ApiProvider.GEMINI -> geminiBaseUrl
            ApiProvider.CUSTOM -> customBaseUrl
        }

    val activeApiKey: String
        get() = when (provider) {
            ApiProvider.BUILTIN -> ""
            ApiProvider.GEMINI -> geminiApiKey
            ApiProvider.CUSTOM -> customApiKey
        }

    val activeModel: String
        get() = when (provider) {
            ApiProvider.BUILTIN -> "Lokal"
            ApiProvider.GEMINI -> geminiModel
            ApiProvider.CUSTOM -> customModel
        }

    val isLocalCustomEndpoint: Boolean
        get() = customBaseUrl.contains("localhost", ignoreCase = true) ||
            customBaseUrl.contains("127.0.0.1") ||
            customBaseUrl.contains("10.0.2.2") ||
            customBaseUrl.contains("192.168.")

    val isConfigured: Boolean
        get() = when (provider) {
            ApiProvider.BUILTIN -> false
            ApiProvider.GEMINI -> geminiApiKey.isNotBlank() &&
                geminiBaseUrl.isNotBlank() &&
                geminiModel.isNotBlank()
            ApiProvider.CUSTOM -> customBaseUrl.isNotBlank() &&
                customModel.isNotBlank() &&
                (customApiKey.isNotBlank() || isLocalCustomEndpoint)
        }

    companion object {
        const val DEFAULT_GEMINI_BASE_URL = "https://generativelanguage.googleapis.com/v1beta/"
        const val DEFAULT_GEMINI_MODEL = "gemini-3.5-flash-lite"

        val RECOMMENDED_GEMINI_MODELS = listOf(
            "gemini-3.5-flash-lite",
            "gemini-3.8-flash",
            "gemini-4-hydrogen",
            "gemini-3.1-pro-preview"
        )

        val CUSTOM_PROVIDER_PRESETS = listOf(
            ProviderPreset("openrouter", "OpenRouter", "https://openrouter.ai/api/v1", "google/gemini-2.5-flash"),
            ProviderPreset("groq", "Groq", "https://api.groq.com/openai/v1", "llama-3.3-70b-versatile"),
            ProviderPreset("deepseek", "DeepSeek", "https://api.deepseek.com/v1", "deepseek-chat"),
            ProviderPreset("openai", "OpenAI", "https://api.openai.com/v1", "gpt-4o-mini"),
            ProviderPreset("ollama", "Ollama Lokal", "http://10.0.2.2:11434/v1", "llama3.2"),
            ProviderPreset("lmstudio", "LM Studio", "http://10.0.2.2:1234/v1", "local-model")
        )
    }
}

enum class AnswerFeedbackType {
    NONE,
    CORRECT,
    INCORRECT
}

data class AnswerFeedback(
    val type: AnswerFeedbackType = AnswerFeedbackType.NONE,
    val message: String = "",
    val earnedXp: Int = 0
)

data class MainUiState(
    val themes: List<LessonTheme> = emptyList(),
    val selectedThemeId: Int = 2,
    val roundNumber: Int = 1,
    val activeRoundExercises: List<ExerciseItem> = emptyList(),
    val completedRoundIds: Set<String> = emptySet(),
    val currentExerciseIndex: Int = 0,
    val customExercise: ExerciseItem? = null,
    val speakers: List<SpeakerVoice> = emptyList(),
    val selectedSpeakerId: String = "liam_us",
    val speakerAccentFilter: String = "Semua Aksen",
    val autoRotateSpeaker: Boolean = false,
    val speechRate: Float = 1.0f,
    val pitchOffset: Float = 0.10f,
    val isSlowSpeech: Boolean = false,
    val showLinkingMarks: Boolean = true,
    val speakWordOnTap: Boolean = true,
    val xp: Int = 150,
    val totalCompleted: Int = 10,
    val completedThemeExerciseIds: Set<String> = emptySet(),
    val selectedWords: List<WordToken> = emptyList(),
    val bankSlots: List<BankSlot> = emptyList(),
    val hintLevel: Int = 0,
    val feedback: AnswerFeedback = AnswerFeedback(),
    val isGeneratingExercise: Boolean = false,
    val exerciseNotice: String? = null,
    val settings: ApiSettings = ApiSettings(),
    val chatMessages: List<ChatMessage> = emptyList(),
    val isTutorSending: Boolean = false,
    val tutorError: String? = null,
    val onlineModels: List<String> = emptyList(),
    val isFetchingModels: Boolean = false,
    val fetchModelsStatus: String? = null,
    val fetchModelsIsError: Boolean = false,
    val isTestingConnection: Boolean = false,
    val connectionTestStatus: String? = null,
    val connectionTestIsError: Boolean = false,
    val showTutorSheet: Boolean = false,
    val showSettingsSheet: Boolean = false,
    val showThemeDialog: Boolean = false,
    val showSpeakerSheet: Boolean = false,
    val showDeleteChatDialog: Boolean = false,
    val showResetSessionDialog: Boolean = false,
    val showCefrDialog: Boolean = false
) {
    val currentTheme: LessonTheme?
        get() = themes.firstOrNull { it.id == selectedThemeId } ?: themes.firstOrNull()

    val currentExercise: ExerciseItem?
        get() = customExercise
            ?: activeRoundExercises.getOrNull(currentExerciseIndex)
            ?: currentTheme?.exercises?.getOrNull(currentExerciseIndex)

    val selectedSpeaker: SpeakerVoice?
        get() = speakers.firstOrNull { it.id == selectedSpeakerId } ?: speakers.firstOrNull()

    val themeProgressCount: Int
        get() = if (activeRoundExercises.isNotEmpty()) {
            activeRoundExercises.count { it.id in completedRoundIds }
        } else {
            val theme = currentTheme ?: return 0
            theme.exercises.count { it.id in completedThemeExerciseIds }
        }

    val themeTotalCount: Int
        get() = activeRoundExercises.size.takeIf { it > 0 } ?: (currentTheme?.exercises?.size ?: 6)

    val activeLinkingPairs: List<LinkingPair>
        get() = if (showLinkingMarks) {
            ExerciseItem.detectLinkingPairs(selectedWords.map { it.text })
        } else {
            emptyList()
        }
}
