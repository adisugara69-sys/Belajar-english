package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CefrLevel
import com.example.data.LessonTheme
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueContainer
import com.example.ui.theme.CardWhite
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MutedBlack
import com.example.ui.theme.PrimaryBlack
import com.example.ui.theme.SoftGrayBorder

@Composable
fun ThemePickerDialog(
    themes: List<LessonTheme>,
    selectedThemeId: Int,
    completedIds: Set<String>,
    onSelectTheme: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardWhite,
        title = {
            Text(
                text = "Pilih Tema Percakapan",
                style = MaterialTheme.typography.titleLarge,
                color = InkBlack
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                themes.forEach { theme ->
                    val isSelected = theme.id == selectedThemeId
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onSelectTheme(theme.id) },
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) BrandBlueContainer else CardWhite,
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) BrandBlue else SoftGrayBorder
                        ),
                        shadowElevation = 0.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Tema ${theme.id} · ${theme.title}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = InkBlack
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "5 Tenses Acak · 6 soal (1 idiom & 1 pasif)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MutedBlack
                                )
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Outlined.CheckCircle,
                                    contentDescription = "Tema aktif",
                                    tint = BrandBlue,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup", color = InkBlack, fontWeight = FontWeight.SemiBold)
            }
        }
    )
}

@Composable
fun CefrLevelDialog(
    selectedLevel: CefrLevel,
    onSelectLevel: (CefrLevel) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardWhite,
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                CefrLevel.entries.forEach { level ->
                    val isSelected = level == selectedLevel
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelectLevel(level) }
                            .padding(horizontal = 6.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = level.fullLabel,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            ),
                            color = InkBlack,
                            modifier = Modifier.weight(1f)
                        )
                        RadioButton(
                            selected = isSelected,
                            onClick = { onSelectLevel(level) },
                            colors = RadioButtonDefaults.colors(selectedColor = BrandBlue)
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup", color = InkBlack, fontWeight = FontWeight.SemiBold)
            }
        }
    )
}

@Composable
fun ResetSessionDialog(
    themeTitle: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardWhite,
        title = {
            Text(
                text = "Atur ulang progres tema?",
                style = MaterialTheme.typography.titleLarge,
                color = InkBlack
            )
        },
        text = {
            Text(
                text = "Progres soal untuk tema \"$themeTitle\" akan dimulai kembali dari soal pertama.",
                style = MaterialTheme.typography.bodyMedium,
                color = PrimaryBlack
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrandBlue,
                    contentColor = CardWhite
                )
            ) {
                Text("Atur Ulang")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal", color = InkBlack)
            }
        }
    )
}
