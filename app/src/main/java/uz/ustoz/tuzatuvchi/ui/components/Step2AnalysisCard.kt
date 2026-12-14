package uz.ustoz.tuzatuvchi.ui.components

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.delay
import uz.ustoz.tuzatuvchi.R
import uz.ustoz.tuzatuvchi.data.DiagnosisMode
import uz.ustoz.tuzatuvchi.data.DiagnosisResult
import uz.ustoz.tuzatuvchi.domain.DiagnosisEngine
import uz.ustoz.tuzatuvchi.ui.UstozUiState
import uz.ustoz.tuzatuvchi.ui.theme.AmberBg
import uz.ustoz.tuzatuvchi.ui.theme.AmberText
import uz.ustoz.tuzatuvchi.ui.theme.BgSlate
import uz.ustoz.tuzatuvchi.ui.theme.Emerald
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldDark
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldDeep
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldExtraLight
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldLight
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldMint
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldSoft
import uz.ustoz.tuzatuvchi.ui.theme.JetBrainsMono
import uz.ustoz.tuzatuvchi.ui.theme.LightMuted
import uz.ustoz.tuzatuvchi.ui.theme.LineBorder
import uz.ustoz.tuzatuvchi.ui.theme.MutedText
import uz.ustoz.tuzatuvchi.ui.theme.Navy
import uz.ustoz.tuzatuvchi.ui.theme.NavyDarkTeal
import uz.ustoz.tuzatuvchi.ui.theme.RedAccent
import uz.ustoz.tuzatuvchi.ui.theme.RedBg
import uz.ustoz.tuzatuvchi.ui.theme.RedText
import uz.ustoz.tuzatuvchi.ui.theme.SkyIconBg
import uz.ustoz.tuzatuvchi.ui.theme.SlateText
import uz.ustoz.tuzatuvchi.ui.theme.White

@Composable
fun Step2AnalysisCard(
    state: UstozUiState,
    modifier: Modifier = Modifier
) {
    val result = state.diagnosisResult ?: return

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("step2_card"),
        shape = RoundedCornerShape(18.dp),
        color = White,
        shadowElevation = 4.dp,
        border = BorderStroke(1.dp, LineBorder.copy(alpha = 0.85f))
    ) {
        if (state.isAnalyzing) {
            ScanningLoader(
                imageUri = state.selectedImageUri,
                emoji = result.item.emoji,
                stepIndex = state.scanStepIndex,
                progress = state.scanProgress
            )
        } else {
            AnalysisResultsContent(
                result = result,
                imageUri = state.selectedImageUri
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ScanningLoader(
    imageUri: Uri?,
    emoji: String,
    stepIndex: Int,
    progress: Float
) {
    val scanMessages = listOf(
        "📷 Tasvir va tavsif tahlil qilinmoqda...",
        "🩺 Nosozlik aniqlanmoqda...",
        "💹 Bozor narxlari solishtirilmoqda...",
        "🌍 Eko-ta’sir hisoblanmoqda..."
    )
    val stepNames = listOf("Tasvir", "Tashxis", "Narxlar", "Eko-ta’sir")

    val infiniteTransition = rememberInfiniteTransition(label = "laserScan")
    val laserPos by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "laserPos"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp, horizontal = 20.dp)
            .testTag("scanning_loader"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(148.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Navy),
            contentAlignment = Alignment.Center
        ) {
            if (imageUri != null) {
                AsyncImage(
                    model = imageUri,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    alpha = 0.85f
                )
            } else {
                Text(text = emoji, fontSize = 60.sp)
            }

            // Grid overlay + laser scan line
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cell = 18.dp.toPx()
                var x = 0f
                while (x < size.width) {
                    drawLine(
                        color = Emerald.copy(alpha = 0.20f),
                        start = Offset(x, 0f),
                        end = Offset(x, size.height),
                        strokeWidth = 1.dp.toPx()
                    )
                    x += cell
                }
                var y = 0f
                while (y < size.height) {
                    drawLine(
                        color = Emerald.copy(alpha = 0.20f),
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = 1.dp.toPx()
                    )
                    y += cell
                }

                val lineY = (size.height - 4.dp.toPx()) * laserPos
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Emerald.copy(alpha = 0.45f), Color.Transparent),
                        startY = (lineY - 14.dp.toPx()).coerceAtLeast(0f),
                        endY = (lineY + 14.dp.toPx()).coerceAtMost(size.height)
                    )
                )
                drawLine(
                    color = Emerald,
                    start = Offset(0f, lineY),
                    end = Offset(size.width, lineY),
                    strokeWidth = 3.dp.toPx()
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = scanMessages[stepIndex.coerceIn(0, scanMessages.lastIndex)],
            color = Navy,
            fontWeight = FontWeight.Bold,
            fontSize = 15.5.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(14.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape)
                .background(BgSlate)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress.coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(Brush.horizontalGradient(listOf(Emerald, Color(0xFF34D399))))
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            stepNames.forEachIndexed { idx, name ->
                val done = idx < stepIndex
                Text(
                    text = if (done) "✓ $name" else name,
                    color = if (done) EmeraldDark else MutedText,
                    fontWeight = if (done) FontWeight.Bold else FontWeight.Medium,
                    fontSize = 12.5.sp
                )
            }
        }
    }
}

