package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.MainViewModel
import com.example.ui.components.ExerciseSection
import com.example.ui.components.FrontProfileCard
import com.example.ui.components.ResetSessionDialog
import com.example.ui.components.SettingsSheet
import com.example.ui.components.SpeakerSheet
import com.example.ui.components.ThemePickerDialog
import com.example.ui.components.TutorSheet
import com.example.ui.theme.AppCanvas
import com.example.ui.theme.BelajarInggrisTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                Color.Transparent.toArgb(),
                Color.Transparent.toArgb()
            ),
            navigationBarStyle = SystemBarStyle.light(
                Color.Transparent.toArgb(),
                Color.Transparent.toArgb()
            )
        )
        setContent {
            BelajarInggrisTheme {
                BelajarInggrisApp()
            }
        }
    }
}

@Composable
fun BelajarInggrisApp(
    viewModel: MainViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val scrollState = rememberScrollState()

    val silverCanvasBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFECEFF3),
            Color(0xFFE1E5EB),
            Color(0xFFD8DEE6)
        )
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(silverCanvasBrush),
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                FrontProfileCard(
                    theme = state.currentTheme,
                    roundNumber = state.roundNumber,
                    activeTenseLabel = state.currentExercise?.tenseLabel ?: "Simple Present",
                    progressCount = state.themeProgressCount,
                    totalCount = state.themeTotalCount,
                    totalCompleted = state.totalCompleted,
                    xp = state.xp,
                    speaker = state.selectedSpeaker,
                    isIdiomQuestion = state.currentExercise?.isIdiom == true,
                    isPassiveQuestion = state.currentExercise?.isPassive == true,
                    isConnected = state.settings.isConfigured,
                    isGenerating = state.isGeneratingExercise,
                    onOpenSettings = viewModel::openSettingsSheet,
                    onResetSession = { viewModel.setShowResetSessionDialog(true) },
                    onOpenThemes = { viewModel.setShowThemeDialog(true) },
                    onOpenSpeakers = viewModel::openSpeakerSheet,
                    onGenerateNewExercise = viewModel::generateNewExercise,
                    onOpenTutor = viewModel::openTutorSheet
                )

                state.currentExercise?.let { exercise ->
                    ExerciseSection(
                        theme = state.currentTheme,
                        exercise = exercise,
                        turnNumber = state.currentExerciseIndex + 1,
                        totalInTheme = state.themeTotalCount,
                        speaker = state.selectedSpeaker,
                        isSlowSpeech = state.isSlowSpeech,
                        showLinkingMarks = state.showLinkingMarks,
                        speakWordOnTap = state.speakWordOnTap,
                        selectedWords = state.selectedWords,
                        bankSlots = state.bankSlots,
                        linkingPairs = state.activeLinkingPairs,
                        feedback = state.feedback,
                        exerciseNotice = state.exerciseNotice,
                        onSpeakKeyPhrase = viewModel::speakKeyPhrase,
                        onSpeakKeyPhraseLink = viewModel::speakKeyPhraseLink,
                        onSpeakArrangedOrAnswer = { viewModel.speakArrangedOrAnswer(useSlowSetting = true) },
                        onSpeakLinkedPair = viewModel::speakLinkedPair,
                        onToggleSlowSpeech = viewModel::toggleSlowSpeech,
                        onToggleLinkingMarks = viewModel::toggleShowLinkingMarks,
                        onToggleSpeakWordOnTap = viewModel::toggleSpeakWordOnTap,
                        onOpenSpeakers = viewModel::openSpeakerSheet,
                        onTapBankSlot = viewModel::tapBankSlot,
                        onTapSelectedWord = viewModel::tapSelectedWord,
                        onClearClick = viewModel::clearSelectedWords,
                        onRetryArrange = viewModel::retryArrange,
                        onCheckAnswer = viewModel::checkAnswer,
                        onNextExercise = viewModel::nextExercise,
                        onOpenTutor = viewModel::openTutorSheet,
                        onOpenSettings = viewModel::openSettingsSheet,
                        onDismissNotice = viewModel::dismissExerciseNotice
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (state.showSpeakerSheet) {
        SpeakerSheet(
            speakers = state.speakers,
            selectedSpeakerId = state.selectedSpeakerId,
            accentFilter = state.speakerAccentFilter,
            autoRotate = state.autoRotateSpeaker,
            speechRate = state.speechRate,
            pitchOffset = state.pitchOffset,
            onSelectSpeaker = viewModel::selectSpeaker,
            onAccentFilterChange = viewModel::setSpeakerAccentFilter,
            onToggleAutoRotate = viewModel::toggleAutoRotateSpeaker,
            onSpeechRateChange = viewModel::setSpeechRate,
            onPitchOffsetChange = viewModel::setPitchOffset,
            onTestSpeaker = viewModel::testSpeaker,
            onTestSelectedSpeaker = viewModel::testSelectedSpeaker,
            onDismiss = viewModel::closeSpeakerSheet
        )
    }

    if (state.showTutorSheet) {
        TutorSheet(
            theme = state.currentTheme,
            exercise = state.currentExercise,
            messages = state.chatMessages,
            isSending = state.isTutorSending,
            errorMessage = state.tutorError,
            isConfigured = state.settings.isConfigured,
            showDeleteDialog = state.showDeleteChatDialog,
            onDismiss = viewModel::closeTutorSheet,
            onSendMessage = viewModel::sendTutorMessage,
            onSpeakAnswer = { viewModel.speakCurrentAnswer(useSlowSetting = false) },
            onRequestDeleteChat = viewModel::requestDeleteChat,
            onDismissDeleteDialog = viewModel::dismissDeleteChatDialog,
            onConfirmDeleteChat = viewModel::confirmDeleteChat,
            onOpenSettings = viewModel::openSettingsSheet
        )
    }

    if (state.showSettingsSheet) {
        SettingsSheet(
            currentSettings = state.settings,
            onlineModels = state.onlineModels,
            isFetchingModels = state.isFetchingModels,
            fetchModelsStatus = state.fetchModelsStatus,
            fetchModelsIsError = state.fetchModelsIsError,
            isTestingConnection = state.isTestingConnection,
            connectionTestStatus = state.connectionTestStatus,
            connectionTestIsError = state.connectionTestIsError,
            showCefrDialog = state.showCefrDialog,
            onOpenCefrDialog = { viewModel.setShowCefrDialog(true) },
            onDismissCefrDialog = { viewModel.setShowCefrDialog(false) },
            onDismiss = viewModel::closeSettingsSheet,
            onSave = viewModel::saveSettings,
            onClearKey = viewModel::clearActiveApiKey,
            onFetchModels = viewModel::fetchOnlineModels,
            onTestConnection = viewModel::testConnection,
            onProviderSwitched = viewModel::switchProviderResetModels
        )
    }

    if (state.showThemeDialog) {
        ThemePickerDialog(
            themes = state.themes,
            selectedThemeId = state.selectedThemeId,
            completedIds = state.completedThemeExerciseIds,
            onSelectTheme = viewModel::selectTheme,
            onDismiss = { viewModel.setShowThemeDialog(false) }
        )
    }

    if (state.showResetSessionDialog) {
        ResetSessionDialog(
            themeTitle = state.currentTheme?.title.orEmpty(),
            onConfirm = viewModel::resetCurrentThemeProgress,
            onDismiss = { viewModel.setShowResetSessionDialog(false) }
        )
    }
}
