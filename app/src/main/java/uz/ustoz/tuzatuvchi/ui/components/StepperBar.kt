package uz.ustoz.tuzatuvchi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import uz.ustoz.tuzatuvchi.R
import uz.ustoz.tuzatuvchi.ui.theme.BgSlate
import uz.ustoz.tuzatuvchi.ui.theme.Emerald
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldDark
import uz.ustoz.tuzatuvchi.ui.theme.EmeraldLight
import uz.ustoz.tuzatuvchi.ui.theme.LineBorder
import uz.ustoz.tuzatuvchi.ui.theme.MutedText
import uz.ustoz.tuzatuvchi.ui.theme.Navy
import uz.ustoz.tuzatuvchi.ui.theme.White

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepperBar(
    activeStep: Int,
    modifier: Modifier = Modifier
) {
    val steps = listOf(
        1 to stringResource(R.string.step1_label),
        2 to stringResource(R.string.step2_label),
        3 to stringResource(R.string.step3_label)
    )

    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        steps.forEach { (num, label) ->
            val isOn = activeStep == num
            val isDone = num < activeStep

            val borderColor = when {
                isOn -> Emerald
                else -> LineBorder
            }
            val textColor = when {
                isOn -> Navy
                isDone -> EmeraldDark
                else -> MutedText
            }
            val badgeBg = when {
                isOn -> Emerald
                isDone -> EmeraldDark
                else -> BgSlate
            }
            val badgeText = when {
                isOn || isDone -> White
                else -> MutedText
            }

            Row(
                modifier = Modifier
                    .then(
                        if (isOn) {
                            Modifier
                                .background(EmeraldLight.copy(alpha = 0.45f), CircleShape)
                                .padding(2.dp)
                        } else Modifier
                    )
                    .clip(CircleShape)
                    .background(White)
                    .border(1.2.dp, borderColor, CircleShape)
                    .padding(start = 7.dp, end = 14.dp, top = 7.dp, bottom = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(badgeBg),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = num.toString(),
                        color = badgeText,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Text(
                    text = label,
                    color = textColor,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
