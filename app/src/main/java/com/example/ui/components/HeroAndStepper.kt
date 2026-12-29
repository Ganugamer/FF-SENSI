package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.ElectricYellow
import com.example.ui.theme.NeonOrange
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SurfaceDark
import com.example.ui.theme.SurfaceElevated
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun HeroBanner(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val heroRequest = remember(context) {
        ImageRequest.Builder(context)
            .data(R.drawable.img_hero_banner_1798570447989)
            .crossfade(true)
            .build()
    }
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_hero_banner_1798570447989)
    } else {
        null
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(148.dp)
            .clip(RoundedCornerShape(20.dp))
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        NeonOrange.copy(alpha = 0.55f),
                        BorderSubtle,
                        ElectricYellow.copy(alpha = 0.35f),
                    ),
                ),
                shape = RoundedCornerShape(20.dp),
            )
            .background(SurfaceDark),
    ) {
        AsyncImage(
            model = heroRequest,
            contentDescription = stringResource(R.string.hero_banner_cd),
            placeholder = previewPainter,
            error = previewPainter,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )

        // Left-side obsidian gradient scrim for crisp text legibility
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        0.0f to ObsidianBg.copy(alpha = 0.96f),
                        0.55f to ObsidianBg.copy(alpha = 0.80f),
                        1.0f to ObsidianBg.copy(alpha = 0.20f),
                    ),
                ),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(NeonOrange.copy(alpha = 0.16f))
                    .border(1.dp, NeonOrange.copy(alpha = 0.5f), RoundedCornerShape(50))
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Bolt,
                    contentDescription = null,
                    tint = ElectricYellow,
                    modifier = Modifier.size(13.dp),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = stringResource(R.string.hero_badge),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 10.sp,
                        letterSpacing = 0.9.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    color = ElectricYellow,
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.hero_title),
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontSize = 25.sp,
                    lineHeight = 27.sp,
                ),
                color = TextPrimary,
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = stringResource(R.string.hero_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                modifier = Modifier.fillMaxWidth(0.76f),
                maxLines = 2,
            )
        }
    }
}

@Composable
fun StepProgressIndicator(
    activeStep: Int,
    hasDevice: Boolean,
    hasRam: Boolean,
    modifier: Modifier = Modifier,
) {
    val line1Progress by animateFloatAsState(
        targetValue = if (hasDevice) 1f else 0f,
        animationSpec = spring(stiffness = 380f),
        label = "step_line_1",
    )
    val line2Progress by animateFloatAsState(
        targetValue = if (hasRam) 1f else 0f,
        animationSpec = spring(stiffness = 380f),
        label = "step_line_2",
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(SurfaceDark)
            .border(1.dp, BorderSubtle, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        StepNode(
            number = 1,
            label = stringResource(R.string.step_1_label),
            isActive = activeStep == 1,
            isCompleted = hasDevice,
        )

        StepConnector(
            progress = line1Progress,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp),
        )

        StepNode(
            number = 2,
            label = stringResource(R.string.step_2_label),
            isActive = activeStep == 2,
            isCompleted = hasRam,
        )

        StepConnector(
            progress = line2Progress,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp),
        )

        StepNode(
            number = 3,
            label = stringResource(R.string.step_3_label),
            isActive = activeStep == 3,
            isCompleted = false,
        )
    }
}

@Composable
private fun StepNode(
    number: Int,
    label: String,
    isActive: Boolean,
    isCompleted: Boolean,
) {
    val bgColor by animateColorAsState(
        targetValue = when {
            isCompleted -> SuccessGreen.copy(alpha = 0.16f)
            isActive -> NeonOrange
            else -> SurfaceElevated
        },
        label = "node_bg",
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            isCompleted -> SuccessGreen
            isActive -> ElectricYellow.copy(alpha = 0.85f)
            else -> BorderSubtle
        },
        label = "node_border",
    )
    val labelColor by animateColorAsState(
        targetValue = when {
            isCompleted -> SuccessGreen
            isActive -> TextPrimary
            else -> TextMuted
        },
        label = "node_label",
    )

    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(bgColor)
                .border(1.5.dp, borderColor, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            if (isCompleted) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    tint = SuccessGreen,
                    modifier = Modifier.size(14.dp),
                )
            } else {
                Text(
                    text = number.toString(),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = if (isActive) ObsidianBg else TextMuted,
                )
            }
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge.copy(fontSize = 12.sp),
            color = labelColor,
            maxLines = 1,
        )
    }
}

@Composable
private fun StepConnector(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .height(3.dp)
            .clip(CircleShape)
            .background(BorderSubtle),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .height(3.dp)
                .clip(CircleShape)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(SuccessGreen, NeonOrange, Color(0xFFFFD600)),
                    ),
                ),
        )
    }
}
