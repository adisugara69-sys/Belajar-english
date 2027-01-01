package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiServiceClient
import com.example.data.AnswerFeedback
import com.example.data.AnswerFeedbackType
import com.example.data.ApiProvider
import com.example.data.ApiSettings
import com.example.data.AppPreferences
import com.example.data.BankSlot
import com.example.data.CefrLevel
import com.example.data.ChatMessage
import com.example.data.EndlessRoundEngine
import com.example.data.ExerciseItem
import com.example.data.LessonRepository
import com.example.data.LinkingPair
import com.example.data.MainUiState
import com.example.data.SpeakerVoice
import com.example.data.SpeechManager
import com.example.data.WordToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = AppPreferences(application)
    private val aiClient = AiServiceClient()
    private val speechManager = SpeechManager(application)

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    private var chatSessionEpoch = 0

    init {
        val themes = EndlessRoundEngine.rotatingThemeTemplates
        val speakers = LessonRepository.defaultSpeakers
        val savedThemeId = prefs.loadSelectedThemeId()
        val activeTheme = themes.firstOrNull { it.id == savedThemeId } ?: themes.first()
        val savedRound = prefs.loadRoundNumber().coerceAtLeast(1)
        val initialRound = EndlessRoundEngine.buildShuffledRound(activeTheme.id, savedRound)
        val completedIds = prefs.loadCompletedExerciseIds()
        val savedSettings = prefs.loadSettings()
        val initialMessages = prefs.loadChatMessages()

        _uiState.value = MainUiState(
            themes = themes,
            selectedThemeId = activeTheme.id,
            roundNumber = savedRound,
            activeRoundExercises = initialRound,
            completedRoundIds = emptySet(),
            currentExerciseIndex = 0,
            speakers = speakers,
            selectedSpeakerId = prefs.loadSelectedSpeakerId(),
            autoRotateSpeaker = prefs.loadAutoRotateSpeaker(),
            speechRate = prefs.loadSpeechRate(),
            pitchOffset = prefs.loadPitchOffset(),
            showLinkingMarks = prefs.loadShowLinkingMarks(),
            speakWordOnTap = prefs.loadSpeakWordOnTap(),
            xp = prefs.loadXp(),
            totalCompleted = prefs.loadTotalCompleted(),
            completedThemeExerciseIds = completedIds,
            settings = savedSettings,
            chatMessages = initialMessages
        )
        loadExerciseTokens(initialRound.first())
    }

    override fun onCleared() {
        speechManager.shutdown()
        super.onCleared()
    }

    private fun loadExerciseTokens(exercise: ExerciseItem) {
        val answerTokens = exercise.answerWords.map { WordToken(text = it) }
        val distractorTokens = exercise.distractors
            .filter { dist -> answerTokens.none { it.text.equals(dist, ignoreCase = true) } }
            .take(4)
            .map { WordToken(text = it) }
        val slots = (answerTokens + distractorTokens).shuffled().map { token ->
            BankSlot(token = token, isUsed = false)
        }
        _uiState.update {
            it.copy(
                selectedWords = emptyList(),
                bankSlots = slots,
                hintLevel = 0,
                feedback = AnswerFeedback(),
                exerciseNotice = null
            )
        }
    }

    fun selectTheme(themeId: Int) {
        val state = _uiState.value
        val theme = state.themes.firstOrNull { it.id == themeId } ?: return
        val nextRound = state.roundNumber + 1
        val freshRound = EndlessRoundEngine.buildShuffledRound(theme.id, nextRound)
        prefs.saveSelectedThemeId(theme.id)
        prefs.saveRoundNumber(nextRound)
        _uiState.update {
            it.copy(
                selectedThemeId = theme.id,
                roundNumber = nextRound,
                activeRoundExercises = freshRound,
                completedRoundIds = emptySet(),
                currentExerciseIndex = 0,
                customExercise = null,
                showThemeDialog = false
            )
        }
        loadExerciseTokens(freshRound.first())
    }

    // Native Speaker controls
    fun openSpeakerSheet() {
        _uiState.update { it.copy(showSpeakerSheet = true) }
    }

    fun closeSpeakerSheet() {
        _uiState.update { it.copy(showSpeakerSheet = false) }
    }

    fun selectSpeaker(speakerId: String) {
        prefs.saveSelectedSpeakerId(speakerId)
        _uiState.update { it.copy(selectedSpeakerId = speakerId) }
    }

    fun setSpeakerAccentFilter(accent: String) {
        _uiState.update { it.copy(speakerAccentFilter = accent) }
    }

    fun toggleAutoRotateSpeaker() {
        _uiState.update { state ->
            val next = !state.autoRotateSpeaker
            prefs.saveAutoRotateSpeaker(next)
            state.copy(autoRotateSpeaker = next)
        }
    }

    fun setSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(0.5f, 1.5f)
        prefs.saveSpeechRate(clamped)
        _uiState.update { it.copy(speechRate = clamped) }
    }

    fun setPitchOffset(offset: Float) {
        val clamped = offset.coerceIn(-0.3f, 0.3f)
        prefs.savePitchOffset(clamped)
        _uiState.update { it.copy(pitchOffset = clamped) }
    }

    fun testSpeaker(speaker: SpeakerVoice) {
        val state = _uiState.value
        val sample = "Hi, I'm ${speaker.name}. Let's practice natural English together!"
        speechManager.speak(
            text = sample,
            languageTag = speaker.languageTag,
            pitch = (speaker.basePitch + state.pitchOffset).coerceIn(0.65f, 1.35f),
            rate = state.speechRate
        )
    }

    fun testSelectedSpeaker() {
        val speaker = _uiState.value.selectedSpeaker ?: return
        testSpeaker(speaker)
    }

    fun toggleSlowSpeech() {
        _uiState.update { it.copy(isSlowSpeech = !it.isSlowSpeech) }
    }

    fun toggleShowLinkingMarks() {
        _uiState.update { state ->
            val next = !state.showLinkingMarks
            prefs.saveShowLinkingMarks(next)
            state.copy(showLinkingMarks = next)
        }
    }

    fun toggleSpeakWordOnTap() {
        _uiState.update { state ->
            val next = !state.speakWordOnTap
            prefs.saveSpeakWordOnTap(next)
            state.copy(speakWordOnTap = next)
        }
    }

    fun speakKeyPhrase() {
        val state = _uiState.value
        val phrase = state.currentExercise?.keyPhrase ?: return
        speakWithCurrentVoice(phrase, slowOverride = false)
    }

    fun speakLinkedPair(pair: LinkingPair) {
        speakWithCurrentVoice("${pair.firstWord} ${pair.secondWord}", slowOverride = true)
    }

    fun speakKeyPhraseLink() {
        val ex = _uiState.value.currentExercise ?: return
        val first = ex.keyPhraseLinkFirst ?: return
        val second = ex.keyPhraseLinkSecond ?: return
        speakWithCurrentVoice("$first $second", slowOverride = true)
    }

    fun speakCurrentAnswer(useSlowSetting: Boolean = true) {
        val answer = _uiState.value.currentExercise?.englishAnswer ?: return
        speakWithCurrentVoice(answer, slowOverride = useSlowSetting && _uiState.value.isSlowSpeech)
    }

    fun speakArrangedOrAnswer(useSlowSetting: Boolean = true) {
        val state = _uiState.value
        val text = if (state.selectedWords.isNotEmpty()) {
            state.selectedWords.joinToString(" ") { it.text }
        } else {
            state.currentExercise?.englishAnswer ?: return
        }
        speakWithCurrentVoice(text, slowOverride = useSlowSetting && state.isSlowSpeech)
    }

    private fun speakWithCurrentVoice(text: String, slowOverride: Boolean) {
        val state = _uiState.value
        val speaker = state.selectedSpeaker
        val effectiveRate = if (slowOverride) 0.65f else state.speechRate
        val effectivePitch = ((speaker?.basePitch ?: 1.0f) + state.pitchOffset).coerceIn(0.65f, 1.35f)
        speechManager.speak(
            text = text,
            languageTag = speaker?.languageTag ?: "en-US",
            pitch = effectivePitch,
            rate = effectiveRate
        )
    }

    fun tapBankSlot(slot: BankSlot) {
        val state = _uiState.value
        if (slot.isUsed || state.feedback.type == AnswerFeedbackType.CORRECT) return
        if (state.speakWordOnTap) {
            speakWithCurrentVoice(slot.token.text, slowOverride = false)
        }
        _uiState.update { current ->
            current.copy(
                bankSlots = current.bankSlots.map {
                    if (it.slotId == slot.slotId) it.copy(isUsed = true) else it
                },
                selectedWords = current.selectedWords + slot.token,
                feedback = AnswerFeedback()
            )
        }
    }

    fun tapSelectedWord(token: WordToken) {
        _uiState.update { state ->
            if (state.feedback.type == AnswerFeedbackType.CORRECT) return@update state
            state.copy(
                selectedWords = state.selectedWords.filterNot { it.id == token.id },
                bankSlots = state.bankSlots.map { slot ->
                    if (slot.token.id == token.id) slot.copy(isUsed = false) else slot
                },
                feedback = AnswerFeedback()
            )
        }
    }

    fun clearSelectedWords() {
        _uiState.update { state ->
            if (state.selectedWords.isEmpty()) return@update state
            state.copy(
                bankSlots = state.bankSlots.map { it.copy(isUsed = false) },
                selectedWords = emptyList(),
                feedback = AnswerFeedback()
            )
        }
    }

    fun retryArrange() {
        _uiState.update { state ->
            state.copy(
                feedback = AnswerFeedback()
            )
        }
    }

    fun revealHintWord() {
        val state = _uiState.value
        val exercise = state.currentExercise ?: return
        if (state.feedback.type == AnswerFeedbackType.CORRECT) return
        val targetWords = exercise.answerWords
        val nextPosition = state.selectedWords.size
        if (nextPosition >= targetWords.size) return

        val mismatchIndex = state.selectedWords.indices.firstOrNull { idx ->
            idx >= targetWords.size || !state.selectedWords[idx].text.equals(targetWords[idx], ignoreCase = true)
        } ?: -1
        val expectedIndex = if (mismatchIndex >= 0) mismatchIndex else nextPosition
        val expectedWord = targetWords[expectedIndex]

        val keptWords = if (mismatchIndex >= 0) {
            state.selectedWords.subList(0, mismatchIndex)
        } else {
            state.selectedWords
        }
        val keptIds = keptWords.map { it.id }.toSet()
        val matchedSlot = state.bankSlots.firstOrNull {
            it.token.id !in keptIds && it.token.text.equals(expectedWord, ignoreCase = true)
        }

        val finalWords = if (matchedSlot != null) keptWords + matchedSlot.token else keptWords + WordToken(text = expectedWord)
        val finalIds = finalWords.map { it.id }.toSet()

        if (state.speakWordOnTap) {
            speakWithCurrentVoice(expectedWord, slowOverride = false)
        }
        _uiState.update {
            it.copy(
                selectedWords = finalWords,
                bankSlots = it.bankSlots.map { slot -> slot.copy(isUsed = slot.token.id in finalIds) },
                hintLevel = it.hintLevel + 1,
                feedback = AnswerFeedback()
            )
        }
    }

    fun checkAnswer() {
        val state = _uiState.value
        val exercise = state.currentExercise ?: return
        if (state.selectedWords.isEmpty()) {
            _uiState.update {
                it.copy(
                    feedback = AnswerFeedback(
                        type = AnswerFeedbackType.INCORRECT,
                        message = "Susun blok kata terlebih dahulu sebelum memeriksa jawaban."
                    )
                )
            }
            return
        }

        val userSentence = state.selectedWords.joinToString(" ") { it.text }
        val normalizedUser = ExerciseItem.normalizeForCompare(userSentence)
        val validAnswers = (listOf(exercise.englishAnswer) + exercise.acceptedAlternatives)
            .map { ExerciseItem.normalizeForCompare(it) }

        if (normalizedUser in validAnswers) {
            val isNewCompletion = exercise.id !in state.completedRoundIds
            val earned = when {
                !isNewCompletion && !exercise.isCustomGenerated -> 5
                state.hintLevel == 0 -> 25
                else -> 15
            }
            val newXp = state.xp + earned
            val newRoundCompleted = if (!exercise.isCustomGenerated) {
                state.completedRoundIds + exercise.id
            } else {
                state.completedRoundIds
            }
            val newCompletedIds = if (!exercise.isCustomGenerated) {
                state.completedThemeExerciseIds + exercise.id
            } else {
                state.completedThemeExerciseIds
            }
            val newTotal = if (isNewCompletion || exercise.isCustomGenerated) {
                state.totalCompleted + 1
            } else {
                state.totalCompleted
            }

            prefs.saveXp(newXp)
            prefs.saveTotalCompleted(newTotal)
            prefs.saveCompletedExerciseIds(newCompletedIds)

            _uiState.update {
                it.copy(
                    xp = newXp,
                    totalCompleted = newTotal,
                    completedRoundIds = newRoundCompleted,
                    completedThemeExerciseIds = newCompletedIds,
                    feedback = AnswerFeedback(
                        type = AnswerFeedbackType.CORRECT,
                        message = exercise.grammarNote,
                        earnedXp = earned
                    )
                )
            }
            speakCurrentAnswer(useSlowSetting = false)
        } else {
            _uiState.update {
                it.copy(
                    feedback = AnswerFeedback(
                        type = AnswerFeedbackType.INCORRECT,
                        message = exercise.englishAnswer
                    )
                )
            }
        }
    }

    fun nextExercise() {
        val state = _uiState.value
        val themes = state.themes
        val activeList = state.activeRoundExercises
        if (activeList.isEmpty()) return

        val nextSpeakerId = if (state.autoRotateSpeaker && state.speakers.isNotEmpty()) {
            val idx = state.speakers.indexOfFirst { it.id == state.selectedSpeakerId }
            val rotated = state.speakers[(idx + 1) % state.speakers.size].id
            prefs.saveSelectedSpeakerId(rotated)
            rotated
        } else {
            state.selectedSpeakerId
        }

        val finishedSix = state.completedRoundIds.size >= activeList.size ||
            (state.customExercise == null && state.currentExerciseIndex >= activeList.lastIndex)

        if (finishedSix && themes.isNotEmpty()) {
            val nextThemeId = EndlessRoundEngine.pickNextThemeId(state.selectedThemeId, themes)
            val nextTheme = themes.firstOrNull { it.id == nextThemeId } ?: themes.first()
            val nextRound = state.roundNumber + 1
            val freshRound = EndlessRoundEngine.buildShuffledRound(nextTheme.id, nextRound)
            prefs.saveSelectedThemeId(nextTheme.id)
            prefs.saveRoundNumber(nextRound)
            _uiState.update {
                it.copy(
                    selectedThemeId = nextTheme.id,
                    roundNumber = nextRound,
                    activeRoundExercises = freshRound,
                    completedRoundIds = emptySet(),
                    currentExerciseIndex = 0,
                    customExercise = null,
                    selectedSpeakerId = nextSpeakerId
                )
            }
            loadExerciseTokens(freshRound.first())
            _uiState.update {
                it.copy(
                    exerciseNotice = "Putaran #$nextRound dimulai! Tema berganti ke \"${nextTheme.title}\" — 6 soal acak (5 tenses, 1 idiom & 1 pasif)."
                )
            }
            return
        }

        val nextIndex = if (state.customExercise != null) {
            state.currentExerciseIndex
        } else {
            (state.currentExerciseIndex + 1).coerceAtMost(activeList.lastIndex)
        }

        _uiState.update {
            it.copy(
                currentExerciseIndex = nextIndex,
                customExercise = null,
                selectedSpeakerId = nextSpeakerId
            )
        }
        loadExerciseTokens(activeList[nextIndex])
    }

    fun generateNewExercise() {
        val state = _uiState.value
        val theme = state.currentTheme ?: return
        if (!state.settings.isConfigured) {
            if (state.settings.fallbackToBuiltIn) {
                nextExercise()
                _uiState.update {
                    it.copy(
                        exerciseNotice = "Memuat soal dari bank bawaan. Atur provider di Pengaturan untuk membuat soal online."
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        exerciseNotice = "Untuk membuat soal baru secara online, atur provider di menu Pengaturan."
                    )
                }
            }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isGeneratingExercise = true, exerciseNotice = null) }
            val result = aiClient.generateExercise(state.settings, theme)
            result.fold(
                onSuccess = { exercise ->
                    _uiState.update {
                        it.copy(
                            isGeneratingExercise = false,
                            customExercise = exercise
                        )
                    }
                    loadExerciseTokens(exercise)
                },
                onFailure = { error ->
                    if (state.settings.fallbackToBuiltIn) {
                        nextExercise()
                        _uiState.update {
                            it.copy(
                                isGeneratingExercise = false,
                                exerciseNotice = "Koneksi gagal, kembali ke bank soal bawaan."
                            )
                        }
                    } else {
                        _uiState.update {
                            it.copy(
                                isGeneratingExercise = false,
                                exerciseNotice = error.message ?: "Gagal memuat soal baru."
                            )
                        }
                    }
                }
            )
        }
    }

    fun dismissExerciseNotice() {
        _uiState.update { it.copy(exerciseNotice = null) }
    }

    fun resetCurrentThemeProgress() {
        val state = _uiState.value
        val theme = state.currentTheme ?: return
        val freshRound = EndlessRoundEngine.buildShuffledRound(theme.id, state.roundNumber)
        _uiState.update {
            it.copy(
                activeRoundExercises = freshRound,
                completedRoundIds = emptySet(),
                currentExerciseIndex = 0,
                customExercise = null,
                showResetSessionDialog = false
            )
        }
        loadExerciseTokens(freshRound.first())
    }

    // Tutor Chat
    fun openTutorSheet() {
        _uiState.update { it.copy(showTutorSheet = true, tutorError = null) }
    }

    fun closeTutorSheet() {
        _uiState.update { it.copy(showTutorSheet = false) }
    }

    fun requestDeleteChat() {
        _uiState.update { it.copy(showDeleteChatDialog = true) }
    }

    fun dismissDeleteChatDialog() {
        _uiState.update { it.copy(showDeleteChatDialog = false) }
    }

    fun confirmDeleteChat() {
        chatSessionEpoch++
        prefs.clearChatMessages()
        _uiState.update {
            it.copy(
                chatMessages = emptyList(),
                isTutorSending = false,
                tutorError = null,
                showDeleteChatDialog = false
            )
        }
    }

    fun sendTutorMessage(rawText: String) {
        val text = rawText.trim()
        if (text.isBlank()) return
        val state = _uiState.value
        val requestEpoch = chatSessionEpoch
        val userMessage = ChatMessage(isUser = true, text = text)
        val updatedWithUser = state.chatMessages + userMessage

        if (!state.settings.isConfigured) {
            val noticeMsg = ChatMessage(
                isUser = false,
                text = "Provider online belum diatur. Tekan 'Atur Provider' untuk memasukkan API key atau memilih endpoint.",
                isNotice = true
            )
            val updated = updatedWithUser + noticeMsg
            prefs.saveChatMessages(updated)
            _uiState.update { it.copy(chatMessages = updated, tutorError = null) }
            return
        }

        prefs.saveChatMessages(updatedWithUser)
        _uiState.update {
            it.copy(
                chatMessages = updatedWithUser,
                isTutorSending = true,
                tutorError = null
            )
        }

        viewModelScope.launch {
            val result = aiClient.sendTutorMessage(
                settings = state.settings,
                exercise = state.currentExercise,
                theme = state.currentTheme,
                history = updatedWithUser.dropLast(1),
                userMessage = text
            )
            if (requestEpoch != chatSessionEpoch) return@launch
            result.fold(
                onSuccess = { reply ->
                    val botMessage = ChatMessage(isUser = false, text = reply)
                    _uiState.update { current ->
                        val next = current.chatMessages + botMessage
                        prefs.saveChatMessages(next)
                        current.copy(chatMessages = next, isTutorSending = false)
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isTutorSending = false,
                            tutorError = error.message ?: "Gagal mengirim pesan ke tutor."
                        )
                    }
                }
            )
        }
    }

    // Settings
    fun openSettingsSheet() {
        _uiState.update {
            it.copy(
                showSettingsSheet = true,
                showTutorSheet = false,
                connectionTestStatus = null,
                fetchModelsStatus = null
            )
        }
    }

    fun closeSettingsSheet() {
        _uiState.update { it.copy(showSettingsSheet = false) }
    }

    fun saveSettings(updated: ApiSettings) {
        val normalized = updated.copy(
            geminiBaseUrl = AiServiceClient.normalizeGeminiBaseUrl(updated.geminiBaseUrl),
            geminiModel = AiServiceClient.normalizeModelName(updated.geminiModel)
                .ifBlank { ApiSettings.DEFAULT_GEMINI_MODEL },
            customBaseUrl = updated.customBaseUrl.trim(),
            customApiKey = updated.customApiKey.trim(),
            customModel = updated.customModel.trim(),
            extraHeadersJson = updated.extraHeadersJson.trim()
        )
        prefs.saveSettings(normalized)
        _uiState.update {
            it.copy(
                settings = normalized,
                showSettingsSheet = false,
                connectionTestStatus = null,
                fetchModelsStatus = null
            )
        }
    }

    fun clearActiveApiKey(draft: ApiSettings): ApiSettings {
        val cleared = when (draft.provider) {
            ApiProvider.GEMINI -> draft.copy(geminiApiKey = "")
            ApiProvider.CUSTOM -> draft.copy(customApiKey = "")
            ApiProvider.BUILTIN -> draft
        }
        prefs.saveSettings(cleared)
        _uiState.update {
            it.copy(
                settings = cleared,
                connectionTestStatus = "API key berhasil dihapus.",
                connectionTestIsError = false
            )
        }
        return cleared
    }

    fun fetchOnlineModels(draft: ApiSettings) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isFetchingModels = true,
                    fetchModelsStatus = null,
                    fetchModelsIsError = false
                )
            }
            val result = aiClient.fetchOnlineModels(draft)
            result.fold(
                onSuccess = { models ->
                    _uiState.update {
                        it.copy(
                            isFetchingModels = false,
                            onlineModels = models,
                            fetchModelsStatus = if (models.isNotEmpty()) {
                                "${models.size} model terbaru ditemukan secara online."
                            } else {
                                "Server tidak mengembalikan model yang mendukung chat."
                            },
                            fetchModelsIsError = models.isEmpty()
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isFetchingModels = false,
                            fetchModelsStatus = error.message ?: "Gagal memuat daftar model.",
                            fetchModelsIsError = true
                        )
                    }
                }
            )
        }
    }

    fun testConnection(draft: ApiSettings) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isTestingConnection = true,
                    connectionTestStatus = null,
                    connectionTestIsError = false
                )
            }
            val result = aiClient.testConnection(draft)
            result.fold(
                onSuccess = { message ->
                    _uiState.update {
                        it.copy(
                            isTestingConnection = false,
                            connectionTestStatus = message,
                            connectionTestIsError = false
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isTestingConnection = false,
                            connectionTestStatus = error.message ?: "Koneksi gagal.",
                            connectionTestIsError = true
                        )
                    }
                }
            )
        }
    }

    fun switchProviderResetModels() {
        _uiState.update {
            it.copy(
                onlineModels = emptyList(),
                fetchModelsStatus = null,
                connectionTestStatus = null
            )
        }
    }

    // Dialog toggles
    fun setShowThemeDialog(show: Boolean) {
        _uiState.update { it.copy(showThemeDialog = show) }
    }

    fun setShowResetSessionDialog(show: Boolean) {
        _uiState.update { it.copy(showResetSessionDialog = show) }
    }

    fun setShowCefrDialog(show: Boolean) {
        _uiState.update { it.copy(showCefrDialog = show) }
    }
}
