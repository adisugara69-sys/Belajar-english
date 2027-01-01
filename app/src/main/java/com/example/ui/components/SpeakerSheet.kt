package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.LessonRepository
import com.example.data.SpeakerVoice
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueBorder
import com.example.ui.theme.BrandBlueContainer
import com.example.ui.theme.CardWhite
import com.example.ui.theme.GoogleBlue
import com.example.ui.theme.GoogleGreen
import com.example.ui.theme.GoogleRed
import com.example.ui.theme.GoogleYellow
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MutedBlack
import com.example.ui.theme.PrimaryBlack
import com.example.ui.theme.SoftGrayBorder
import com.example.ui.theme.SubtleFill
import com.example.ui.theme.SuccessGreen
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpeakerSheet(
    speakers: List<SpeakerVoice>,
    selectedSpeakerId: String,
    accentFilter: String,
    autoRotate: Boolean,
    speechRate: Float,
    pitchOffset: Float,
    onSelectSpeaker: (String) -> Unit,
    onAccentFilterChange: (String) -> Unit,
    onToggleAutoRotate: () -> Unit,
    onSpeechRateChange: (Float) -> Unit,
    onPitchOffsetChange: (Float) -> Unit,
    onTestSpeaker: (SpeakerVoice) -> Unit,
    onTestSelectedSpeaker: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showAccentMenu by remember { mutableStateOf(false) }

    val filteredSpeakers = remember(speakers, accentFilter) {
        if (accentFilter == "Semua Aksen") speakers else speakers.filter { it.regionCode == accentFilter }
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
                .heightIn(max = 760.dp)
                .navigationBarsPadding()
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

            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 18.dp, end = 10.dp, top = 12.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(36.dp),
                    shape = RoundedCornerShape(10.dp),
                    color = SubtleFill,
                    border = BorderStroke(1.dp, SoftGrayBorder),
                    shadowElevation = 0.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.Mic,
                            contentDescription = null,
                            tint = PrimaryBlack,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Pilih Native Speaker",
                    style = MaterialTheme.typography.titleLarge,
                    color = InkBlack,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onDismiss) {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        shape = CircleShape,
                        color = SubtleFill,
                        border = BorderStroke(1.dp, SoftGrayBorder),
                        shadowElevation = 0.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Outlined.Close,
                                contentDescription = "Tutup",
                                tint = InkBlack,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            // Controls card: Auto-rotate + Speed + Pitch sliders
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(16.dp),
                color = SubtleFill.copy(alpha = 0.65f),
                border = BorderStroke(1.dp, SoftGrayBorder),
                shadowElevation = 0.dp
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onToggleAutoRotate),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Ganti Native Speaker otomatis tiap soal",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkBlack
                            )
                            Text(
                                text = "Latih telinga dengan aksen US, UK, AU, CA, IE, IN, ZA",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedBlack
                            )
                        }
                        Checkbox(
                            checked = autoRotate,
                            onCheckedChange = { onToggleAutoRotate() },
                            colors = CheckboxDefaults.colors(checkedColor = BrandBlue)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = String.format(Locale.US, "Kecepatan: %.2fx", speechRate),
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = InkBlack
                            )
                            Slider(
                                value = speechRate,
                                onValueChange = onSpeechRateChange,
                                valueRange = 0.5f..1.5f,
                                colors = SliderDefaults.colors(
                                    thumbColor = BrandBlue,
                                    activeTrackColor = BrandBlue,
                                    inactiveTrackColor = HairlineBorder
                                )
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            val prefix = if (pitchOffset >= 0f) "+" else ""
                            Text(
                                text = String.format(Locale.US, "Nada (Pitch): %s%.2f", prefix, pitchOffset),
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = InkBlack
                            )
                            Slider(
                                value = pitchOffset,
                                onValueChange = onPitchOffsetChange,
                                valueRange = -0.3f..0.3f,
                                colors = SliderDefaults.colors(
                                    thumbColor = BrandBlue,
                                    activeTrackColor = BrandBlue,
                                    inactiveTrackColor = HairlineBorder
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Count + Accent Filter dropdown row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${filteredSpeakers.size} KARAKTER NATIVE SPEAKER",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MutedBlack
                )
                Box {
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { showAccentMenu = true },
                        shape = RoundedCornerShape(10.dp),
                        color = CardWhite,
                        border = BorderStroke(1.dp, HairlineBorder),
                        shadowElevation = 0.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = accentFilter,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = InkBlack
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Outlined.ArrowDropDown,
                                contentDescription = "Filter aksen",
                                tint = InkBlack,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    DropdownMenu(
                        expanded = showAccentMenu,
                        onDismissRequest = { showAccentMenu = false }
                    ) {
                        LessonRepository.accentFilterOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    onAccentFilterChange(option)
                                    showAccentMenu = false
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 12 Speaker Characters List
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredSpeakers, key = { it.id }) { speaker ->
                    val isSelected = speaker.id == selectedSpeakerId
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onSelectSpeaker(speaker.id) },
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) BrandBlueContainer else CardWhite,
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) BrandBlue else SoftGrayBorder
                        ),
                        shadowElevation = 0.dp
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = if (isSelected) CardWhite else SubtleFill,
                                        border = BorderStroke(1.dp, if (isSelected) BrandBlueBorder else SoftGrayBorder),
                                        shadowElevation = 0.dp
                                    ) {
                                        Text(
                                            text = speaker.regionCode,
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = if (isSelected) BrandBlue else PrimaryBlack,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = speaker.name,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = InkBlack
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = if (isSelected) CardWhite else SubtleFill,
                                    shadowElevation = 0.dp
                                ) {
                                    Text(
                                        text = speaker.genderBadge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MutedBlack,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = speaker.styleLabel,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = BrandBlue
                            )
                            Text(
                                text = speaker.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MutedBlack
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(999.dp),
                                    color = SubtleFill,
                                    shadowElevation = 0.dp
                                ) {
                                    Text(
                                        text = "Lokal TTS",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MutedBlack,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Button(
                                    onClick = { onTestSpeaker(speaker) },
                                    shape = RoundedCornerShape(10.dp),
                                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = SuccessGreen,
                                        contentColor = CardWhite
                                    ),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .height(38.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Uji", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(8.dp)) }
            }

            HorizontalDivider(color = SoftGrayBorder)

            // Bottom sticky footer
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onTestSelectedSpeaker,
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandBlue,
                        contentColor = CardWhite
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("test_selected_speaker_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Uji Native Speaker")
                }

                Button(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SuccessGreen,
                        contentColor = CardWhite
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("speaker_done_button")
                ) {
                    Text("Selesai")
                }
            }
        }
    }
}
