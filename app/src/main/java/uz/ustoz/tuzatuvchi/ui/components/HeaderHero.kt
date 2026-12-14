package uz.ustoz.tuzatuvchi.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import uz.ustoz.tuzatuvchi.R
import uz.ustoz.tuzatuvchi.data.GlobalStats
import uz.ustoz.tuzatuvchi.domain.DiagnosisEngine
import uz.ustoz.tuzatuvchi.ui.StatsDelta
import uz.ustoz.tuzatuvchi.ui.theme.Emerald
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldDark
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldMint
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldSoft
import uz.ustoz.tuzatuvchi.ui.theme.JetBrainsMono
import uz.ustoz.tuzatuvchi.ui.theme.LightMuted
import uz.ustoz.tuzatuvchi.ui.theme.Navy
import uz.ustoz.tuzatuvchi.ui.theme.NavyMid
import uz.ustoz.tuzatuvchi.ui.theme.NavyTeal
import uz.ustoz.tuzatuvchi.ui.theme.PlusJakartaSans
import uz.ustoz.tuzatuvchi.ui.theme.White

@Composable
fun HeaderHero(
    stats: GlobalStats,
    previousStats: GlobalStats,
    animTrigger: Long,
    activeDelta: StatsDelta?,
    modifier: Modifier = Modifier
) {
    val statusBarTop = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    var progressTarget by remember { mutableFloatStateOf(1f) }
    var bumpActive by remember { mutableStateOf(false) }

    LaunchedEffect(animTrigger) {
        if (animTrigger > 0L) {
            progressTarget = 0f
            bumpActive = true
            delay(32)
            progressTarget = 1f
            delay(450)
            bumpActive = false
        }
    }

    val animProgress by animateFloatAsState(
        targetValue = progressTarget,
        animationSpec = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
        label = "statsTween"
    )
    val chipScale by animateFloatAsState(
        targetValue = if (bumpActive) 1.07f else 1f,
        animationSpec = spring(dampingRatio = 0.45f),
        label = "ecoChipScale"
    )

    val displayItems = previousStats.itemsFixed + (stats.itemsFixed - previousStats.itemsFixed) * animProgress
    val displayWaste = previousStats.wasteKg + (stats.wasteKg - previousStats.wasteKg) * animProgress
    val displayMoney = previousStats.moneySavedUzs + (stats.moneySavedUzs - previousStats.moneySavedUzs) * animProgress
    val displayEco = previousStats.myEcoPoints + (stats.myEcoPoints - previousStats.myEcoPoints) * animProgress

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Navy, NavyMid, NavyTeal),
                    start = Offset(0f, 0f),
                    end = Offset(1200f, 900f)
                )
            )
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Emerald.copy(alpha = 0.28f), Color.Transparent),
                        center = Offset(size.width * 0.88f, size.height * 0.1f),
                        radius = size.width * 0.55f
                    ),
                    center = Offset(size.width * 0.88f, size.height * 0.1f),
                    radius = size.width * 0.55f
                )
            }
            .padding(top = statusBarTop + 18.dp, bottom = 24.dp, start = 18.dp, end = 18.dp),
        contentAlignment = Alignment.Center
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 1120.dp)
        ) {
            val isWide = maxWidth >= 700.dp

            Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BrandRow(modifier = Modifier.weight(1f))
                        Spacer(modifier = Modifier.width(16.dp))
                        EcoPointsChip(
                            ecoPoints = displayEco.toInt(),
                            scale = chipScale
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        BrandRow()
                        EcoPointsChip(
                            ecoPoints = displayEco.toInt(),
                            scale = chipScale,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                val itemsText = "${DiagnosisEngine.groupComma(displayItems)} ta"
                val wasteText = "${DiagnosisEngine.trimDecimal(displayWaste / 1000.0, 3)} tonna"
                val moneyText = "${DiagnosisEngine.trimDecimal(displayMoney / 1_000_000.0, 1)} mln so‘m"

                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        StatCard(
                            iconEmoji = "🔧",
                            label = stringResource(R.string.stat_items_fixed),
                            value = itemsText,
                            deltaText = activeDelta?.itemsText,
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            iconEmoji = "♻️",
                            label = stringResource(R.string.stat_waste_saved),
                            value = wasteText,
                            deltaText = activeDelta?.wasteText,
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            iconEmoji = "💰",
                            label = stringResource(R.string.stat_money_saved),
                            value = moneyText,
                            deltaText = activeDelta?.moneyText,
                            modifier = Modifier.weight(1f)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatCard(
                            iconEmoji = "🔧",
                            label = stringResource(R.string.stat_items_fixed),
                            value = itemsText,
                            deltaText = activeDelta?.itemsText,
                            modifier = Modifier.fillMaxWidth()
                        )
                        StatCard(
                            iconEmoji = "♻️",
                            label = stringResource(R.string.stat_waste_saved),
                            value = wasteText,
                            deltaText = activeDelta?.wasteText,
                            modifier = Modifier.fillMaxWidth()
                        )
                        StatCard(
                            iconEmoji = "💰",
                            label = stringResource(R.string.stat_money_saved),
                            value = moneyText,
                            deltaText = activeDelta?.moneyText,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BrandRow(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.linearGradient(listOf(Emerald, Color(0xFF047857)))
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Build,
                contentDescription = stringResource(R.string.app_name),
                tint = White,
                modifier = Modifier.size(28.dp)
            )
        }

        Column {
            Text(
                text = buildAnnotatedString {
                    append(stringResource(R.string.brand_prefix))
                    withStyle(SpanStyle(color = Emerald)) {
                        append(stringResource(R.string.brand_accent))
                    }
                },
                fontFamily = PlusJakartaSans,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 21.sp,
                letterSpacing = 1.sp,
                color = White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(R.string.slogan),
                fontFamily = PlusJakartaSans,
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp,
                color = EmeraldSoft
            )
        }
    }
}

@Composable
private fun EcoPointsChip(
    ecoPoints: Int,
    scale: Float,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .scale(scale)
            .clip(CircleShape)
            .background(White.copy(alpha = 0.08f))
            .border(1.dp, White.copy(alpha = 0.16f), CircleShape)
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .testTag("eco_points_chip"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(text = "🌿", fontSize = 20.sp)
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(
                text = stringResource(R.string.your_eco_points),
                color = LightMuted,
                fontSize = 11.5.sp,
                lineHeight = 13.sp
            )
            Text(
                text = DiagnosisEngine.groupNumber(ecoPoints),
                color = EmeraldMint,
                fontFamily = JetBrainsMono,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 18.sp,
                lineHeight = 22.sp
            )
        }
    }
}

@Composable
private fun StatCard(
    iconEmoji: String,
    label: String,
    value: String,
    deltaText: String?,
    modifier: Modifier = Modifier
) {
    val isFlashing = deltaText != null
    val infiniteTransition = rememberInfiniteTransition(label = "liveDot")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 2.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulseScale"
    )
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.65f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1600),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulseAlpha"
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(if (isFlashing) Emerald.copy(alpha = 0.22f) else White.copy(alpha = 0.07f))
            .border(
                width = 1.dp,
                color = if (isFlashing) Emerald.copy(alpha = 0.65f) else White.copy(alpha = 0.12f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Emerald.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = iconEmoji, fontSize = 20.sp)
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier.size(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.size(12.dp)) {
                            drawCircle(
                                color = Emerald.copy(alpha = pulseAlpha),
                                radius = 3.5.dp.toPx() * pulseScale
                            )
                            drawCircle(
                                color = Emerald,
                                radius = 3.5.dp.toPx()
                            )
                        }
                    }
                    Text(
                        text = label,
                        color = LightMuted,
                        fontSize = 12.5.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Text(
                    text = value,
                    color = White,
                    fontFamily = JetBrainsMono,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 19.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        AnimatedVisibility(
            visible = deltaText != null,
            enter = fadeIn() + slideInVertically { it / 2 },
            exit = fadeOut() + slideOutVertically { -it / 2 },
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Text(
                text = deltaText ?: "",
                color = EmeraldMint,
                fontFamily = JetBrainsMono,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 12.5.sp
            )
        }
    }
}
