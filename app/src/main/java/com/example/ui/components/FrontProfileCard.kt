package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.LibraryAdd
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.LessonTheme
import com.example.data.SpeakerVoice
import com.example.ui.theme.CardWhite
import com.example.ui.theme.GeminiAccentBorder
import com.example.ui.theme.GeminiAccentSoft
import com.example.ui.theme.GoogleBlue
import com.example.ui.theme.GoogleBlueBorder
import com.example.ui.theme.GoogleBlueSoft
import com.example.ui.theme.GoogleGreen
import com.example.ui.theme.GoogleGreenBorder
import com.example.ui.theme.GoogleGreenSoft
import com.example.ui.theme.GoogleRed
import com.example.ui.theme.GoogleRedBorder
import com.example.ui.theme.GoogleRedSoft
import com.example.ui.theme.GoogleYellow
import com.example.ui.theme.GoogleYellowBorder
import com.example.ui.theme.GoogleYellowDark
import com.example.ui.theme.GoogleYellowSoft
import com.example.ui.theme.SoftGrayBorder
import com.example.ui.theme.SubtleFill

private val ProfileTitleGray = Color(0xFF475569)
private val ProfileBodyGray = Color(0xFF5A687A)
private val ProfileMutedGray = Color(0xFF64748B)
private val MonotoneIconGray = Color(0xFF475569)

private val GoogleBookPaletteColors = listOf(
    GoogleBlue,
    GoogleRed,
    GoogleYellowDark,
    GoogleGreen
)