@Composable
private fun AnalysisResultsContent(
    result: DiagnosisResult,
    imageUri: Uri?
) {
    var animTarget by remember(result) { mutableFloatStateOf(0f) }
    LaunchedEffect(result) {
        delay(60)
        animTarget = 1f
    }
    val animProgress by animateFloatAsState(
        targetValue = animTarget,
        animationSpec = tween(durationMillis = 1100, easing = FastOutSlowInEasing),
        label = "resultCountUp"
    )

    Column(modifier = Modifier.padding(20.dp)) {
        SectionTitle(
            number = "2",
            title = stringResource(R.string.step2_title),
            subtitle = stringResource(R.string.step2_sub)
        )

        // Result Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(result.category.gradientStart, result.category.gradientEnd)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (imageUri != null) {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = result.item.name,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text(text = result.item.emoji, fontSize = 30.sp)
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = result.item.name,
                    color = Navy,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 19.sp
                )
                val sourceLabel = when (result.mode) {
                    DiagnosisMode.GENERIC -> "Kalit so‘zlar asosida taxminiy baholash"
                    DiagnosisMode.CATEGORY -> "Tanlangan tur: ${result.category.label}"
                    DiagnosisMode.ITEM -> "Toifa: ${result.category.label}"
                }
                Text(
                    text = "$sourceLabel · Material: ${result.category.material}",
                    color = MutedText,
                    fontSize = 13.sp
                )
            }

            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(EmeraldExtraLight)
                    .border(1.dp, EmeraldSoft, RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 7.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${result.confidence}%",
                    color = EmeraldDark,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp
                )
                Text(
                    text = stringResource(R.string.accuracy_label),
                    color = MutedText,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val isWide = maxWidth >= 660.dp
            if (isWide) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        DiagnosisBlock(result = result, modifier = Modifier.weight(1f).fillMaxHeight())
                        WalletBlock(result = result, animProgress = animProgress, modifier = Modifier.weight(1f).fillMaxHeight())
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        EcoImpactBlock(result = result, animProgress = animProgress, modifier = Modifier.weight(1f).fillMaxHeight())
                        EcoPointsBlock(result = result, animProgress = animProgress, modifier = Modifier.weight(1f).fillMaxHeight())
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    DiagnosisBlock(result = result, modifier = Modifier.fillMaxWidth())
                    WalletBlock(result = result, animProgress = animProgress, modifier = Modifier.fillMaxWidth())
                    EcoImpactBlock(result = result, animProgress = animProgress, modifier = Modifier.fillMaxWidth())
                    EcoPointsBlock(result = result, animProgress = animProgress, modifier = Modifier.fillMaxWidth())
                }
            }
        }
    }
}

@Composable
private fun BlockHeader(
    emoji: String,
    iconBg: Color,
    title: String,
    titleColor: Color = MutedText
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Text(text = emoji, fontSize = 15.sp)
        }
        Text(
            text = title,
            color = titleColor,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 12.5.sp,
            letterSpacing = 0.7.sp
        )
    }
}

@Composable
private fun DiagnosisBlock(
    result: DiagnosisResult,
    modifier: Modifier = Modifier
) {
    val (lvlBg, lvlTextColor, lvlLabel) = when (result.fault.level) {
        0 -> Triple(EmeraldLight, EmeraldDeep, "🟢 Oson ta’mir")
        1 -> Triple(AmberBg, AmberText, "🟡 O‘rtacha murakkablik")
        else -> Triple(RedBg, RedText, "🔴 Murakkab — usta tavsiya etiladi")
    }
    val days = when (result.fault.level) {
        0 -> "1 kun ichida"
        1 -> "1–2 kun"
        else -> "2–4 kun"
    }

    AnimatedVisibility(
        visible = true,
        enter = fadeIn() + slideInVertically { 16 },
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(16.dp),
            color = White,
            border = BorderStroke(1.dp, LineBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                BlockHeader(
                    emoji = "🩺",
                    iconBg = SkyIconBg,
                    title = stringResource(R.string.diag_section)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = result.fault.description,
                    color = Navy,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.5.sp,
                    lineHeight = 22.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(lvlBg)
                        .padding(horizontal = 11.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = lvlLabel,
                        color = lvlTextColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.5.sp
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Navy)) {
                            append("Nosoz qism: ")
                        }
                        append(result.fault.part)
                        append("\n")
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = Navy)) {
                            append("Taxminiy muddat: ")
                        }
                        append(days)
                    },
                    color = SlateText,
                    fontSize = 13.5.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
