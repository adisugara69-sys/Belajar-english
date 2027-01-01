package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowDropDown
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Key
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AiServiceClient
import com.example.data.ApiProvider
import com.example.data.ApiSettings
import com.example.data.CefrLevel
import com.example.ui.theme.BrandBlue
import com.example.ui.theme.BrandBlueBorder
import com.example.ui.theme.BrandBlueContainer
import com.example.ui.theme.CardWhite
import com.example.ui.theme.ErrorContainer
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GoogleBlue
import com.example.ui.theme.GoogleGreen
import com.example.ui.theme.GoogleRed
import com.example.ui.theme.GoogleRedBorder
import com.example.ui.theme.GoogleRedSoft
import com.example.ui.theme.GoogleYellow
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.MutedBlack
import com.example.ui.theme.PrimaryBlack
import com.example.ui.theme.SoftGrayBorder
import com.example.ui.theme.SubtleFill
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SettingsSheet(
    currentSettings: ApiSettings,
    onlineModels: List<String>,
    isFetchingModels: Boolean,
    fetchModelsStatus: String?,
    fetchModelsIsError: Boolean,
    isTestingConnection: Boolean,
    connectionTestStatus: String?,
    connectionTestIsError: Boolean,
    showCefrDialog: Boolean,
    onOpenCefrDialog: () -> Unit,
    onDismissCefrDialog: () -> Unit,
    onDismiss: () -> Unit,
    onSave: (ApiSettings) -> Unit,
    onClearKey: (ApiSettings) -> ApiSettings,
    onFetchModels: (ApiSettings) -> Unit,
    onTestConnection: (ApiSettings) -> Unit,
    onProviderSwitched: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var draft by remember(currentSettings) { mutableStateOf(currentSettings) }
    var showApiKey by remember { mutableStateOf(false) }

    val isGemini = draft.provider == ApiProvider.GEMINI
    val isCustom = draft.provider == ApiProvider.CUSTOM
    val suggestedModels = remember(isGemini, onlineModels) {
        if (isGemini) {
            (onlineModels + ApiSettings.RECOMMENDED_GEMINI_MODELS).distinct()
        } else {
            onlineModels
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
                .heightIn(max = 760.dp)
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
                            imageVector = Icons.Outlined.Key,
                            contentDescription = null,
                            tint = PrimaryBlack,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "API Key & Provider",
                    style = MaterialTheme.typography.titleLarge,
                    color = InkBlack,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onDismiss) {
                    Surface(
                        modifier = Modifier.size(34.dp),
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

            // Scrollable Content
            Column(
                modifier = Modifier
                    .weight(1f, fill = false)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "PILIH PROVIDER",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MutedBlack
                )
                Spacer(modifier = Modifier.height(8.dp))

                // 3-Card Provider Switcher (exact SS 5!)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ApiProvider.entries.forEach { provider ->
                        val selected = draft.provider == provider
                        val borderColor = when {
                            !selected -> SoftGrayBorder
                            provider == ApiProvider.CUSTOM -> GoogleRed
                            provider == ApiProvider.GEMINI -> BrandBlue
                            else -> SuccessGreen
                        }
                        val fillColor = when {
                            !selected -> CardWhite
                            provider == ApiProvider.CUSTOM -> GoogleRedSoft
                            provider == ApiProvider.GEMINI -> BrandBlueContainer
                            else -> SuccessContainer
                        }
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    if (draft.provider != provider) {
                                        draft = draft.copy(provider = provider)
                                        onProviderSwitched()
                                    }
                                }
                                .testTag("provider_tab_${provider.name.lowercase()}"),
                            shape = RoundedCornerShape(14.dp),
                            color = fillColor,
                            border = BorderStroke(if (selected) 1.5.dp else 1.dp, borderColor),
                            shadowElevation = 0.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = provider.label,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = InkBlack,
                                    maxLines = 1
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = provider.subtitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MutedBlack,
                                    textAlign = TextAlign.Center,
                                    maxLines = 2
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Provider Configuration Card
                if (draft.provider == ApiProvider.BUILTIN) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = SuccessContainer.copy(alpha = 0.55f),
                        border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.4f)),
                        shadowElevation = 0.dp
                    ) {
                        Text(
                            text = "Mode Bawaan bekerja 100% offline dengan 30 soal percakapan siap pakai, suara penutur asli (12 karakter), tanda sambung kata, dan bedah rumus grammar lengkap tanpa perlu API key.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkBlack,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                } else {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = SubtleFill.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, SoftGrayBorder),
                        shadowElevation = 0.dp
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            // Custom Quick Presets (exact SS 5!)
                            if (isCustom) {
                                Text(
                                    text = "PRESET CEPAT PROVIDER CUSTOM",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MutedBlack
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    ApiSettings.CUSTOM_PROVIDER_PRESETS.forEach { preset ->
                                        Box(
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .clip(RoundedCornerShape(999.dp))
                                                .clickable {
                                                    draft = draft.copy(
                                                        customBaseUrl = preset.baseUrl,
                                                        customModel = preset.defaultModel
                                                    )
                                                },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(999.dp),
                                                color = CardWhite,
                                                border = BorderStroke(1.dp, HairlineBorder),
                                                shadowElevation = 0.dp
                                            ) {
                                                Text(
                                                    text = preset.label,
                                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                                    color = InkBlack,
                                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                                Spacer(modifier = Modifier.height(14.dp))
                            }

                            // Base URL input
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = if (isGemini) "BASE URL GEMINI (RESMI)" else "BASE URL / ENDPOINT API",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MutedBlack
                                )
                                if (isGemini) {
                                    TextButton(
                                        onClick = {
                                            draft = draft.copy(geminiBaseUrl = ApiSettings.DEFAULT_GEMINI_BASE_URL)
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Refresh,
                                            contentDescription = null,
                                            tint = BrandBlue,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Reset Resmi", color = BrandBlue, style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                            OutlinedTextField(
                                value = if (isGemini) draft.geminiBaseUrl else draft.customBaseUrl,
                                onValueChange = { value ->
                                    draft = if (isGemini) {
                                        draft.copy(geminiBaseUrl = value)
                                    } else {
                                        draft.copy(customBaseUrl = value)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("settings_base_url_input"),
                                singleLine = true,
                                placeholder = {
                                    Text(
                                        text = if (isGemini) ApiSettings.DEFAULT_GEMINI_BASE_URL else "https://api.openai.com/v1",
                                        color = MutedBlack
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = CardWhite,
                                    unfocusedContainerColor = CardWhite,
                                    focusedBorderColor = BrandBlue,
                                    unfocusedBorderColor = HairlineBorder,
                                    focusedTextColor = InkBlack,
                                    unfocusedTextColor = InkBlack,
                                    cursorColor = BrandBlue
                                )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isGemini) {
                                    "Dinormalisasi otomatis: ${AiServiceClient.normalizeGeminiBaseUrl(draft.geminiBaseUrl)}"
                                } else {
                                    "Mendukung URL dasar (otomatis ditambah /chat/completions) maupun URL lengkap."
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = MutedBlack
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            // API Key input with eye toggle (exact SS 5!)
                            Text(
                                text = if (isCustom) "API KEY CUSTOM (OPSIONAL UNTUK LOKAL)" else "API KEY GEMINI",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MutedBlack
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = if (isGemini) draft.geminiApiKey else draft.customApiKey,
                                    onValueChange = { value ->
                                        draft = if (isGemini) {
                                            draft.copy(geminiApiKey = value)
                                        } else {
                                            draft.copy(customApiKey = value)
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("settings_api_key_input"),
                                    singleLine = true,
                                    visualTransformation = if (showApiKey) {
                                        VisualTransformation.None
                                    } else {
                                        PasswordVisualTransformation()
                                    },
                                    placeholder = {
                                        Text("Tempel API key di sini", color = MutedBlack)
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = CardWhite,
                                        unfocusedContainerColor = CardWhite,
                                        focusedBorderColor = BrandBlue,
                                        unfocusedBorderColor = HairlineBorder,
                                        focusedTextColor = InkBlack,
                                        unfocusedTextColor = InkBlack,
                                        cursorColor = BrandBlue
                                    )
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                IconButton(
                                    onClick = { showApiKey = !showApiKey },
                                    modifier = Modifier.testTag("toggle_key_visibility_button")
                                ) {
                                    Surface(
                                        modifier = Modifier.size(44.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        color = CardWhite,
                                        border = BorderStroke(1.dp, HairlineBorder),
                                        shadowElevation = 0.dp
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = if (showApiKey) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                                contentDescription = "Tampilkan/sembunyikan API key",
                                                tint = InkBlack,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Model input + Fetch Online Models button
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "NAMA MODEL",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MutedBlack
                                )
                                OutlinedButton(
                                    onClick = { onFetchModels(draft) },
                                    enabled = !isFetchingModels,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, BrandBlueBorder),
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = CardWhite,
                                        contentColor = BrandBlue
                                    ),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .height(40.dp)
                                        .testTag("fetch_online_models_button")
                                ) {
                                    if (isFetchingModels) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(14.dp),
                                            strokeWidth = 2.dp,
                                            color = BrandBlue
                                        )
                                    } else {
                                        Icon(
                                            imageVector = Icons.Outlined.CloudDownload,
                                            contentDescription = null,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text("Muat Model Online", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold))
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = if (isGemini) draft.geminiModel else draft.customModel,
                                onValueChange = { value ->
                                    draft = if (isGemini) {
                                        draft.copy(geminiModel = value)
                                    } else {
                                        draft.copy(customModel = value)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("settings_model_input"),
                                singleLine = true,
                                placeholder = {
                                    Text(
                                        text = if (isGemini) ApiSettings.DEFAULT_GEMINI_MODEL else "contoh: gemini-3.5-flash-lite",
                                        color = MutedBlack
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = CardWhite,
                                    unfocusedContainerColor = CardWhite,
                                    focusedBorderColor = BrandBlue,
                                    unfocusedBorderColor = HairlineBorder,
                                    focusedTextColor = InkBlack,
                                    unfocusedTextColor = InkBlack,
                                    cursorColor = BrandBlue
                                )
                            )

                            if (fetchModelsStatus != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                StatusNoticeCard(
                                    text = fetchModelsStatus,
                                    isError = fetchModelsIsError
                                )
                            }

                            if (suggestedModels.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = if (onlineModels.isNotEmpty()) "Saran Model Online Terbaru" else "Rekomendasi Model Terbaru",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = PrimaryBlack
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    val activeModel = if (isGemini) draft.geminiModel else draft.customModel
                                    suggestedModels.take(16).forEach { modelName ->
                                        val isSelected = activeModel.equals(modelName, ignoreCase = true)
                                        Box(
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .clip(RoundedCornerShape(999.dp))
                                                .clickable {
                                                    draft = if (isGemini) {
                                                        draft.copy(geminiModel = modelName)
                                                    } else {
                                                        draft.copy(customModel = modelName)
                                                    }
                                                },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Surface(
                                                shape = RoundedCornerShape(999.dp),
                                                color = if (isSelected) BrandBlue else CardWhite,
                                                border = BorderStroke(1.dp, if (isSelected) BrandBlue else HairlineBorder),
                                                shadowElevation = 0.dp
                                            ) {
                                                Text(
                                                    text = modelName,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = if (isSelected) CardWhite else InkBlack,
                                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Extra Headers JSON (exact SS 5!)
                            if (isCustom) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Text(
                                    text = "HEADER TAMBAHAN JSON (OPSIONAL)",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = MutedBlack
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                OutlinedTextField(
                                    value = draft.extraHeadersJson,
                                    onValueChange = { draft = draft.copy(extraHeadersJson = it) },
                                    modifier = Modifier.fillMaxWidth(),
                                    minLines = 2,
                                    maxLines = 4,
                                    placeholder = {
                                        Text(
                                            text = "{\"HTTP-Referer\": \"https://belajaringgris.local\"}",
                                            color = MutedBlack
                                        )
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = CardWhite,
                                        unfocusedContainerColor = CardWhite,
                                        focusedBorderColor = BrandBlue,
                                        unfocusedBorderColor = HairlineBorder,
                                        focusedTextColor = InkBlack,
                                        unfocusedTextColor = InkBlack,
                                        cursorColor = BrandBlue
                                    )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Fallback checkbox (exact SS 8!)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { draft = draft.copy(fallbackToBuiltIn = !draft.fallbackToBuiltIn) }
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Jika gagal/offline, otomatis kembali ke bank soal bawaan",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PrimaryBlack,
                        modifier = Modifier.weight(1f)
                    )
                    Checkbox(
                        checked = draft.fallbackToBuiltIn,
                        onCheckedChange = { draft = draft.copy(fallbackToBuiltIn = it) },
                        colors = CheckboxDefaults.colors(checkedColor = BrandBlue)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // CEFR Difficulty Selector (exact SS 8!)
                Text(
                    text = "TINGKAT KESULITAN SOAL",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MutedBlack
                )
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onOpenCefrDialog)
                        .testTag("cefr_dropdown_button"),
                    shape = RoundedCornerShape(12.dp),
                    color = CardWhite,
                    border = BorderStroke(1.dp, HairlineBorder),
                    shadowElevation = 0.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = draft.cefrLevel.fullLabel,
                            style = MaterialTheme.typography.bodyLarge,
                            color = InkBlack,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = Icons.Outlined.ArrowDropDown,
                            contentDescription = "Pilih level kesulitan",
                            tint = InkBlack
                        )
                    }
                }

                if (connectionTestStatus != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    StatusNoticeCard(
                        text = connectionTestStatus,
                        isError = connectionTestIsError
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            HorizontalDivider(color = SoftGrayBorder)

            // Bottom sticky 3-button bar (exact SS 5: Tes Koneksi | Hapus Key | Simpan)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { onTestConnection(draft) },
                    enabled = !isTestingConnection,
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrandBlue,
                        contentColor = CardWhite
                    ),
                    modifier = Modifier
                        .weight(1.25f)
                        .height(48.dp)
                        .testTag("test_connection_button")
                ) {
                    if (isTestingConnection) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(15.dp),
                            strokeWidth = 2.dp,
                            color = CardWhite
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Outlined.Bolt,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Tes Koneksi", maxLines = 1, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                }

                OutlinedButton(
                    onClick = { draft = onClearKey(draft) },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, GoogleRedBorder),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = CardWhite,
                        contentColor = ErrorRed
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("clear_key_button")
                ) {
                    Text("Hapus Key", maxLines = 1, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                }

                Button(
                    onClick = { onSave(draft) },
                    shape = RoundedCornerShape(12.dp),
                    elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SuccessGreen,
                        contentColor = CardWhite
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("save_settings_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Save,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Simpan", maxLines = 1, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                }
            }
        }
    }

    if (showCefrDialog) {
        CefrLevelDialog(
            selectedLevel = draft.cefrLevel,
            onSelectLevel = { level ->
                draft = draft.copy(cefrLevel = level)
                onDismissCefrDialog()
            },
            onDismiss = onDismissCefrDialog
        )
    }
}

@Composable
private fun StatusNoticeCard(
    text: String,
    isError: Boolean
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = if (isError) ErrorContainer else SuccessContainer,
        border = BorderStroke(1.dp, if (isError) ErrorRed else SuccessGreen),
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (isError) Icons.Outlined.ErrorOutline else Icons.Outlined.CheckCircle,
                contentDescription = null,
                tint = if (isError) ErrorRed else SuccessGreen,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isError) ErrorRed else SuccessGreen
            )
        }
    }
}
