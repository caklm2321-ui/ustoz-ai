package uz.ustoz.tuzatuvchi.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uz.ustoz.tuzatuvchi.R
import uz.ustoz.tuzatuvchi.data.DiagnosisResult
import uz.ustoz.tuzatuvchi.data.DiyStep
import uz.ustoz.tuzatuvchi.data.KnowledgeBase
import uz.ustoz.tuzatuvchi.data.MasterCardData
import uz.ustoz.tuzatuvchi.data.Step3Tab
import uz.ustoz.tuzatuvchi.domain.DiagnosisEngine
import uz.ustoz.tuzatuvchi.ui.UstozUiState
import uz.ustoz.tuzatuvchi.ui.theme.AmberBannerBg
import uz.ustoz.tuzatuvchi.ui.theme.AmberBannerBorder
import uz.ustoz.tuzatuvchi.ui.theme.AmberBannerText
import uz.ustoz.tuzatuvchi.ui.theme.AmberBg
import uz.ustoz.tuzatuvchi.ui.theme.AmberText
import uz.ustoz.tuzatuvchi.ui.theme.BgSlate
import uz.ustoz.tuzatuvchi.ui.theme.Emerald
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldDark
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldDeep
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldExtraLight
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldLight
import uz.ustoz.tuzatuvchi.ui.theme.LineBorder
import uz.ustoz.tuzatuvchi.ui.theme.MutedText
import uz.ustoz.tuzatuvchi.ui.theme.Navy
import uz.ustoz.tuzatuvchi.ui.theme.RedBannerBg
import uz.ustoz.tuzatuvchi.ui.theme.RedBannerBorder
import uz.ustoz.tuzatuvchi.ui.theme.RedBannerText
import uz.ustoz.tuzatuvchi.ui.theme.SlateText
import uz.ustoz.tuzatuvchi.ui.theme.SurfaceSoft
import uz.ustoz.tuzatuvchi.ui.theme.White

