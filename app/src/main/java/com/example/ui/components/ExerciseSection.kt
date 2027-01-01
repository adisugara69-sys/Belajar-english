package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.SlowMotionVideo
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AnswerFeedback
import com.example.data.AnswerFeedbackType
import com.example.data.BankSlot
import com.example.data.ExerciseItem
import com.example.data.LessonTheme
import com.example.data.LinkingPair
import com.example.data.SpeakerVoice
import com.example.data.WordToken
import com.example.ui.theme.BrandAmber
import com.example.ui.theme.BrandAmberBorder
import com.example.ui.theme.BrandAmberContainer
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueBorder
import com.example.ui.theme.BrandBlueContainer
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.BrandCoral
import com.example.ui.theme.CardWhite
import com.example.ui.theme.ErrorContainer
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.FlatSurface
import com.example.ui.theme.GoogleBlueBorder
import com.example.ui.theme.GoogleBlueSoft
import com.example.ui.theme.GoogleGreenBorder
import com.example.ui.theme.GoogleGreenSoft
import com.example.ui.theme.GoogleRed
import com.example.ui.theme.GoogleRedBorder
import com.example.ui.theme.GoogleRedSoft
import com.example.ui.theme.GoogleYellowBorder
import com.example.ui.theme.GoogleYellowSoft
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MutedBlack
import com.example.ui.theme.PrimaryBlack
import com.example.ui.theme.SoftGrayBorder
import com.example.ui.theme.SubtleFill
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExerciseSection(
    theme: LessonTheme?,
    exercise: ExerciseItem,
    turnNumber: Int,
    totalInTheme: Int,
    speaker: SpeakerVoice?,
    isSlowSpeech: Boolean,
    showLinkingMarks: Boolean,
    speakWordOnTap: Boolean,
    selectedWords: List<WordToken>,
    bankSlots: List<BankSlot>,
    linkingPairs: List<LinkingPair>,
    feedback: AnswerFeedback,
    exerciseNotice: String?,
    onSpeakKeyPhrase: () -> Unit,
    onSpeakKeyPhraseLink: () -> Unit,
    onSpeakArrangedOrAnswer: () -> Unit,
    onSpeakLinkedPair: (LinkingPair) -> Unit,
    onToggleSlowSpeech: () -> Unit,
    onToggleLinkingMarks: () -> Unit,
    onToggleSpeakWordOnTap: () -> Unit,
    onOpenSpeakers: () -> Unit,
    onTapBankSlot: (BankSlot) -> Unit,
    onTapSelectedWord: (WordToken) -> Unit,
    onClearClick: () -> Unit,
    onRetryArrange: () -> Unit,
    onCheckAnswer: () -> Unit,
    onNextExercise: () -> Unit,
    onOpenTutor: () -> Unit,
    onOpenSettings: () -> Unit,
    onDismissNotice: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Optional notice banner
        AnimatedVisibility(visible = exerciseNotice != null) {
            if (exerciseNotice != null) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = BrandBlueContainer,
                    border = BorderStroke(1.dp, BrandBlueBorder),
                    shadowElevation = 0.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ErrorOutline,
                            contentDescription = null,
                            tint = BrandBlueDark,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = exerciseNotice,
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkBlack,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = {
                            onDismissNotice()
                            onOpenSettings()
                        }) {
                            Text("Atur", color = BrandBlue, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Section Heading + Turn Badge (matches SS 6)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.exercise_title),
                style = MaterialTheme.typography.headlineSmall,
                color = InkBlack,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = CardWhite,
                border = BorderStroke(1.dp, SoftGrayBorder),
                shadowElevation = 0.dp
            ) {
                Text(
                    text = if (exercise.isCustomGenerated) {
                        "Soal Baru"
                    } else {
                        stringResource(R.string.exercise_turn_badge, turnNumber, totalInTheme)
                    },
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MutedBlack,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Key Phrase Card with optional connected speech callout (matches SS 6)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = FlatSurface,
            border = BorderStroke(1.dp, SoftGrayBorder),
            shadowElevation = 0.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min)
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .fillMaxHeight()
                        .background(BrandBlue)
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 14.dp, vertical = 14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(38.dp),
                            shape = CircleShape,
                            color = BrandBlue,
                            shadowElevation = 0.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.ChatBubbleOutline,
                                    contentDescription = null,
                                    tint = CardWhite,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.key_phrase_header),
                                style = MaterialTheme.typography.labelSmall,
                                color = BrandBlueDark
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "\"${if (showLinkingMarks) exercise.formattedKeyPhraseWithLink else exercise.keyPhrase}\"",
                                style = MaterialTheme.typography.titleLarge,
                                color = BrandBlueDark
                            )
                        }
                        val kpInteraction = remember { MutableInteractionSource() }
                        val kpPressed by kpInteraction.collectIsPressedAsState()
                        IconButton(
                            onClick = onSpeakKeyPhrase,
                            interactionSource = kpInteraction,
                            modifier = Modifier.testTag("speak_key_phrase_button")
                        ) {
                            Tactile2DIconBadge(
                                size = 38.dp,
                                shape = RoundedCornerShape(10.dp),
                                topColor = Color(0xFFFFFFFF),
                                bottomColor = Color(0xFFEFF4FE),
                                lipColor = Color(0xFFAECBFA),
                                borderColor = BrandBlueBorder,
                                icon = Icons.AutoMirrored.Rounded.VolumeUp,
                                iconTint = BrandBlue,
                                iconShadowColor = Color.White.copy(alpha = 0.9f),
                                contentDescription = "Putar ungkapan utama",
                                iconSize = 19.dp,
                                lipDepth = 2.5.dp,
                                highlightAlpha = 0.7f,
                                isPressed = kpPressed
                            )
                        }
                    }

                    // Connected Speech Yellow Callout inside Key Phrase card (exact SS 6!)
                    if (showLinkingMarks && exercise.keyPhraseLinkFirst != null && exercise.keyPhraseLinkSecond != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable(onClick = onSpeakKeyPhraseLink),
                            shape = RoundedCornerShape(10.dp),
                            color = GoogleYellowSoft,
                            border = BorderStroke(1.dp, GoogleYellowBorder),
                            shadowElevation = 0.dp
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 11.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Link,
                                    contentDescription = null,
                                    tint = BrandAmber,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Sambung suara: ${exercise.keyPhraseLinkFirst} ‿ ${exercise.keyPhraseLinkSecond} → \"${exercise.keyPhraseLinkFirst}-${exercise.keyPhraseLinkSecond}\"",
                                    style = MaterialTheme.typography.labelMedium.copy(fontStyle = FontStyle.Italic),
                                    color = BrandAmber
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = BrandBlueBorder)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        Text(
                            text = "${stringResource(R.string.meaning_prefix)} ",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = BrandBlue
                        )
                        Text(
                            text = exercise.keyPhraseMeaning,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = InkBlack
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Main Indonesian Prompt Card (matches SS 6)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = FlatSurface,
            border = BorderStroke(1.dp, SoftGrayBorder),
            shadowElevation = 0.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min)
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .fillMaxHeight()
                        .background(BrandCoral)
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = BrandBlueContainer,
                                border = BorderStroke(1.dp, BrandBlueBorder),
                                shadowElevation = 0.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Person,
                                        contentDescription = null,
                                        tint = BrandBlueDark,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = exercise.roleName,
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = BrandBlueDark
                                    )
                                }
                            }
                            if (exercise.isPassive) {
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = GoogleGreenSoft,
                                    border = BorderStroke(1.dp, GoogleGreenBorder),
                                    shadowElevation = 0.dp
                                ) {
                                    Text(
                                        text = "Pasif",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = SuccessGreen,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            if (exercise.isIdiom) {
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = GoogleYellowSoft,
                                    border = BorderStroke(1.dp, GoogleYellowBorder),
                                    shadowElevation = 0.dp
                                ) {
                                    Text(
                                        text = "Idiom",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = BrandAmber,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }

                        Text(
                            text = exercise.tenseLabel,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                            color = MutedBlack
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            val promptSpeakerInteraction = remember { MutableInteractionSource() }
                            val promptSpeakerPressed by promptSpeakerInteraction.collectIsPressedAsState()
                            IconButton(
                                onClick = onSpeakArrangedOrAnswer,
                                interactionSource = promptSpeakerInteraction,
                                modifier = Modifier.testTag("speak_sentence_button")
                            ) {
                                Tactile2DIconBadge(
                                    size = 44.dp,
                                    shape = RoundedCornerShape(12.dp),
                                    topColor = Color(0xFF4F93F7),
                                    bottomColor = BrandBlue,
                                    lipColor = Color(0xFF124A9E),
                                    borderColor = Color(0xFF1557B0),
                                    icon = Icons.AutoMirrored.Rounded.VolumeUp,
                                    iconTint = CardWhite,
                                    iconShadowColor = Color.Black.copy(alpha = 0.2f),
                                    contentDescription = "Putar pengucapan bahasa Inggris",
                                    iconSize = 22.dp,
                                    lipDepth = 3.dp,
                                    highlightAlpha = 0.35f,
                                    isPressed = promptSpeakerPressed
                                )
                            }
                            SlowSpeedPill(
                                isSlow = isSlowSpeech,
                                onClick = onToggleSlowSpeech,
                                modifier = Modifier.testTag("slow_speed_toggle")
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = exercise.indonesianPrompt,
                                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                                color = InkBlack
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.translate_instruction),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedBlack
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Speaker footer row
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SubtleFill,
                        shadowElevation = 0.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.RecordVoiceOver,
                                    contentDescription = null,
                                    tint = BrandBlue,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "Native Speaker: ${speaker?.fullLabel ?: "Liam (US Casual)"}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PrimaryBlack
                                )
                            }
                            TextButton(
                                onClick = onOpenSpeakers,
                                modifier = Modifier.testTag("change_speaker_button")
                            ) {
                                Text(
                                    text = stringResource(R.string.action_change_speaker),
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = BrandBlue
                                )
                                Spacer(modifier = Modifier.width(3.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = BrandBlue,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Answer Area Header + Tanda Sambung & Suara Kata Controls (EXACT SS 2 & SS 4!)
        Text(
            text = stringResource(R.string.answer_area_header),
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = MutedBlack
        )
        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(999.dp))
                    .clickable(onClick = onToggleLinkingMarks)
                    .testTag("toggle_linking_button"),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = if (showLinkingMarks) GoogleYellowSoft else SubtleFill,
                    border = BorderStroke(1.dp, if (showLinkingMarks) GoogleYellowBorder else HairlineBorder),
                    shadowElevation = 0.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Link,
                            contentDescription = null,
                            tint = if (showLinkingMarks) BrandAmber else MutedBlack,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = "Tanda Sambung: ${if (showLinkingMarks) "ON" else "OFF"}",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = if (showLinkingMarks) BrandAmber else PrimaryBlack
                        )
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onToggleSpeakWordOnTap)
                    .padding(end = 6.dp)
                    .testTag("toggle_word_audio_button")
            ) {
                Checkbox(
                    checked = speakWordOnTap,
                    onCheckedChange = { onToggleSpeakWordOnTap() },
                    colors = CheckboxDefaults.colors(
                        checkedColor = BrandBlue,
                        uncheckedColor = HairlineBorder
                    )
                )
                Text(
                    text = "Suara kata",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                    color = PrimaryBlack
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Answer Builder Box with inline Speaker, 0.65x, flat 2D Word Blocks, and Connected Speech Linking Chips (SS 2 & SS 4!)
        val answerBoxColor = when (feedback.type) {
            AnswerFeedbackType.CORRECT -> GoogleGreenSoft
            AnswerFeedbackType.INCORRECT -> GoogleRedSoft
            AnswerFeedbackType.NONE -> GoogleBlueSoft
        }
        val answerBorderColor = when (feedback.type) {
            AnswerFeedbackType.CORRECT -> SuccessGreen
            AnswerFeedbackType.INCORRECT -> GoogleRed
            AnswerFeedbackType.NONE -> GoogleBlueBorder
        }

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 108.dp),
            shape = RoundedCornerShape(16.dp),
            color = answerBoxColor,
            border = BorderStroke(
                width = if (feedback.type != AnswerFeedbackType.NONE) 1.5.dp else 1.dp,
                color = answerBorderColor
            ),
            shadowElevation = 0.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    val answerSpeakerInteraction = remember { MutableInteractionSource() }
                    val answerSpeakerPressed by answerSpeakerInteraction.collectIsPressedAsState()
                    IconButton(
                        onClick = onSpeakArrangedOrAnswer,
                        interactionSource = answerSpeakerInteraction,
                        modifier = Modifier.testTag("speak_arranged_button")
                    ) {
                        Tactile2DIconBadge(
                            size = 40.dp,
                            shape = RoundedCornerShape(10.dp),
                            topColor = Color(0xFF4F93F7),
                            bottomColor = BrandBlue,
                            lipColor = Color(0xFF124A9E),
                            borderColor = Color(0xFF1557B0),
                            icon = Icons.AutoMirrored.Rounded.VolumeUp,
                            iconTint = CardWhite,
                            iconShadowColor = Color.Black.copy(alpha = 0.2f),
                            contentDescription = "Putar susunan jawaban",
                            iconSize = 20.dp,
                            lipDepth = 2.5.dp,
                            highlightAlpha = 0.35f,
                            isPressed = answerSpeakerPressed
                        )
                    }
                    SlowSpeedPill(
                        isSlow = isSlowSpeech,
                        onClick = onToggleSlowSpeech
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                if (selectedWords.isEmpty()) {
                    Text(
                        text = stringResource(R.string.answer_placeholder),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedBlack,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                } else {
                    val linksByIndex = linkingPairs.associateBy { it.afterWordIndex }
                    FlowRow(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        selectedWords.forEachIndexed { idx, token ->
                            WordBlockChip2D(
                                text = token.text,
                                isSelectedInAnswer = true,
                                onClick = { onTapSelectedWord(token) }
                            )
                            val linkAfter = linksByIndex[idx]
                            if (showLinkingMarks && linkAfter != null) {
                                LinkedSpeechChip(
                                    label = linkAfter.displayLabel,
                                    onClick = { onSpeakLinkedPair(linkAfter) }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Connected speech counter + Clear All link (matches SS 2 & SS 4!)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (showLinkingMarks) {
                    "${linkingPairs.size} sambungan kata terdeteksi (ketuk ‿ untuk dengar)"
                } else {
                    "Tanda sambung sedang nonaktif"
                },
                style = MaterialTheme.typography.labelMedium,
                color = if (showLinkingMarks && linkingPairs.isNotEmpty()) BrandAmber else MutedBlack,
                modifier = Modifier.weight(1f)
            )
            TextButton(
                onClick = onClearClick,
                enabled = selectedWords.isNotEmpty() && feedback.type != AnswerFeedbackType.CORRECT,
                modifier = Modifier.testTag("clear_answer_button")
            ) {
                Text(
                    text = "Hapus semua",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = if (selectedWords.isNotEmpty()) MutedBlack else HairlineBorder
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Word Bank Grid preserving recessed empty gray slots (matches SS 2 & SS 4!)
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            bankSlots.forEach { slot ->
                if (slot.isUsed) {
                    // Recessed placeholder slot matching the width of the moved word
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SubtleFill,
                        border = BorderStroke(1.dp, SoftGrayBorder),
                        shadowElevation = 0.dp
                    ) {
                        Text(
                            text = slot.token.text,
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.Transparent,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                } else {
                    WordBlockChip2D(
                        text = slot.token.text,
                        isSelectedInAnswer = false,
                        onClick = { onTapBankSlot(slot) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Incorrect Feedback Card (matches SS 2!)
        AnimatedVisibility(visible = feedback.type == AnswerFeedbackType.INCORRECT) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp),
                shape = RoundedCornerShape(16.dp),
                color = ErrorContainer,
                border = BorderStroke(1.dp, GoogleRedBorder),
                shadowElevation = 0.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Surface(
                            modifier = Modifier.size(32.dp),
                            shape = CircleShape,
                            color = ErrorRed,
                            shadowElevation = 0.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = null,
                                    tint = CardWhite,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Belum tepat, yuk susun ulang!",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = ErrorRed
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Susunan tepat: ${feedback.message}",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    textDecoration = TextDecoration.Underline,
                                    fontWeight = FontWeight.Medium
                                ),
                                color = ErrorRed
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Button(
                        onClick = onRetryArrange,
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoogleRed,
                            contentColor = CardWhite
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("retry_arrange_button")
                    ) {
                        Text(
                            text = "COBA SUSUN ULANG",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }

        // Primary Check Control when not yet solved
        if (feedback.type != AnswerFeedbackType.CORRECT) {
            Button(
                onClick = onCheckAnswer,
                shape = RoundedCornerShape(12.dp),
                elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrandBlue,
                    contentColor = CardWhite
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("check_answer_button")
            ) {
                Text(
                    text = stringResource(R.string.btn_check_answer),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

        // Bedah Rumus Grammar & Pemula Card (EXACT SS 3 & SS 4!) when answer is CORRECT
        AnimatedVisibility(visible = feedback.type == AnswerFeedbackType.CORRECT) {
            Column(modifier = Modifier.fillMaxWidth()) {
                val breakdown = exercise.breakdown
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = GoogleGreenSoft,
                    border = BorderStroke(1.dp, GoogleGreenBorder),
                    shadowElevation = 0.dp
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                modifier = Modifier.size(40.dp),
                                shape = RoundedCornerShape(12.dp),
                                color = SuccessGreen,
                                shadowElevation = 0.dp
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Outlined.MenuBook,
                                        contentDescription = null,
                                        tint = CardWhite,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Bedah Rumus Grammar & Pemula",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = SuccessGreen
                                )
                                Text(
                                    text = "Pola: ${theme?.grammarFocus ?: "Percakapan"} (${theme?.let { "Tema ${it.id} • ${it.title}" }.orEmpty()})",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SuccessGreen.copy(alpha = 0.85f)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = onOpenTutor,
                                shape = RoundedCornerShape(10.dp),
                                elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BrandBlue,
                                    contentColor = CardWhite
                                ),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("breakdown_tutor_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ChatBubbleOutline,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Tanya Tutor", maxLines = 1)
                            }
                        }

                        if (breakdown != null) {
                            Spacer(modifier = Modifier.height(14.dp))

                            // Section A: Formula + Bilingual Mapping
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = CardWhite,
                                border = BorderStroke(1.dp, GoogleGreenBorder),
                                shadowElevation = 0.dp
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "A. RUMUS POLA KALIMAT & PEMETAAN KATA",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = SuccessGreen
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(10.dp),
                                        color = GoogleGreenSoft,
                                        shadowElevation = 0.dp
                                    ) {
                                        Text(
                                            text = breakdown.formula,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = InkBlack,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    breakdown.mappings.forEachIndexed { idx, mapItem ->
                                        Column {
                                            Text(
                                                text = mapItem.english,
                                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                                                color = InkBlack
                                            )
                                            Text(
                                                text = mapItem.indonesian,
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MutedBlack
                                            )
                                        }
                                        if (idx < breakdown.mappings.lastIndex) {
                                            Spacer(modifier = Modifier.height(10.dp))
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Section B: Why these words are used
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = CardWhite,
                                border = BorderStroke(1.dp, BrandBlueBorder),
                                shadowElevation = 0.dp
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "B. MENGAPA MENGGUNAKAN KATA-KATA TERSEBUT?",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = BrandBlue
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    breakdown.reasons.forEach { reason ->
                                        Text(
                                            text = "• $reason",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = InkBlack,
                                            modifier = Modifier.padding(vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Section C: Quick Memorization Tip
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = GoogleYellowSoft,
                                border = BorderStroke(1.dp, GoogleYellowBorder),
                                shadowElevation = 0.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Lightbulb,
                                        contentDescription = null,
                                        tint = BrandAmber,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "C. Tips Hafalan Cepat: ${breakdown.quickTip}",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                        color = BrandAmber
                                    )
                                }
                            }
                        }

                        if (exercise.isIdiom) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = GoogleYellowSoft,
                                border = BorderStroke(1.dp, GoogleYellowBorder),
                                shadowElevation = 0.dp
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Outlined.Lightbulb,
                                            contentDescription = null,
                                            tint = BrandAmber,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "PENJELASAN IDIOM",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = BrandAmber
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "\"${exercise.keyPhrase}\" — ${exercise.keyPhraseMeaning}",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = InkBlack
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = exercise.idiomExplanation?.takeIf { it.isNotBlank() }
                                            ?: exercise.grammarNote,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = InkBlack
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        val isLastInRound = turnNumber >= totalInTheme
                        Button(
                            onClick = onNextExercise,
                            shape = RoundedCornerShape(12.dp),
                            elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SuccessGreen,
                                contentColor = CardWhite
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("next_exercise_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isLastInRound) {
                                    "TEMA BARU (+${feedback.earnedXp} XP)"
                                } else {
                                    "LANJUT SOAL (+${feedback.earnedXp} XP)"
                                },
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SlowSpeedPill(
    isSlow: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(999.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Tactile2DSurface(
            shape = shape,
            faceBrush = Brush.verticalGradient(
                colors = if (isSlow) {
                    listOf(Color(0xFFD97706), BrandAmber)
                } else {
                    listOf(Color(0xFFFFFFFF), BrandAmberContainer)
                }
            ),
            lipColor = if (isSlow) Color(0xFF7C3F00) else Color(0xFFE5B53A),
            borderColor = if (isSlow) BrandAmber else BrandAmberBorder,
            lipDepth = 2.dp,
            highlightAlpha = if (isSlow) 0.28f else 0.6f,
            isPressed = isPressed
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LivelyIconSymbol(
                    imageVector = Icons.Outlined.SlowMotionVideo,
                    contentDescription = "Mode lambat 0.65x",
                    tint = if (isSlow) CardWhite else BrandAmber,
                    shadowColor = if (isSlow) Color.Black.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.85f),
                    size = 13.dp
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                    text = "0.65x",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isSlow) CardWhite else BrandAmber
                )
            }
        }
    }
}

@Composable
private fun WordBlockChip2D(
    text: String,
    isSelectedInAnswer: Boolean,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(10.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Tactile2DSurface(
            shape = shape,
            faceBrush = Brush.verticalGradient(
                colors = if (isSelectedInAnswer) {
                    listOf(Color(0xFFFFFFFF), Color(0xFFEFF5FF))
                } else {
                    listOf(Color(0xFFFFFFFF), Color(0xFFF3F4F6))
                }
            ),
            lipColor = if (isSelectedInAnswer) Color(0xFF8AB4F8) else Color(0xFFCBD5E1),
            borderColor = if (isSelectedInAnswer) BrandBlue else HairlineBorder,
            borderWidth = if (isSelectedInAnswer) 1.5.dp else 1.dp,
            lipDepth = 2.5.dp,
            highlightAlpha = 0.65f,
            isPressed = isPressed
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = if (isSelectedInAnswer) BrandBlueDark else InkBlack,
                modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp)
            )
        }
    }
}

@Composable
private fun LinkedSpeechChip(
    label: String,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(8.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Tactile2DSurface(
            shape = shape,
            faceBrush = Brush.verticalGradient(
                colors = listOf(Color(0xFFFFFBEB), GoogleYellowSoft, Color(0xFFFDE68A))
            ),
            lipColor = Color(0xFFE5B53A),
            borderColor = GoogleYellowBorder,
            lipDepth = 2.dp,
            highlightAlpha = 0.6f,
            isPressed = isPressed
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "‿",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = BrandAmber
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandAmber
                )
            }
        }
    }
}
