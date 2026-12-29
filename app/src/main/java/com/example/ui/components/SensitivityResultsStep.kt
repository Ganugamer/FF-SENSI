package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.rounded.Adjust
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.FilterCenterFocus
import androidx.compose.material.icons.rounded.GpsFixed
import androidx.compose.material.icons.rounded.PanToolAlt
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.Playstyle
import com.example.data.SensitivityResult
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.NeonOrange
import com.example.ui.theme.NeonOrangeBright
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.StatNumberLargeStyle
import com.example.ui.theme.StatNumberStyle
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.SurfaceHighlight
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun SensitivityResultsSection(
    result: SensitivityResult,
    selectedPlaystyle: Playstyle,
    copyFeedbackActive: Boolean,
    onPlaystyleSelected: (Playstyle) -> Unit,
    onCopyClick: () -> Unit,
    onResetClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    var revealStarted by remember(result.deviceDisplayName, result.ramLabel) { mutableStateOf(false) }

    LaunchedEffect(result.deviceDisplayName, result.ramLabel) {
        revealStarted = true
    }

    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            stepTag = "STEP 03",
            title = stringResource(R.string.step_3_title),
            subtitle = "${result.deviceDisplayName} • ${result.ramLabel} RAM • ${stringResource(R.string.step_3_subtitle)}",
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Playstyle fine-tuning row
        PlaystyleSelectorRow(
            selected = selectedPlaystyle,
            onSelect = { style ->
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onPlaystyleSelected(style)
            },
        )

        Spacer(modifier = Modifier.height(14.dp))

        // 6 Sensitivity bars (0–200 scale)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            SensitivityBarCard(
                label = stringResource(R.string.sens_general),
                value = if (revealStarted) result.general else 0,
                icon = Icons.Rounded.GpsFixed,
                accentStart = NeonOrange,
                accentEnd = ElectricYellow,
                testTag = "sens_bar_general",
            )
            SensitivityBarCard(
                label = stringResource(R.string.sens_red_dot),
                value = if (revealStarted) result.redDot else 0,
                icon = Icons.Rounded.Adjust,
                accentStart = Color(0xFFFF5500),
                accentEnd = NeonOrangeBright,
                testTag = "sens_bar_red_dot",
            )
            SensitivityBarCard(
                label = stringResource(R.string.sens_2x_scope),
                value = if (revealStarted) result.scope2x else 0,
                icon = Icons.Rounded.ZoomIn,
                accentStart = NeonOrange,
                accentEnd = Color(0xFFFFC107),
                testTag = "sens_bar_2x",
            )
            SensitivityBarCard(
                label = stringResource(R.string.sens_4x_scope),
                value = if (revealStarted) result.scope4x else 0,
                icon = Icons.Rounded.CenterFocusStrong,
                accentStart = Color(0xFFFF7A00),
                accentEnd = ElectricYellow,
                testTag = "sens_bar_4x",
            )
            SensitivityBarCard(
                label = stringResource(R.string.sens_sniper_scope),
                value = if (revealStarted) result.sniperScope else 0,
                icon = Icons.Rounded.FilterCenterFocus,
                accentStart = Color(0xFFFF9800),
                accentEnd = ElectricYellow,
                testTag = "sens_bar_sniper",
            )
            SensitivityBarCard(
                label = stringResource(R.string.sens_free_look),
                value = if (revealStarted) result.freeLook else 0,
                icon = Icons.Rounded.Visibility,
                accentStart = NeonOrange,
                accentEnd = Color(0xFFFFE042),
                testTag = "sens_bar_free_look",
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Hardware tuning header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Rounded.TouchApp,
                contentDescription = null,
                tint = ElectricYellow,
                modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = stringResource(R.string.hardware_tuning_title).uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                ),
                color = ElectricYellow,
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Two-column Fire Button Size & DPI cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            FireButtonCard(
                sizePercent = if (revealStarted) result.fireButtonSizePct else 0,
                modifier = Modifier.weight(1f),
            )
            DpiCard(
                dpiLabel = result.dpiValueLabel,
                dpiSubnote = result.dpiSubnote,
                modifier = Modifier.weight(1f),
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Pro aim note
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(ElectricYellow.copy(alpha = 0.08f))
                .border(1.dp, ElectricYellow.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Icon(
                imageVector = Icons.Rounded.Bolt,
                contentDescription = null,
                tint = ElectricYellow,
                modifier = Modifier
                    .padding(top = 1.dp)
                    .size(18.dp),
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = stringResource(R.string.pro_tip_title).uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = ElectricYellow,
                    ),
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = result.proTip,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextPrimary.copy(alpha = 0.88f),
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Action Buttons: Copy Settings & Reset / Check Another Phone
        val copyBg by animateColorAsState(
            targetValue = if (copyFeedbackActive) SuccessGreen else NeonOrange,
            label = "copy_btn_bg",
        )

        Button(
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                onCopyClick()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("copy_settings_button"),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = copyBg,
                contentColor = ObsidianBg,
            ),
            contentPadding = PaddingValues(horizontal = 20.dp),
        ) {
            Icon(
                imageVector = if (copyFeedbackActive) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                contentDescription = null,
                modifier = Modifier.size(19.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (copyFeedbackActive) {
                    stringResource(R.string.settings_copied)
                } else {
                    stringResource(R.string.copy_settings)
                },
                style = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 15.sp,
                    letterSpacing = 0.8.sp,
                ),
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onResetClick()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("reset_button"),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BorderSubtle),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = SurfaceDark,
                contentColor = TextPrimary,
            ),
        ) {
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = null,
                tint = ElectricYellow,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.reset_button),
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun PlaystyleSelectorRow(
    selected: Playstyle,
    onSelect: (Playstyle) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceDark)
            .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Playstyle.entries.forEach { style ->
            val isSelected = selected == style
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("playstyle_${style.name.lowercase()}"),
                shape = RoundedCornerShape(10.dp),
                color = if (isSelected) NeonOrange else Color.Transparent,
                onClick = { onSelect(style) },
            ) {
                Box(
                    modifier = Modifier
                        .height(40.dp)
                        .padding(horizontal = 6.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = style.label,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        ),
                        color = if (isSelected) ObsidianBg else TextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun SensitivityBarCard(
    label: String,
    value: Int,
    icon: ImageVector,
    accentStart: Color,
    accentEnd: Color,
    testTag: String,
) {
    val targetFraction = (value / 200f).coerceIn(0f, 1f)
    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing),
        label = "bar_fraction_$testTag",
    )
    val animatedValue by animateIntAsState(
        targetValue = value,
        animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing),
        label = "bar_value_$testTag",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceDark)
            .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp)
            .testTag(testTag),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(9.dp))
                        .background(SurfaceHighlight),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentStart,
                        modifier = Modifier.size(18.dp),
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = TextPrimary,
                )
            }

            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = animatedValue.toString(),
                    style = StatNumberStyle,
                    color = ElectricYellow,
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = stringResource(R.string.scale_suffix),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                    color = TextMuted,
                    modifier = Modifier.padding(bottom = 3.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Progress bar track with faint 50 / 100 / 150 tick marks
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(CircleShape)
                .background(SurfaceElevated),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedFraction)
                    .height(10.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(accentStart, accentEnd),
                        ),
                    ),
            )
            // Subtle quarter tick dividers
            Canvas(modifier = Modifier.fillMaxSize()) {
                val ticks = listOf(0.25f, 0.50f, 0.75f)
                ticks.forEach { t ->
                    val x = size.width * t
                    drawLine(
                        color = ObsidianBg.copy(alpha = 0.55f),
                        start = Offset(x, 0f),
                        end = Offset(x, size.height),
                        strokeWidth = 2f,
                    )
                }
            }
        }
    }
}