private fun WalletBlock(
    result: DiagnosisResult,
    animProgress: Float,
    modifier: Modifier = Modifier
) {
    val currentSave = (result.savings * animProgress).toLong()
    val currentBar = (result.savingsPct / 100f) * animProgress

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = White,
        border = BorderStroke(1.dp, LineBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            BlockHeader(
                emoji = "👛",
                iconBg = AmberBg,
                title = stringResource(R.string.wallet_section)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🛒 ${stringResource(R.string.new_item_price)}",
                    color = SlateText,
                    fontSize = 14.sp
                )
                Text(
                    text = DiagnosisEngine.formatSom(result.newPrice),
                    color = MutedText,
                    fontFamily = JetBrainsMono,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.5.sp,
                    style = TextStyle(textDecoration = TextDecoration.LineThrough)
                )
            }

            HorizontalDivider(color = LineBorder, thickness = 1.dp)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🔧 ${stringResource(R.string.repair_price)}",
                    color = SlateText,
                    fontSize = 14.sp
                )
                Text(
                    text = DiagnosisEngine.formatSom(result.repairPrice),
                    color = Navy,
                    fontFamily = JetBrainsMono,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(Brush.linearGradient(listOf(EmeraldExtraLight, EmeraldLight)))
                    .border(1.dp, EmeraldMint, RoundedCornerShape(14.dp))
                    .padding(14.dp)
            ) {
                Text(
                    text = stringResource(R.string.net_profit_label),
                    color = EmeraldDeep,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.5.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "+${DiagnosisEngine.formatSom(currentSave)}",
                        color = EmeraldDark,
                        fontFamily = JetBrainsMono,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 21.sp
                    )
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Emerald)
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = "${result.savingsPct}% tejamkorlik!",
                            color = White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 11.5.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(9.dp)
                        .clip(CircleShape)
                        .background(White)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(currentBar.coerceIn(0f, 1f))
                            .fillMaxHeight()
                            .clip(CircleShape)
                            .background(Emerald)
                    )
                }
            }
        }
    }
}

@Composable
private fun EcoImpactBlock(
    result: DiagnosisResult,
    animProgress: Float,
    modifier: Modifier = Modifier
) {
    val currentCo2 = result.co2Kg * animProgress
    val treeEq = DiagnosisEngine.computeTreeEquivalence(result.co2Kg)

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = White,
        border = BorderStroke(1.dp, LineBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            BlockHeader(
                emoji = "🌍",
                iconBg = EmeraldLight,
                title = stringResource(R.string.eco_section)
            )
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(vertical = 6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(EmeraldExtraLight),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🗑️", fontSize = 22.sp)
                }
                Column {
                    Text(
                        text = "${DiagnosisEngine.trimDecimal(result.wasteKg, 2)} kg ${result.category.material} chiqindi",
                        color = Navy,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Oldi olindi — tabiatda ${result.category.decompositionYears} yil chirimaydi",
                        color = MutedText,
                        fontSize = 12.5.sp
                    )
                }
            }

            HorizontalDivider(color = LineBorder, modifier = Modifier.padding(vertical = 6.dp))

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(vertical = 6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(EmeraldExtraLight),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🌳", fontSize = 22.sp)
                }
                Column {
                    Text(
                        text = "${DiagnosisEngine.trimDecimal(currentCo2, 1)} kg CO₂",
                        color = Navy,
                        fontFamily = JetBrainsMono,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Kamaytirilgan CO₂ izi — $treeEq",
                        color = MutedText,
                        fontSize = 12.5.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun EcoPointsBlock(
    result: DiagnosisResult,
    animProgress: Float,
    modifier: Modifier = Modifier
) {
    val currentPts = (result.ecoPoints * animProgress).toInt()
    val totalEco = result.previousEcoTotal + result.ecoPoints
    val (levelTitle, nextTarget) = DiagnosisEngine.computeLevel(totalEco)
    val levelPct = ((totalEco.toFloat() / nextTarget.toFloat()).coerceIn(0f, 1f)) * animProgress

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Brush.linearGradient(listOf(Navy, NavyDarkTeal)))
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "🏅 ${stringResource(R.string.eco_points_section)}",
                color = EmeraldSoft,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 12.5.sp,
                letterSpacing = 0.7.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "+${DiagnosisEngine.groupNumber(currentPts)}",
                color = EmeraldMint,
                fontFamily = JetBrainsMono,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 44.sp,
                lineHeight = 46.sp
            )
            Text(
                text = "EKO-BALL",
                color = White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 14.sp,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(14.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(White.copy(alpha = 0.14f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(levelPct)
                        .fillMaxHeight()
                        .clip(CircleShape)
                        .background(Brush.horizontalGradient(listOf(Color(0xFF34D399), EmeraldSoft)))
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Daraja: «$levelTitle» · Jami: ${DiagnosisEngine.groupNumber(totalEco)} ball. Hamkor do‘konlarda chegirmaga almashtiring.",
                color = LightMuted,
                fontSize = 12.5.sp,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )
        }
    }
}
