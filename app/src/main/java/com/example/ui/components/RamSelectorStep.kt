package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.RamOption
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.NeonOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.StatNumberStyle
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun RamSelectorSection(
    selectedRam: RamOption?,
    onRamSelected: (RamOption) -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    val options = RamOption.entries

    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            stepTag = "STEP 02",
            title = stringResource(R.string.step_2_title),
            subtitle = stringResource(R.string.step_2_subtitle),
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Clean 3x2 grid
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            options.chunked(3).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    rowItems.forEach { ram ->
                        RamOptionTile(
                            ram = ram,
                            isSelected = selectedRam == ram,
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onRamSelected(ram)
                            },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RamOptionTile(
    ram: RamOption,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderBrush = if (isSelected) {
        Brush.linearGradient(listOf(ElectricYellow, NeonOrange))
    } else {
        Brush.linearGradient(listOf(BorderSubtle, BorderSubtle))
    }
    val textColor by animateColorAsState(
        targetValue = if (isSelected) ElectricYellow else TextPrimary,
        label = "ram_text",
    )
    val subColor by animateColorAsState(
        targetValue = if (isSelected) TextPrimary else TextMuted,
        label = "ram_sub",
    )

    Box(
        modifier = modifier
            .height(86.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (isSelected) {
                    Brush.verticalGradient(
                        listOf(
                            NeonOrange.copy(alpha = 0.24f),
                            SurfaceElevated,
                        ),
                    )
                } else {
                    Brush.verticalGradient(listOf(SurfaceDark, SurfaceDark))
                },
            )
            .border(
                width = if (isSelected) 1.5.dp else 1.dp,
                brush = borderBrush,
                shape = RoundedCornerShape(16.dp),
            )
            .clickable(onClick = onClick)
            .padding(10.dp)
            .testTag("ram_option_${ram.name.lowercase()}"),
    ) {
        // Subtle corner icon/check
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(18.dp)
                .clip(CircleShape)
                .background(if (isSelected) NeonOrange else SurfaceElevated),
            contentAlignment = Alignment.Center,
        ) {
            if (isSelected) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = stringResource(R.string.selected_cd),
                    tint = ObsidianBg,
                    modifier = Modifier.size(12.dp),
                )
            } else {
                Icon(
                    imageVector = Icons.Rounded.Memory,
                    contentDescription = null,
                    tint = TextMuted,
                    modifier = Modifier.size(11.dp),
                )
            }
        }

        Column(
            modifier = Modifier.align(Alignment.BottomStart),
        ) {
            Text(
                text = ram.label,
                style = StatNumberStyle.copy(fontSize = 21.sp, lineHeight = 23.sp),
                color = textColor,
                maxLines = 1,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = ram.tierTag,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = subColor,
                ),
                maxLines = 1,
            )
        }
    }
}