@Composable
private fun FireButtonCard(
    sizePercent: Int,
    modifier: Modifier = Modifier,
) {
    val animatedPct by animateIntAsState(
        targetValue = sizePercent,
        animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing),
        label = "fire_btn_pct",
    )
    val animatedScale by animateFloatAsState(
        targetValue = (sizePercent / 100f).coerceIn(0.32f, 0.65f),
        animationSpec = tween(durationMillis = 520, easing = FastOutSlowInEasing),
        label = "fire_btn_scale",
    )

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(NeonOrange.copy(alpha = 0.14f), SurfaceDark),
                ),
            )
            .border(1.dp, NeonOrange.copy(alpha = 0.45f), RoundedCornerShape(16.dp))
            .padding(14.dp)
            .testTag("fire_button_card"),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(
                imageVector = Icons.Rounded.PanToolAlt,
                contentDescription = null,
                tint = NeonOrange,
                modifier = Modifier.size(18.dp),
            )
            // Proportional circle indicator
            Box(
                modifier = Modifier.size(34.dp),
                contentAlignment = Alignment.Center,
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val outerRadius = size.minDimension / 2f
                    drawCircle(
                        color = BorderSubtle,
                        radius = outerRadius,
                        style = Stroke(width = 2.dp.toPx()),
                    )
                    val innerRadius = outerRadius * (animatedScale / 0.62f).coerceIn(0.45f, 0.92f)
                    drawCircle(
                        color = NeonOrange.copy(alpha = 0.28f),
                        radius = innerRadius,
                    )
                    drawCircle(
                        color = ElectricYellow,
                        radius = innerRadius,
                        style = Stroke(width = 1.5.dp.toPx()),
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "$animatedPct%",
            style = StatNumberLargeStyle,
            color = TextPrimary,
            maxLines = 1,
        )
        Text(
            text = stringResource(R.string.fire_button_label),
            style = MaterialTheme.typography.labelMedium,
            color = ElectricYellow,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Optimal drag arc sweet spot",
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
            color = TextSecondary,
            maxLines = 2,
        )
    }
}

@Composable
private fun DpiCard(
    dpiLabel: String,
    dpiSubnote: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(ElectricYellow.copy(alpha = 0.12f), SurfaceDark),
                ),
            )
            .border(1.dp, ElectricYellow.copy(alpha = 0.42f), RoundedCornerShape(16.dp))
            .padding(14.dp)
            .testTag("dpi_card"),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(
                imageVector = Icons.Rounded.Speed,
                contentDescription = null,
                tint = ElectricYellow,
                modifier = Modifier.size(18.dp),
            )
            Box(
                modifier = Modifier
                    .height(34.dp)
                    .padding(top = 6.dp),
                contentAlignment = Alignment.TopEnd,
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(SurfaceHighlight)
                        .padding(horizontal = 6.dp, vertical = 2.dp),
                ) {
                    Text(
                        text = "SAFE",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                        color = SuccessGreen,
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = dpiLabel,
            style = StatNumberLargeStyle.copy(
                fontSize = if (dpiLabel.length > 7) 21.sp else 26.sp,
                lineHeight = 32.sp,
            ),
            color = TextPrimary,
            maxLines = 1,
        )
        Text(
            text = stringResource(R.string.dpi_label),
            style = MaterialTheme.typography.labelMedium,
            color = NeonOrangeBright,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = dpiSubnote,
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
            color = TextSecondary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
