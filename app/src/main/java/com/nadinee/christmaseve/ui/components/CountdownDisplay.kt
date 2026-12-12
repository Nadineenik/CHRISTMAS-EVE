package com.nadinee.christmaseve.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.nadinee.christmaseve.R
import com.nadinee.christmaseve.ui.theme.ChristmasTextTokens
import com.nadinee.christmaseve.ui.theme.DarkOutlineVariant
import com.nadinee.christmaseve.ui.theme.DarkSurfaceContainer
import com.nadinee.christmaseve.ui.theme.DarkSurfaceContainerLow
import com.nadinee.christmaseve.ui.theme.GoldAccent
import com.nadinee.christmaseve.ui.theme.GoldGlow
import com.nadinee.christmaseve.ui.theme.MilkyIvory
import kotlinx.coroutines.delay
import java.time.Duration
import java.time.LocalDateTime

data class CountdownState(
    val days: String,
    val hours: String,
    val minutes: String,
    val seconds: String,
    val isCelebration: Boolean,
)

private val DigitTickEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f)

private fun padTwoDigits(value: Long): String =
    if (value < 10L) "0$value" else value.toString()

fun computeCountdownState(now: LocalDateTime = LocalDateTime.now()): CountdownState {
    val target = LocalDateTime.of(now.year, 12, 24, 0, 0, 0)
    val duration = Duration.between(now, target)

    if (duration.isZero || duration.isNegative) {
        return CountdownState(
            days = "00",
            hours = "00",
            minutes = "00",
            seconds = "00",
            isCelebration = true,
        )
    }

    val totalSeconds = duration.seconds
    val days = totalSeconds / 86_400L
    val hours = (totalSeconds % 86_400L) / 3_600L
    val minutes = (totalSeconds % 3_600L) / 60L
    val seconds = totalSeconds % 60L

    return CountdownState(
        days = padTwoDigits(days),
        hours = padTwoDigits(hours),
        minutes = padTwoDigits(minutes),
        seconds = padTwoDigits(seconds),
        isCelebration = false,
    )
}

@Composable
fun CountdownDisplay(
    isExpandedWidth: Boolean,
    modifier: Modifier = Modifier,
    overrideState: CountdownState? = null,
) {
    var countdown by remember(overrideState) {
        mutableStateOf(overrideState ?: computeCountdownState())
    }

    LaunchedEffect(overrideState) {
        if (overrideState != null) {
            countdown = overrideState
            return@LaunchedEffect
        }
        while (true) {
            countdown = computeCountdownState()
            val millisUntilNextSecond = 1000L - (System.currentTimeMillis() % 1000L)
            delay(millisUntilNextSecond.coerceIn(50L, 1000L))
        }
    }

    Crossfade(
        targetState = countdown.isCelebration,
        animationSpec = tween(durationMillis = 450, easing = DigitTickEasing),
        label = "CountdownCelebrationCrossfade",
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = 384.dp)
            .semantics { liveRegion = LiveRegionMode.Polite },
    ) { isCelebration ->
        if (isCelebration) {
            CelebrationCard(isExpandedWidth = isExpandedWidth)
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Max),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                CountdownCard(
                    value = countdown.days,
                    label = stringResource(R.string.label_days),
                    isExpandedWidth = isExpandedWidth,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
                CountdownCard(
                    value = countdown.hours,
                    label = stringResource(R.string.label_hours),
                    isExpandedWidth = isExpandedWidth,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
                CountdownCard(
                    value = countdown.minutes,
                    label = stringResource(R.string.label_minutes),
                    isExpandedWidth = isExpandedWidth,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
                CountdownCard(
                    value = countdown.seconds,
                    label = stringResource(R.string.label_seconds),
                    isExpandedWidth = isExpandedWidth,
                    highlight = true,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
            }
        }
    }
}

@Composable
private fun CountdownCard(
    value: String,
    label: String,
    isExpandedWidth: Boolean,
    modifier: Modifier = Modifier,
    highlight: Boolean = false,
) {
    val density = LocalDensity.current
    val slideOffsetPx = remember(density) { with(density) { 3.dp.roundToPx() } }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = DarkSurfaceContainerLow.copy(alpha = 0.80f),
        border = BorderStroke(1.dp, DarkOutlineVariant.copy(alpha = 0.50f)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
        ) {
            AnimatedContent(
                targetState = value,
                transitionSpec = {
                    (fadeIn(
                        animationSpec = tween(durationMillis = 220, easing = DigitTickEasing),
                        initialAlpha = 0.45f,
                    ) + slideInVertically(
                        animationSpec = tween(durationMillis = 220, easing = DigitTickEasing),
                        initialOffsetY = { -slideOffsetPx },
                    )) togetherWith fadeOut(
                        animationSpec = tween(durationMillis = 100),
                    )
                },
                label = "DigitTick_$label",
            ) { currentDigit ->
                Text(
                    text = currentDigit,
                    style = if (isExpandedWidth) {
                        ChristmasTextTokens.MonoLarge
                    } else {
                        ChristmasTextTokens.MonoLargeMobile
                    },
                    color = if (highlight) GoldAccent else MilkyIvory,
                    maxLines = 1,
                )
            }

            Text(
                text = label,
                style = ChristmasTextTokens.LabelSmall,
                color = GoldGlow,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun CelebrationCard(
    isExpandedWidth: Boolean,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = DarkSurfaceContainer.copy(alpha = 0.75f),
        border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.45f)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
        ) {
            Text(
                text = stringResource(R.string.celebration_title),
                style = if (isExpandedWidth) {
                    ChristmasTextTokens.HeadlineLarge
                } else {
                    ChristmasTextTokens.HeadlineLargeMobile
                },
                color = GoldAccent,
                textAlign = TextAlign.Center,
            )
        }
    }
}