private val NeutralButtonTop = Color(0xFFFFFFFF)
private val NeutralButtonBottom = Color(0xFFDFE3E8)
private val NeutralButtonLip = Color(0xFFB3BCC7)
private val NeutralButtonBorder = Color(0xFFCBD5E1)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FrontProfileCard(
    theme: LessonTheme?,
    roundNumber: Int,
    activeTenseLabel: String,
    progressCount: Int,
    totalCount: Int,
    totalCompleted: Int,
    xp: Int,
    speaker: SpeakerVoice?,
    isIdiomQuestion: Boolean,
    isPassiveQuestion: Boolean,
    isConnected: Boolean,
    isGenerating: Boolean,
    onOpenSettings: () -> Unit,
    onResetSession: () -> Unit,
    onOpenThemes: () -> Unit,
    onOpenSpeakers: () -> Unit,
    onGenerateNewExercise: () -> Unit,
    onOpenTutor: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progressFraction = if (totalCount > 0) {
        (progressCount.toFloat() / totalCount.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }
    val animatedProgress by animateFloatAsState(
        targetValue = progressFraction,
        animationSpec = tween(durationMillis = 360),
        label = "session_progress"
    )

    val googleGradient = Brush.horizontalGradient(
        colors = listOf(GoogleBlue, GoogleGreen, GoogleYellow, GoogleRed)
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = CardWhite,
        border = BorderStroke(1.dp, SoftGrayBorder),
        shadowElevation = 0.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Crisp flat 2D Google 4-color top bar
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

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Identity header: flat 2D Google-gradient book logo, gray text, 2D monotone gradient buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val appNameDesc = stringResource(R.string.app_name)
                    Tactile2DSurface(
                        shape = RoundedCornerShape(12.dp),
                        faceBrush = Brush.verticalGradient(
                            colors = listOf(Color(0xFFFFFFFF), Color(0xFFF8FAFC))
                        ),
                        lipColor = Color(0xFFCBD5E1),
                        borderColor = SoftGrayBorder,
                        lipDepth = 2.5.dp,
                        highlightAlpha = 0.7f,
                        modifier = Modifier.semantics {
                            contentDescription = appNameDesc
                            role = Role.Image
                        }
                    ) {
                        Box(
                            modifier = Modifier.size(44.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            GooglePaletteBookLogo(modifier = Modifier.size(27.dp))
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.titleLarge,
                            color = ProfileTitleGray,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = stringResource(R.string.profile_subtitle),
                            style = MaterialTheme.typography.labelMedium,
                            color = ProfileMutedGray,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    val settingsInteraction = remember { MutableInteractionSource() }
                    val settingsPressed by settingsInteraction.collectIsPressedAsState()
                    IconButton(
                        onClick = onOpenSettings,
                        interactionSource = settingsInteraction,
                        modifier = Modifier.testTag("settings_button")
                    ) {
                        Tactile2DIconBadge(
                            size = 38.dp,
                            shape = CircleShape,
                            topColor = NeutralButtonTop,
                            bottomColor = NeutralButtonBottom,
                            lipColor = NeutralButtonLip,
                            borderColor = NeutralButtonBorder,
                            icon = Icons.Outlined.Settings,
                            iconTint = MonotoneIconGray,
                            iconShadowColor = Color.White.copy(alpha = 0.9f),
                            contentDescription = stringResource(R.string.action_settings),
                            iconSize = 19.dp,
                            lipDepth = 2.5.dp,
                            highlightAlpha = 0.7f,
                            isPressed = settingsPressed
                        )
                    }

                    val resetInteraction = remember { MutableInteractionSource() }
                    val resetPressed by resetInteraction.collectIsPressedAsState()
                    IconButton(
                        onClick = onResetSession,
                        interactionSource = resetInteraction,
                        modifier = Modifier.testTag("reset_session_button")
                    ) {
                        Tactile2DIconBadge(
                            size = 38.dp,
                            shape = CircleShape,
                            topColor = NeutralButtonTop,
                            bottomColor = NeutralButtonBottom,
                            lipColor = NeutralButtonLip,
                            borderColor = NeutralButtonBorder,
                            icon = Icons.Outlined.Refresh,
                            iconTint = MonotoneIconGray,
                            iconShadowColor = Color.White.copy(alpha = 0.9f),
                            contentDescription = stringResource(R.string.action_reset_session),
                            iconSize = 19.dp,
                            lipDepth = 2.5.dp,
                            highlightAlpha = 0.7f,
                            isPressed = resetPressed
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Progress labels + XP chip
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.profile_progress_label, progressCount, totalCount),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = ProfileTitleGray
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = stringResource(R.string.profile_total_done, totalCompleted),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Medium),
                            color = ProfileMutedGray
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Tactile2DSurface(
                            shape = RoundedCornerShape(999.dp),
                            faceBrush = Brush.verticalGradient(
                                colors = listOf(Color(0xFFFFFFFF), GoogleYellowSoft, Color(0xFFFDE68A))
                            ),
                            lipColor = Color(0xFFE5B53A),
                            borderColor = GoogleYellowBorder,
                            lipDepth = 2.dp,
                            highlightAlpha = 0.6f
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                LivelyIconSymbol(
                                    imageVector = Icons.Outlined.Bolt,
                                    contentDescription = null,
                                    tint = Color(0xFFB45309),
                                    shadowColor = Color.White.copy(alpha = 0.85f),
                                    size = 14.dp
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Text(
                                    text = stringResource(R.string.profile_xp_label, xp),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = ProfileTitleGray
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Google gradient progress bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(SubtleFill)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedProgress)
                            .height(7.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(googleGradient)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Flat 2D chips matching screenshot layout without any "AI" / "Gemini" labels
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    GradientPalettePill(
                        text = if (theme != null) "Set #$roundNumber · ${theme.title}" else "Pilih Tema",
                        icon = Icons.Outlined.AutoStories,
                        topTint = Color(0xFFFFFFFF),
                        midTint = GoogleBlueSoft,
                        bottomTint = Color(0xFFD2E3FC),
                        lipColor = Color(0xFF93B8F2),
                        borderColor = GoogleBlueBorder,
                        onClick = onOpenThemes,
                        modifier = Modifier.testTag("theme_selector_chip")
                    )

                    if (theme != null) {
                        GradientInfoPill(
                            text = activeTenseLabel,
                            midTint = GoogleGreenSoft,
                            bottomTint = Color(0xFFCEEAD6),
                            lipColor = Color(0xFF8CCBA0),
                            borderColor = GoogleGreenBorder
                        )
                    }

                    if (isPassiveQuestion) {
                        GradientInfoPill(
                            text = "Kalimat Pasif",
                            midTint = GeminiAccentSoft,
                            bottomTint = Color(0xFFDCE6FD),
                            lipColor = Color(0xFFA6BCF4),
                            borderColor = GeminiAccentBorder
                        )
                    }

                    if (isIdiomQuestion) {
                        GradientPalettePill(
                            text = "Idiom Percakapan",
                            icon = Icons.Outlined.Lightbulb,
                            topTint = Color(0xFFFFFFFF),
                            midTint = GoogleRedSoft,
                            bottomTint = Color(0xFFFAD2CF),
                            lipColor = Color(0xFFEC9B94),
                            borderColor = GoogleRedBorder,
                            onClick = onOpenThemes
                        )
                    }

                    GradientPalettePill(
                        text = stringResource(R.string.action_new_question),
                        icon = Icons.Outlined.LibraryAdd,
                        topTint = Color(0xFFFFFFFF),
                        midTint = GeminiAccentSoft,
                        bottomTint = Color(0xFFDCE6FD),
                        lipColor = Color(0xFFA6BCF4),
                        borderColor = GeminiAccentBorder,
                        isLoading = isGenerating,
                        onClick = onGenerateNewExercise,
                        modifier = Modifier.testTag("new_exercise_chip")
                    )

                    GradientPalettePill(
                        text = speaker?.shortChipLabel ?: "Liam · US",
                        icon = Icons.Outlined.GraphicEq,
                        topTint = Color(0xFFFFFFFF),
                        midTint = GoogleBlueSoft,
                        bottomTint = Color(0xFFD2E3FC),
                        lipColor = Color(0xFF93B8F2),
                        borderColor = GoogleBlueBorder,
                        onClick = onOpenSpeakers,
                        modifier = Modifier.testTag("speaker_chip")
                    )

                    GradientPalettePill(
                        text = if (isConnected) {
                            stringResource(R.string.action_mode_ready)
                        } else {
                            stringResource(R.string.action_mode_offline)
                        },
                        icon = if (isConnected) Icons.Outlined.CheckCircle else Icons.Outlined.Tune,
                        topTint = Color(0xFFFFFFFF),
                        midTint = if (isConnected) GoogleGreenSoft else GoogleRedSoft,
                        bottomTint = if (isConnected) Color(0xFFCEEAD6) else Color(0xFFFAD2CF),
                        lipColor = if (isConnected) Color(0xFF8CCBA0) else Color(0xFFEC9B94),
                        borderColor = if (isConnected) GoogleGreenBorder else GoogleRedBorder,
                        onClick = onOpenSettings,
                        modifier = Modifier.testTag("connection_status_chip")
                    )

                    GradientPalettePill(
                        text = "Tanya Tutor",
                        icon = Icons.Outlined.ChatBubbleOutline,
                        topTint = Color(0xFFFFFFFF),
                        midTint = GoogleYellowSoft,
                        bottomTint = Color(0xFFFCE8B2),
                        lipColor = Color(0xFFE0A422),
                        borderColor = GoogleYellowDark,
                        borderWidth = 1.2.dp,
                        emphasized = true,
                        onClick = onOpenTutor,
                        modifier = Modifier.testTag("open_tutor_button")
                    )
                }
            }
        }
    }
}

@Composable
private fun GooglePaletteBookLogo(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val strokeWidth = w * 0.085f

        val gradientBrush = Brush.linearGradient(
            colors = GoogleBookPaletteColors,
            start = Offset(0f, 0f),
            end = Offset(w, h)
        )
        val softFillBrush = Brush.linearGradient(
            colors = GoogleBookPaletteColors.map { it.copy(alpha = 0.14f) },
            start = Offset(0f, 0f),
            end = Offset(w, h)
        )

        val leftPage = Path().apply {
            moveTo(w * 0.50f, h * 0.25f)
            cubicTo(w * 0.36f, h * 0.16f, w * 0.20f, h * 0.17f, w * 0.09f, h * 0.23f)
            lineTo(w * 0.09f, h * 0.77f)
            cubicTo(w * 0.20f, h * 0.71f, w * 0.36f, h * 0.72f, w * 0.50f, h * 0.82f)
            close()
        }

        val rightPage = Path().apply {
            moveTo(w * 0.50f, h * 0.25f)
            cubicTo(w * 0.64f, h * 0.16f, w * 0.80f, h * 0.17f, w * 0.91f, h * 0.23f)
            lineTo(w * 0.91f, h * 0.77f)
            cubicTo(w * 0.80f, h * 0.71f, w * 0.64f, h * 0.72f, w * 0.50f, h * 0.82f)
            close()
        }

        drawPath(path = leftPage, brush = softFillBrush)
        drawPath(path = rightPage, brush = softFillBrush)

        val strokeStyle = Stroke(
            width = strokeWidth,
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )
        drawPath(path = leftPage, brush = gradientBrush, style = strokeStyle)
        drawPath(path = rightPage, brush = gradientBrush, style = strokeStyle)

        // Subtle crisp page lines using the 4 Google palette colors
        val lineStroke = w * 0.06f
        drawLine(
            color = GoogleBlue,
            start = Offset(w * 0.19f, h * 0.40f),
            end = Offset(w * 0.40f, h * 0.41f),
            strokeWidth = lineStroke,
            cap = StrokeCap.Round
        )
        drawLine(
            color = GoogleRed,
            start = Offset(w * 0.19f, h * 0.55f),
            end = Offset(w * 0.37f, h * 0.56f),
            strokeWidth = lineStroke,
            cap = StrokeCap.Round
        )
        drawLine(
            color = GoogleYellowDark,
            start = Offset(w * 0.60f, h * 0.41f),
            end = Offset(w * 0.81f, h * 0.40f),
            strokeWidth = lineStroke,
            cap = StrokeCap.Round
        )
        drawLine(
            color = GoogleGreen,
            start = Offset(w * 0.63f, h * 0.56f),
            end = Offset(w * 0.81f, h * 0.55f),
            strokeWidth = lineStroke,
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun GradientPalettePill(
    text: String,
    icon: ImageVector,
    topTint: Color,
    midTint: Color,
    bottomTint: Color,
    lipColor: Color,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    borderWidth: Dp = 1.dp,
    emphasized: Boolean = false,
    isLoading: Boolean = false
) {
    val pillShape = RoundedCornerShape(10.dp)
    val surfaceBrush = Brush.verticalGradient(
        colors = listOf(topTint, midTint, bottomTint)
    )
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(pillShape)
            .clickable(
                enabled = !isLoading,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Tactile2DSurface(
            shape = pillShape,
            faceBrush = surfaceBrush,
            lipColor = lipColor,
            borderColor = borderColor,
            borderWidth = borderWidth,
            lipDepth = 2.5.dp,
            highlightAlpha = 0.62f,
            isPressed = isPressed
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(14.dp),
                        strokeWidth = 2.dp,
                        color = ProfileBodyGray
                    )
                } else {
                    LivelyIconSymbol(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MonotoneIconGray,
                        shadowColor = Color.White.copy(alpha = 0.9f),
                        size = 15.dp
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = if (emphasized) FontWeight.Bold else FontWeight.SemiBold
                    ),
                    color = if (emphasized) ProfileTitleGray else ProfileBodyGray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun GradientInfoPill(
    text: String,
    midTint: Color,
    bottomTint: Color,
    lipColor: Color,
    borderColor: Color
) {
    val pillShape = RoundedCornerShape(10.dp)
    val surfaceBrush = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFFFFF), midTint, bottomTint)
    )
    Box(
        modifier = Modifier.padding(vertical = 7.dp),
        contentAlignment = Alignment.Center
    ) {
        Tactile2DSurface(
            shape = pillShape,
            faceBrush = surfaceBrush,
            lipColor = lipColor,
            borderColor = borderColor,
            lipDepth = 2.dp,
            highlightAlpha = 0.55f
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = ProfileBodyGray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp)
            )
        }
    }
}
