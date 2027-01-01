package com.example.ui.components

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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ChatMessage
import com.example.data.ExerciseItem
import com.example.data.LessonTheme
import com.example.ui.theme.BrandAmber
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueBorder
import com.example.ui.theme.BrandBlueContainer
import com.example.ui.theme.BrandBlueDark
import com.example.ui.theme.CardWhite
import com.example.ui.theme.ErrorContainer
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GoogleBlue
import com.example.ui.theme.GoogleBlueBorder
import com.example.ui.theme.GoogleBlueSoft
import com.example.ui.theme.GoogleGreen
import com.example.ui.theme.GoogleGreenBorder
import com.example.ui.theme.GoogleGreenDark
import com.example.ui.theme.GoogleGreenSoft
import com.example.ui.theme.GoogleRed
import com.example.ui.theme.GoogleRedBorder
import com.example.ui.theme.GoogleRedSoft
import com.example.ui.theme.GoogleYellow
import com.example.ui.theme.GoogleYellowDark
import com.example.ui.theme.GoogleYellowSoft
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MutedBlack
import com.example.ui.theme.PrimaryBlack
import com.example.ui.theme.SoftGrayBorder
import com.example.ui.theme.SubtleFill

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TutorSheet(
    theme: LessonTheme?,
    exercise: ExerciseItem?,
    messages: List<ChatMessage>,
    isSending: Boolean,
    errorMessage: String?,
    isConfigured: Boolean,
    showDeleteDialog: Boolean,
    onDismiss: () -> Unit,
    onSendMessage: (String) -> Unit,
    onSpeakAnswer: () -> Unit,
    onRequestDeleteChat: () -> Unit,
    onDismissDeleteDialog: () -> Unit,
    onConfirmDeleteChat: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var inputText by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, isSending) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = CardWhite,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 460.dp, max = 740.dp)
                .navigationBarsPadding()
                .imePadding()
        ) {
            // Signature 4-color Google top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
            ) {
                Box(modifier = Modifier.weight(1f).height(4.dp).background(GoogleBlue))
                Box(modifier = Modifier.weight(1f).height(4.dp).background(GoogleRed))
                Box(modifier = Modifier.weight(1f).height(4.dp).background(GoogleYellow))
                Box(modifier = Modifier.weight(1f).height(4.dp).background(GoogleGreen))
            }

            // Header: Tanya Tutor (NO "AI") + Delete Conversation button + Close
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Tactile2DIconBadge(
                    size = 40.dp,
                    shape = RoundedCornerShape(12.dp),
                    topColor = Color(0xFF5698F8),
                    bottomColor = BrandBlue,
                    lipColor = Color(0xFF124A9E),
                    borderColor = Color(0xFF1557B0),
                    icon = Icons.Outlined.ChatBubbleOutline,
                    iconTint = CardWhite,
                    iconShadowColor = Color.Black.copy(alpha = 0.2f),
                    contentDescription = null,
                    iconSize = 20.dp,
                    lipDepth = 2.5.dp,
                    highlightAlpha = 0.36f
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Tanya Tutor",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkBlack
                    )
                    if (theme != null) {
                        Text(
                            text = "${theme.title} · ${theme.grammarFocus}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MutedBlack
                        )
                    }
                }

                val headerDeleteInteraction = remember { MutableInteractionSource() }
                val headerDeletePressed by headerDeleteInteraction.collectIsPressedAsState()
                val hasMessages = messages.isNotEmpty()
                IconButton(
                    onClick = onRequestDeleteChat,
                    enabled = hasMessages,
                    interactionSource = headerDeleteInteraction,
                    modifier = Modifier.testTag("delete_conversation_header_button")
                ) {
                    Tactile2DIconBadge(
                        size = 36.dp,
                        shape = CircleShape,
                        topColor = Color(0xFFFFFFFF),
                        bottomColor = if (hasMessages) Color(0xFFFAD2CF) else SubtleFill,
                        lipColor = if (hasMessages) Color(0xFFEC9B94) else Color(0xFFCBD5E1),
                        borderColor = if (hasMessages) GoogleRedBorder else SoftGrayBorder,
                        icon = Icons.Outlined.DeleteOutline,
                        iconTint = if (hasMessages) ErrorRed else MutedBlack.copy(alpha = 0.55f),
                        iconShadowColor = Color.White.copy(alpha = 0.9f),
                        contentDescription = stringResource(R.string.tutor_delete_desc),
                        iconSize = 18.dp,
                        lipDepth = 2.dp,
                        highlightAlpha = 0.65f,
                        isPressed = headerDeletePressed && hasMessages
                    )
                }

                val closeInteraction = remember { MutableInteractionSource() }
                val closePressed by closeInteraction.collectIsPressedAsState()
                IconButton(
                    onClick = onDismiss,
                    interactionSource = closeInteraction,
                    modifier = Modifier.testTag("close_tutor_button")
                ) {
                    Tactile2DIconBadge(
                        size = 36.dp,
                        shape = CircleShape,
                        topColor = Color(0xFFFFFFFF),
                        bottomColor = Color(0xFFDFE3E8),
                        lipColor = Color(0xFFB3BCC7),
                        borderColor = Color(0xFFCBD5E1),
                        icon = Icons.Outlined.Close,
                        iconTint = InkBlack,
                        iconShadowColor = Color.White.copy(alpha = 0.9f),
                        contentDescription = stringResource(R.string.close),
                        iconSize = 18.dp,
                        lipDepth = 2.dp,
                        highlightAlpha = 0.7f,
                        isPressed = closePressed
                    )
                }
            }

            // Active Exercise Context Card (exact SS 7!)
            if (exercise != null) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = BrandBlueContainer,
                    border = BorderStroke(1.dp, BrandBlueBorder),
                    shadowElevation = 0.dp
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "KALIMAT SOAL AKTIF",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = BrandBlueDark
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = exercise.indonesianPrompt,
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                            color = InkBlack
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 2x2 Quick Action Chips with vibrant Google palette + 2D shadow & light
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                QuickTutorChip(
                    label = "Jelaskan Grammar",
                    icon = Icons.Outlined.MenuBook,
                    midTint = GoogleBlueSoft,
                    bottomTint = Color(0xFFD2E3FC),
                    lipColor = Color(0xFF93B8F2),
                    borderColor = GoogleBlueBorder,
                    iconTint = BrandBlue,
                    enabled = !isSending,
                    onClick = { onSendMessage("Jelaskan grammar kalimat soal aktif secara ringkas.") }
                )
                QuickTutorChip(
                    label = "Contoh Variasi",
                    icon = Icons.Outlined.ChatBubbleOutline,
                    midTint = GoogleGreenSoft,
                    bottomTint = Color(0xFFCEEAD6),
                    lipColor = Color(0xFF8CCBA0),
                    borderColor = GoogleGreenBorder,
                    iconTint = GoogleGreenDark,
                    enabled = !isSending,
                    onClick = { onSendMessage("Beri 3 contoh variasi kalimat percakapan serupa.") }
                )
                QuickTutorChip(
                    label = "Tips Native",
                    icon = Icons.Outlined.Mic,
                    midTint = GoogleYellowSoft,
                    bottomTint = Color(0xFFFCE8B2),
                    lipColor = Color(0xFFE0A422),
                    borderColor = GoogleYellowDark,
                    iconTint = BrandAmber,
                    enabled = !isSending,
                    onClick = { onSendMessage("Beri tips pengucapan natural dan sambung suara seperti native speaker.") }
                )
                QuickTutorChip(
                    label = "Koreksi Jawaban Saya",
                    icon = Icons.Outlined.CheckCircle,
                    midTint = GoogleRedSoft,
                    bottomTint = Color(0xFFFAD2CF),
                    lipColor = Color(0xFFEC9B94),
                    borderColor = GoogleRedBorder,
                    iconTint = ErrorRed,
                    enabled = !isSending,
                    onClick = { onSendMessage("Koreksi dan jelaskan bagian yang sering salah dari kalimat ini.") }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Free Question Input Row (exact SS 7!)
            Text(
                text = "TULIS PERTANYAAN BEBAS",
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = MutedBlack,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("tutor_message_input"),
                    placeholder = {
                        Text(
                            text = "Contoh: Bedanya 'wake up' dan 'get up'",
                            color = MutedBlack,
                            maxLines = 1
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BrandBlue,
                        unfocusedBorderColor = HairlineBorder,
                        focusedTextColor = InkBlack,
                        unfocusedTextColor = InkBlack,
                        cursorColor = BrandBlue
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                val canSend = inputText.isNotBlank() && !isSending
                val sendInteraction = remember { MutableInteractionSource() }
                val sendPressed by sendInteraction.collectIsPressedAsState()
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(
                            enabled = canSend,
                            interactionSource = sendInteraction,
                            indication = null,
                            onClick = {
                                val toSend = inputText.trim()
                                if (toSend.isNotBlank()) {
                                    inputText = ""
                                    onSendMessage(toSend)
                                }
                            }
                        )
                        .testTag("tutor_send_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Tactile2DSurface(
                        shape = RoundedCornerShape(12.dp),
                        faceBrush = Brush.verticalGradient(
                            colors = if (canSend) {
                                listOf(Color(0xFF5698F8), BrandBlue)
                            } else {
                                listOf(Color(0xFFF3F4F6), Color(0xFFE5E7EB))
                            }
                        ),
                        lipColor = if (canSend) Color(0xFF124A9E) else Color(0xFFCBD5E1),
                        borderColor = if (canSend) Color(0xFF1557B0) else SoftGrayBorder,
                        lipDepth = 3.dp,
                        highlightAlpha = if (canSend) 0.36f else 0.55f,
                        isPressed = sendPressed && canSend
                    ) {
                        Row(
                            modifier = Modifier
                                .height(50.dp)
                                .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            LivelyIconSymbol(
                                imageVector = Icons.AutoMirrored.Rounded.Send,
                                contentDescription = null,
                                tint = if (canSend) CardWhite else MutedBlack,
                                shadowColor = if (canSend) Color.Black.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.85f),
                                size = 17.dp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Kirim",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = if (canSend) CardWhite else MutedBlack
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Prominent Conversation History header with explicit Hapus Percakapan 2D button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (messages.isEmpty()) {
                        "RIWAYAT PERCAKAPAN"
                    } else {
                        "RIWAYAT PERCAKAPAN (${messages.size})"
                    },
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MutedBlack
                )

                val canDelete = messages.isNotEmpty()
                val deleteInteraction = remember { MutableInteractionSource() }
                val deletePressed by deleteInteraction.collectIsPressedAsState()
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(
                            enabled = canDelete,
                            interactionSource = deleteInteraction,
                            indication = null,
                            onClick = onRequestDeleteChat
                        )
                        .testTag("delete_conversation_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Tactile2DSurface(
                        shape = RoundedCornerShape(10.dp),
                        faceBrush = Brush.verticalGradient(
                            colors = if (canDelete) {
                                listOf(Color(0xFFFFFFFF), GoogleRedSoft, Color(0xFFFAD2CF))
                            } else {
                                listOf(Color(0xFFFFFFFF), SubtleFill)
                            }
                        ),
                        lipColor = if (canDelete) Color(0xFFEC9B94) else Color(0xFFCBD5E1),
                        borderColor = if (canDelete) GoogleRedBorder else SoftGrayBorder,
                        lipDepth = 2.dp,
                        highlightAlpha = 0.65f,
                        isPressed = deletePressed && canDelete
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            LivelyIconSymbol(
                                imageVector = Icons.Outlined.DeleteOutline,
                                contentDescription = null,
                                tint = if (canDelete) ErrorRed else MutedBlack.copy(alpha = 0.6f),
                                shadowColor = Color.White.copy(alpha = 0.9f),
                                size = 15.dp
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "Hapus Percakapan",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (canDelete) ErrorRed else MutedBlack.copy(alpha = 0.6f),
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Conversation Box
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                if (messages.isEmpty()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = SubtleFill.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, SoftGrayBorder),
                        shadowElevation = 0.dp
                    ) {
                        Text(
                            text = "Pilih tombol cepat di atas atau ketik pertanyaanmu untuk berdiskusi dengan Tutor.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = PrimaryBlack,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(messages, key = { it.id }) { msg ->
                            TutorMessageBubble(
                                message = msg,
                                onOpenSettings = onOpenSettings
                            )
                        }
                        if (isSending) {
                            item {
                                Row(
                                    modifier = Modifier.padding(vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp,
                                        color = BrandBlue
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Tutor sedang menyusun penjelasan…",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MutedBlack
                                    )
                                }
                            }
                        }
                        item { Spacer(modifier = Modifier.height(6.dp)) }
                    }
                }
            }

            if (errorMessage != null) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = ErrorContainer,
                    border = BorderStroke(1.dp, ErrorRed),
                    shadowElevation = 0.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ErrorOutline,
                            contentDescription = null,
                            tint = ErrorRed,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = errorMessage,
                            style = MaterialTheme.typography.bodyMedium,
                            color = ErrorRed
                        )
                    }
                }
            }

            HorizontalDivider(color = SoftGrayBorder)

            // Bottom sticky row with Google palette 2D tactile buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val listenInteraction = remember { MutableInteractionSource() }
                val listenPressed by listenInteraction.collectIsPressedAsState()
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(
                            interactionSource = listenInteraction,
                            indication = null,
                            onClick = onSpeakAnswer
                        )
                        .testTag("tutor_listen_answer_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Tactile2DSurface(
                        shape = RoundedCornerShape(12.dp),
                        faceBrush = Brush.verticalGradient(
                            colors = listOf(Color(0xFFFFFFFF), GoogleGreenSoft, Color(0xFFCEEAD6))
                        ),
                        lipColor = Color(0xFF8CCBA0),
                        borderColor = GoogleGreenBorder,
                        lipDepth = 2.5.dp,
                        highlightAlpha = 0.65f,
                        isPressed = listenPressed,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .padding(horizontal = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            LivelyIconSymbol(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                tint = GoogleGreenDark,
                                shadowColor = Color.White.copy(alpha = 0.9f),
                                size = 18.dp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Dengar Jawaban",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = GoogleGreenDark,
                                maxLines = 1
                            )
                        }
                    }
                }

                val settingsInteraction = remember { MutableInteractionSource() }
                val settingsPressed by settingsInteraction.collectIsPressedAsState()
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(
                            interactionSource = settingsInteraction,
                            indication = null,
                            onClick = onOpenSettings
                        )
                        .testTag("tutor_open_settings_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Tactile2DSurface(
                        shape = RoundedCornerShape(12.dp),
                        faceBrush = Brush.verticalGradient(
                            colors = listOf(Color(0xFFFFFFFF), GoogleBlueSoft, Color(0xFFD2E3FC))
                        ),
                        lipColor = Color(0xFF93B8F2),
                        borderColor = GoogleBlueBorder,
                        lipDepth = 2.5.dp,
                        highlightAlpha = 0.65f,
                        isPressed = settingsPressed
                    ) {
                        Row(
                            modifier = Modifier
                                .height(46.dp)
                                .padding(horizontal = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            LivelyIconSymbol(
                                imageVector = Icons.Outlined.Settings,
                                contentDescription = null,
                                tint = BrandBlueDark,
                                shadowColor = Color.White.copy(alpha = 0.9f),
                                size = 18.dp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Atur Provider",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = BrandBlueDark,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = onDismissDeleteDialog,
            containerColor = CardWhite,
            title = {
                Text(
                    text = stringResource(R.string.tutor_delete_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = InkBlack
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.tutor_delete_message),
                    style = MaterialTheme.typography.bodyMedium,
                    color = PrimaryBlack
                )
            },
            confirmButton = {
                Button(
                    onClick = onConfirmDeleteChat,
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ErrorRed,
                        contentColor = CardWhite
                    ),
                    modifier = Modifier.testTag("confirm_delete_chat_button")
                ) {
                    Text(stringResource(R.string.delete))
                }
            },
            dismissButton = {
                TextButton(onClick = onDismissDeleteDialog) {
                    Text(stringResource(R.string.cancel), color = InkBlack)
                }
            }
        )
    }
}

