package uz.ustoz.tuzatuvchi.ui.components

import android.net.Uri
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import uz.ustoz.tuzatuvchi.R
import uz.ustoz.tuzatuvchi.data.DemoSample
import uz.ustoz.tuzatuvchi.data.KnowledgeBase
import uz.ustoz.tuzatuvchi.ui.UstozUiState
import uz.ustoz.tuzatuvchi.ui.theme.BgSlate
import uz.ustoz.tuzatuvchi.ui.theme.Emerald
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldDark
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldExtraLight
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldLight
import uz.ustoz.tuzatuvchi.ui.theme.LineBorder
import uz.ustoz.tuzatuvchi.ui.theme.MutedText
import uz.ustoz.tuzatuvchi.ui.theme.Navy
import uz.ustoz.tuzatuvchi.ui.theme.RedAccent
import uz.ustoz.tuzatuvchi.ui.theme.SlateText
import uz.ustoz.tuzatuvchi.ui.theme.SurfaceSoft
import uz.ustoz.tuzatuvchi.ui.theme.White
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun Step1InputCard(
    state: UstozUiState,
    onTakePhoto: () -> Unit,
    onPickGallery: () -> Unit,
    onClearMedia: () -> Unit,
    onSelectSample: (Int) -> Unit,
    onDescriptionChanged: (String) -> Unit,
    onChipClicked: (String) -> Unit,
    onCategorySelected: (String) -> Unit,
    onAnalyze: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = White,
        shadowElevation = 4.dp,
        border = androidx.compose.foundation.BorderStroke(1.dp, LineBorder.copy(alpha = 0.85f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            SectionTitle(
                number = "1",
                title = stringResource(R.string.step1_title),
                subtitle = stringResource(R.string.step1_sub)
            )

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isWide = maxWidth >= 680.dp
                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(22.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        MediaDropColumn(
                            imageUri = state.selectedImageUri,
                            selectedSample = state.selectedSampleIndex?.let { KnowledgeBase.SAMPLES.getOrNull(it) },
                            onTakePhoto = onTakePhoto,
                            onPickGallery = onPickGallery,
                            onClearMedia = onClearMedia,
                            modifier = Modifier.weight(1f)
                        )
                        InputControlsColumn(
                            state = state,
                            onSelectSample = onSelectSample,
                            onDescriptionChanged = onDescriptionChanged,
                            onChipClicked = onChipClicked,
                            onCategorySelected = onCategorySelected,
                            onAnalyze = onAnalyze,
                            modifier = Modifier.weight(1.1f)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                        MediaDropColumn(
                            imageUri = state.selectedImageUri,
                            selectedSample = state.selectedSampleIndex?.let { KnowledgeBase.SAMPLES.getOrNull(it) },
                            onTakePhoto = onTakePhoto,
                            onPickGallery = onPickGallery,
                            onClearMedia = onClearMedia,
                            modifier = Modifier.fillMaxWidth()
                        )
                        InputControlsColumn(
                            state = state,
                            onSelectSample = onSelectSample,
                            onDescriptionChanged = onDescriptionChanged,
                            onChipClicked = onChipClicked,
                            onCategorySelected = onCategorySelected,
                            onAnalyze = onAnalyze,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SectionTitle(
    number: String,
    title: String,
    subtitle: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(Navy),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                color = White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 14.sp
            )
        }
        Text(
            text = title,
            color = Navy,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 18.sp
        )
    }
    Spacer(modifier = Modifier.height(4.dp))
    Text(
        text = subtitle,
        color = MutedText,
        fontSize = 13.5.sp
    )
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
private fun MediaDropColumn(
    imageUri: Uri?,
    selectedSample: DemoSample?,
    onTakePhoto: () -> Unit,
    onPickGallery: () -> Unit,
    onClearMedia: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hasMedia = imageUri != null || selectedSample != null

    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Brush.verticalGradient(listOf(SurfaceSoft, White)))
                .then(
                    if (hasMedia) {
                        Modifier.border(2.dp, Emerald, RoundedCornerShape(16.dp))
                    } else {
                        Modifier.drawBehind {
                            drawRoundRect(
                                color = Color(0xFFCBD5E1),
                                style = Stroke(
                                    width = 2.dp.toPx(),
                                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 14f), 0f)
                                ),
                                cornerRadius = CornerRadius(16.dp.toPx(), 16.dp.toPx())
                            )
                        }
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            when {
                imageUri != null -> {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = "Yuklangan buyum rasmi",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                selectedSample != null -> {
                    DemoSampleVisualPreview(sample = selectedSample)
                }
                else -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(text = "📸", fontSize = 42.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.drop_title),
                            color = SlateText,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.5.sp,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = stringResource(R.string.drop_sub),
                            color = MutedText,
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            if (hasMedia) {
                IconButton(
                    onClick = onClearMedia,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(48.dp)
                        .testTag("clear_image_button")
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(Navy.copy(alpha = 0.78f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.clear_image_cd),
                            tint = White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onTakePhoto,
                modifier = Modifier
                    .weight(1f)
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("camera_button"),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, LineBorder),
                colors = ButtonDefaults.outlinedButtonColors(containerColor = White, contentColor = Navy),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.PhotoCamera,
                    contentDescription = null,
                    tint = EmeraldDark,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.btn_camera),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }

            OutlinedButton(
                onClick = onPickGallery,
                modifier = Modifier
                    .weight(1f)
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("gallery_button"),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, LineBorder),
                colors = ButtonDefaults.outlinedButtonColors(containerColor = White, contentColor = Navy),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.PhotoLibrary,
                    contentDescription = null,
                    tint = EmeraldDark,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.btn_gallery),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun DemoSampleVisualPreview(sample: DemoSample) {
    val floatTransition = rememberInfiniteTransition(label = "sampleFloat")
    val offsetY by floatTransition.animateFloat(
        initialValue = 0f,
        targetValue = -8f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(listOf(sample.gradientStart, sample.gradientEnd)))
            .padding(16.dp)
    ) {
        // Crack decoration
        Canvas(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 18.dp)
                .size(110.dp)
        ) {
            val p = Path().apply {
                moveTo(size.width * 0.50f, size.height * 0.05f)
                lineTo(size.width * 0.44f, size.height * 0.30f)
                lineTo(size.width * 0.58f, size.height * 0.42f)
                lineTo(size.width * 0.40f, size.height * 0.62f)
                lineTo(size.width * 0.52f, size.height * 0.74f)
                lineTo(size.width * 0.38f, size.height * 0.96f)
            }
            drawPath(
                path = p,
                color = White.copy(alpha = 0.85f),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .clip(RoundedCornerShape(8.dp))
                .background(RedAccent)
                .padding(horizontal = 9.dp, vertical = 4.dp)
        ) {
            Text(
                text = "⚠ NOSOZ",
                color = White,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(White.copy(alpha = 0.18f))
                    .border(1.dp, White.copy(alpha = 0.35f), CircleShape)
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "JONLI DEMO · ${sample.categoryLabel.uppercase()}",
                    color = White,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.6.sp
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = sample.emoji,
                fontSize = 64.sp,
                modifier = Modifier.offset { IntOffset(0, offsetY.roundToInt()) }
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = sample.title,
                color = White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 17.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
private fun InputControlsColumn(
    state: UstozUiState,
    onSelectSample: (Int) -> Unit,
    onDescriptionChanged: (String) -> Unit,
    onChipClicked: (String) -> Unit,
    onCategorySelected: (String) -> Unit,
    onAnalyze: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shakeOffset = remember { Animatable(0f) }
    LaunchedEffect(state.shakeCounter) {
        if (state.shakeCounter > 0) {
            val offsets = listOf(-12f, 12f, -10f, 10f, -5f, 0f)
            offsets.forEach { target ->
                shakeOffset.animateTo(target, animationSpec = tween(55))
            }
        }
    }

    var dropdownExpanded by remember { mutableStateOf(false) }
    val selectedCategoryLabel = if (state.selectedCategoryId == "auto") {
        "🤖 ${stringResource(R.string.category_auto)}"
    } else {
        KnowledgeBase.CATEGORIES.firstOrNull { it.id == state.selectedCategoryId }?.label
            ?: stringResource(R.string.category_auto)
    }

    Column(modifier = modifier) {
        Text(
            text = "⚡ ${stringResource(R.string.samples_title)}",
            color = Navy,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            KnowledgeBase.SAMPLES.forEachIndexed { idx, sample ->
                val isSelected = state.selectedSampleIndex == idx
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .defaultMinSize(minHeight = 56.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (isSelected) EmeraldExtraLight else White)
                        .border(
                            width = if (isSelected) 2.dp else 1.5.dp,
                            color = if (isSelected) Emerald else LineBorder,
                            shape = RoundedCornerShape(14.dp)
                        )
                        .clickable { onSelectSample(idx) }
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                        .testTag("sample_card_$idx"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(sample.badgeBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = sample.emoji, fontSize = 22.sp)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = sample.categoryLabel,
                            color = MutedText,
                            fontSize = 12.sp
                        )
                        Text(
                            text = sample.title,
                            color = Navy,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.5.sp
                        )
                    }
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = null,
                        tint = EmeraldDark
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "✍️ ${stringResource(R.string.desc_label)}",
            color = Navy,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = state.description,
            onValueChange = onDescriptionChanged,
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 96.dp)
                .testTag("description_input"),
            placeholder = {
                Text(
                    text = stringResource(R.string.desc_placeholder),
                    color = MutedText,
                    fontSize = 14.sp
                )
            },
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Emerald,
                unfocusedBorderColor = LineBorder,
                focusedContainerColor = White,
                unfocusedContainerColor = White
            ),
            maxLines = 4
        )

        Spacer(modifier = Modifier.height(10.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            KnowledgeBase.CHIPS.forEachIndexed { idx, chip ->
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(BgSlate)
                        .border(1.dp, LineBorder, CircleShape)
                        .clickable { onChipClicked(chip) }
                        .padding(horizontal = 11.dp, vertical = 7.dp)
                        .testTag("quick_chip_$idx")
                ) {
                    Text(
                        text = chip,
                        color = SlateText,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = dropdownExpanded,
            onExpandedChange = { dropdownExpanded = !dropdownExpanded }
        ) {
            OutlinedTextField(
                value = selectedCategoryLabel,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded) },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                    .testTag("category_dropdown"),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Emerald,
                    unfocusedBorderColor = LineBorder,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                ),
                singleLine = true
            )
            ExposedDropdownMenu(
                expanded = dropdownExpanded,
                onDismissRequest = { dropdownExpanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("🤖 ${stringResource(R.string.category_auto)}") },
                    onClick = {
                        onCategorySelected("auto")
                        dropdownExpanded = false
                    }
                )
                KnowledgeBase.CATEGORIES.forEach { cat ->
                    DropdownMenuItem(
                        text = { Text(cat.label) },
                        onClick = {
                            onCategorySelected(cat.id)
                            dropdownExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onAnalyze,
            enabled = !state.isAnalyzing,
            modifier = Modifier
                .fillMaxWidth()
                .defaultMinSize(minHeight = 54.dp)
                .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
                .testTag("analyze_button"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = EmeraldDark,
                contentColor = White,
                disabledContainerColor = Emerald.copy(alpha = 0.6f),
                disabledContentColor = White
            ),
            contentPadding = PaddingValues(vertical = 15.dp, horizontal = 18.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.analyze_cta),
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp
            )
        }
    }
}