@Composable
fun Step3SolutionCard(
    state: UstozUiState,
    onSelectTab: (Step3Tab) -> Unit,
    onSelectCity: (String) -> Unit,
    onOrderMaster: (MasterCardData) -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    val result = state.diagnosisResult ?: return

    AnimatedVisibility(
        visible = state.showStep3,
        enter = fadeIn() + slideInVertically { 24 },
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("step3_card"),
            shape = RoundedCornerShape(18.dp),
            color = White,
            shadowElevation = 4.dp,
            border = BorderStroke(1.dp, LineBorder.copy(alpha = 0.85f))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                SectionTitle(
                    number = "3",
                    title = stringResource(R.string.step3_title),
                    subtitle = stringResource(R.string.step3_sub)
                )

                // Tabs
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TabPill(
                        emoji = "🛠️",
                        title = stringResource(R.string.tab_master),
                        subtitle = stringResource(R.string.tab_master_sub),
                        selected = state.activeTab == Step3Tab.MASTERS,
                        onClick = { onSelectTab(Step3Tab.MASTERS) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("tab_masters")
                    )
                    TabPill(
                        emoji = "🙌",
                        title = stringResource(R.string.tab_diy),
                        subtitle = stringResource(R.string.tab_diy_sub),
                        selected = state.activeTab == Step3Tab.DIY,
                        onClick = { onSelectTab(Step3Tab.DIY) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("tab_diy")
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                when (state.activeTab) {
                    Step3Tab.MASTERS -> {
                        MastersPane(
                            selectedCity = state.selectedCity,
                            masters = state.masters,
                            orderedIndices = state.orderedMasterIndices,
                            onSelectCity = onSelectCity,
                            onOrderMaster = onOrderMaster
                        )
                    }
                    Step3Tab.DIY -> {
                        DiyPane(result = result)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    OutlinedButton(
                        onClick = onReset,
                        modifier = Modifier
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("again_button"),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.5.dp, LineBorder),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = White,
                            contentColor = Navy
                        ),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Text(
                            text = "➕ ${stringResource(R.string.check_another)}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TabPill(
    emoji: String,
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .defaultMinSize(minHeight = 58.dp)
            .then(
                if (selected) {
                    Modifier
                        .background(EmeraldLight.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
                        .padding(2.dp)
                } else Modifier
            )
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) EmeraldExtraLight else White)
            .border(
                width = 2.dp,
                color = if (selected) Emerald else LineBorder,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(text = emoji, fontSize = 20.sp)
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = title,
                color = if (selected) EmeraldDeep else Navy,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 14.sp
            )
            Text(
                text = subtitle,
                color = MutedText,
                fontWeight = FontWeight.SemiBold,
                fontSize = 11.5.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MastersPane(
    selectedCity: String,
    masters: List<MasterCardData>,
    orderedIndices: Set<Int>,
    onSelectCity: (String) -> Unit,
    onOrderMaster: (MasterCardData) -> Unit
) {
    var cityMenuExpanded by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "📍 ${stringResource(R.string.region_label)}",
                color = SlateText,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )

            ExposedDropdownMenuBox(
                expanded = cityMenuExpanded,
                onExpandedChange = { cityMenuExpanded = !cityMenuExpanded },
                modifier = Modifier.width(170.dp)
            ) {
                OutlinedTextField(
                    value = selectedCity,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = cityMenuExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .testTag("city_dropdown"),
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
                    expanded = cityMenuExpanded,
                    onDismissRequest = { cityMenuExpanded = false }
                ) {
                    KnowledgeBase.CITIES.forEach { city ->
                        DropdownMenuItem(
                            text = { Text(city) },
                            onClick = {
                                onSelectCity(city)
                                cityMenuExpanded = false
                            }
                        )
                    }
                }
            }

            Text(
                text = "— $selectedCity bo‘yicha ${masters.size} ta tasdiqlangan usta topildi",
                color = SlateText,
                fontSize = 13.sp,
                modifier = Modifier.weight(1f)
            )
        }

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val isWide = maxWidth >= 720.dp
            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    masters.forEach { master ->
                        MasterCard(
                            master = master,
                            isSent = orderedIndices.contains(master.index),
                            onOrder = { onOrderMaster(master) },
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        )
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    masters.forEach { master ->
                        MasterCard(
                            master = master,
                            isSent = orderedIndices.contains(master.index),
                            onOrder = { onOrderMaster(master) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MasterCard(
    master: MasterCardData,
    isSent: Boolean,
    onOrder: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = White,
        border = BorderStroke(1.dp, LineBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(modifier = Modifier.size(48.dp)) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(master.avatarColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = master.initials,
                            color = White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp
                        )
                    }
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(18.dp)
                            .clip(CircleShape)
                            .background(Emerald)
                            .border(2.dp, White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "✓",
                            color = White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Column {
                    Text(
                        text = master.name,
                        color = Navy,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.5.sp
                    )
                    Text(
                        text = master.role,
                        color = MutedText,
                        fontSize = 12.5.sp
                    )
                    Text(
                        text = "🛡️ Tasdiqlangan usta",
                        color = EmeraldDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.5.sp
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(AmberBg)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "⭐ ${master.rating} (${master.reviews})",
                        color = AmberText,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.5.sp
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(BgSlate)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "📍 ${master.distanceFormatted}",
                        color = SlateText,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.5.sp
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(BgSlate)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "🛡️ Kafolat: ${master.warranty}",
                        color = SlateText,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.5.sp
                    )
                }
            }

            Text(
                text = "🏠 ${master.address} · Tajriba: ${master.experience}",
                color = MutedText,
                fontSize = 12.5.sp
            )

            Text(
                text = buildAnnotatedString {
                    append("Taxminiy narx: ")
                    withStyle(SpanStyle(color = EmeraldDark, fontWeight = FontWeight.ExtraBold)) {
                        append(DiagnosisEngine.formatSom(master.priceUzs))
                    }
                    append(" · Kelish: ${master.eta}")
                },
                color = Navy,
                fontSize = 13.5.sp
            )

            Spacer(modifier = Modifier.weight(1f, fill = false))

            Button(
                onClick = onOrder,
                enabled = !isSent,
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 48.dp)
                    .testTag("order_master_button_${master.index}"),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSent) Emerald else Navy,
                    contentColor = White,
                    disabledContainerColor = Emerald,
                    disabledContentColor = White
                )
            ) {
                Text(
                    text = if (isSent) "✓ So‘rov yuborildi" else "📨 Buyurtma berish",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun DiyPane(result: DiagnosisResult) {
    val steps: List<DiyStep> = result.fault.customSteps ?: result.category.defaultSteps
    val tools: List<String> = result.fault.customTools ?: result.category.defaultTools

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val isWide = maxWidth >= 680.dp
        if (isWide) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(18.dp),
                verticalAlignment = Alignment.Top
            ) {
                DiyStepsColumn(
                    result = result,
                    steps = steps,
                    modifier = Modifier.weight(1.5f)
                )
                ToolsCard(
                    tools = tools,
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                DiyStepsColumn(
                    result = result,
                    steps = steps,
                    modifier = Modifier.fillMaxWidth()
                )
                ToolsCard(
                    tools = tools,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun DiyStepsColumn(
    result: DiagnosisResult,
    steps: List<DiyStep>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (result.fault.level == 2) {
            SafetyBanner(
                emoji = "⛔",
                text = "Diqqat: bu nosozlik murakkab. Xavfsizlik va kafolat uchun ustaga yuborish tavsiya etiladi. Quyidagilar — faqat dastlabki choralar.",
                isRed = true
            )
        }
        if (result.category.warning.isNotBlank()) {
            SafetyBanner(
                emoji = "⚠️",
                text = result.category.warning,
                isRed = result.category.warningIsRed
            )
        }

        steps.forEachIndexed { idx, step ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(White)
                    .border(1.dp, LineBorder, RoundedCornerShape(14.dp))
                    .padding(14.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(11.dp))
                        .background(Emerald),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = (idx + 1).toString(),
                        color = White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = step.title,
                        color = Navy,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = step.description,
                        color = SlateText,
                        fontSize = 13.5.sp,
                        lineHeight = 19.sp
                    )
                }
            }
        }

        Text(
            text = "💡 ${stringResource(R.string.diy_tip)}",
            color = MutedText,
            fontSize = 13.sp
        )
    }
}

@Composable
private fun SafetyBanner(
    emoji: String,
    text: String,
    isRed: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(if (isRed) RedBannerBg else AmberBannerBg)
            .border(
                1.dp,
                if (isRed) RedBannerBorder else AmberBannerBorder,
                RoundedCornerShape(14.dp)
            )
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(text = emoji, fontSize = 18.sp)
        Text(
            text = text,
            color = if (isRed) RedBannerText else AmberBannerText,
            fontSize = 13.5.sp,
            lineHeight = 19.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun ToolsCard(
    tools: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceSoft)
            .border(1.dp, LineBorder, RoundedCornerShape(14.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "🧰 ${stringResource(R.string.tools_title)}",
            color = Navy,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 14.5.sp
        )
        tools.forEach { tool ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(White)
                    .border(1.dp, LineBorder, RoundedCornerShape(10.dp))
                    .padding(horizontal = 10.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "✓",
                    color = EmeraldDark,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp
                )
                Text(
                    text = tool,
                    color = Navy,
                    fontSize = 13.5.sp
                )
            }
        }
    }
}