@Composable
private fun QuickTutorChip(
    label: String,
    icon: ImageVector,
    midTint: Color,
    bottomTint: Color,
    lipColor: Color,
    borderColor: Color,
    iconTint: Color,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clip(shape)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Tactile2DSurface(
            shape = shape,
            faceBrush = Brush.verticalGradient(
                colors = if (enabled) {
                    listOf(Color(0xFFFFFFFF), midTint, bottomTint)
                } else {
                    listOf(Color(0xFFFFFFFF), SubtleFill)
                }
            ),
            lipColor = if (enabled) lipColor else Color(0xFFCBD5E1),
            borderColor = if (enabled) borderColor else SoftGrayBorder,
            lipDepth = 2.5.dp,
            highlightAlpha = 0.65f,
            isPressed = isPressed && enabled
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LivelyIconSymbol(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (enabled) iconTint else MutedBlack,
                    shadowColor = Color.White.copy(alpha = 0.9f),
                    size = 16.dp
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (enabled) InkBlack else MutedBlack
                )
            }
        }
    }
}

@Composable
private fun TutorMessageBubble(
    message: ChatMessage,
    onOpenSettings: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 300.dp),
            shape = RoundedCornerShape(
                topStart = 14.dp,
                topEnd = 14.dp,
                bottomStart = if (message.isUser) 14.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 14.dp
            ),
            color = if (message.isUser) BrandBlue else SubtleFill,
            border = if (message.isUser) null else BorderStroke(1.dp, SoftGrayBorder),
            shadowElevation = 0.dp
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (message.isUser) CardWhite else InkBlack
                )
                if (message.isNotice) {
                    Spacer(modifier = Modifier.height(6.dp))
                    TextButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.padding(0.dp)
                    ) {
                        Text(
                            text = "Atur Provider →",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = BrandBlue
                        )
                    }
                }
            }
        }
    }
}
