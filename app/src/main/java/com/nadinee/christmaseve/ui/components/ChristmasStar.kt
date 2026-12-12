package com.nadinee.christmaseve.ui.components

import android.provider.Settings
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.nadinee.christmaseve.R
import com.nadinee.christmaseve.ui.theme.GoldAccent
import com.nadinee.christmaseve.ui.theme.GoldGlow
import com.nadinee.christmaseve.ui.theme.MilkyIvory

@Composable
fun ChristmasStar(
    modifier: Modifier = Modifier,
    size: Dp = 240.dp,
) {
    val context = LocalContext.current
    val prefersReducedMotion = remember(context) {
        Settings.Global.getFloat(
            context.contentResolver,
            Settings.Global.ANIMATOR_DURATION_SCALE,
            1f,
        ) == 0f
    }

    val infiniteTransition = rememberInfiniteTransition(label = "ChristmasStarGlow")

    val haloScale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "HaloScale",
    )

    val haloAlpha by infiniteTransition.animateFloat(
        initialValue = 0.55f,
        targetValue = 0.90f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "HaloAlpha",
    )

    val coreScale by infiniteTransition.animateFloat(
        initialValue = 1.00f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "CoreScale",
    )

    val coreAlpha by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.00f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "CoreAlpha",
    )

    val effectiveHaloScale = if (prefersReducedMotion) 1f else haloScale
    val effectiveHaloAlpha = if (prefersReducedMotion) 0.72f else haloAlpha
    val effectiveCoreScale = if (prefersReducedMotion) 1f else coreScale
    val effectiveCoreAlpha = if (prefersReducedMotion) 1f else coreAlpha

    val description = stringResource(R.string.star_content_description)

    Box(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center,
    ) {
        // Soft radial golden aura layers
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .scale(effectiveHaloScale)
                .alpha(effectiveHaloAlpha)
                .blur(32.dp)
                .background(
                    color = GoldAccent.copy(alpha = 0.20f),
                    shape = CircleShape,
                ),
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(40.dp)
                .scale(effectiveHaloScale)
                .alpha(effectiveHaloAlpha)
                .blur(20.dp)
                .background(
                    color = GoldGlow.copy(alpha = 0.25f),
                    shape = CircleShape,
                ),
        )

        // Minimalist geometric Bethlehem Christmas Star
        Canvas(modifier = Modifier.fillMaxSize()) {
            val unit = this.size.minDimension / 240f
            fun p(v: Float): Float = v * unit
            val center = Offset(p(120f), p(120f))

            // Outer soft halo ring
            scale(scale = effectiveHaloScale, pivot = center) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colorStops = arrayOf(
                            0.0f to GoldGlow.copy(alpha = 0.55f * effectiveHaloAlpha),
                            0.45f to GoldAccent.copy(alpha = 0.18f * effectiveHaloAlpha),
                            1.0f to Color.Transparent,
                        ),
                        center = center,
                        radius = p(96f),
                    ),
                    radius = p(96f),
                    center = center,
                )
            }

            // Fine celestial orbit ring
            drawCircle(
                color = GoldAccent.copy(alpha = 0.22f),
                radius = p(68f),
                center = center,
                style = Stroke(
                    width = p(0.75f),
                    pathEffect = PathEffect.dashPathEffect(
                        intervals = floatArrayOf(p(2f), p(6f)),
                        phase = 0f,
                    ),
                ),
            )

            // Diagonal minor star rays + Primary 4-point Bethlehem Star + Inner core
            scale(scale = effectiveCoreScale, pivot = center) {
                val minorRaysPath = Path().apply {
                    moveTo(p(120f), p(68f))
                    lineTo(p(127f), p(113f))
                    lineTo(p(172f), p(120f))
                    lineTo(p(127f), p(127f))
                    lineTo(p(120f), p(172f))
                    lineTo(p(113f), p(127f))
                    lineTo(p(68f), p(120f))
                    lineTo(p(113f), p(113f))
                    close()
                }
                rotate(degrees = 45f, pivot = center) {
                    drawPath(
                        path = minorRaysPath,
                        color = GoldAccent.copy(alpha = 0.45f * effectiveCoreAlpha),
                    )
                }

                val primaryStarPath = Path().apply {
                    moveTo(p(120f), p(26f))
                    lineTo(p(131f), p(104f))
                    lineTo(p(214f), p(120f))
                    lineTo(p(131f), p(136f))
                    lineTo(p(120f), p(214f))
                    lineTo(p(109f), p(136f))
                    lineTo(p(26f), p(120f))
                    lineTo(p(109f), p(104f))
                    close()
                }
                drawPath(
                    path = primaryStarPath,
                    brush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to MilkyIvory.copy(alpha = effectiveCoreAlpha),
                            0.45f to GoldGlow.copy(alpha = effectiveCoreAlpha),
                            1.0f to GoldAccent.copy(alpha = effectiveCoreAlpha),
                        ),
                        startY = p(24f),
                        endY = p(216f),
                    ),
                )

                // Crisp milky ivory inner core
                drawCircle(
                    color = MilkyIvory.copy(alpha = effectiveCoreAlpha),
                    radius = p(8f),
                    center = center,
                )
            }

            // Delicate accent sparkles
            drawCircle(
                color = GoldGlow.copy(alpha = 0.80f),
                radius = p(1.8f),
                center = Offset(p(64f), p(70f)),
            )
            drawCircle(
                color = MilkyIvory.copy(alpha = 0.70f),
                radius = p(1.4f),
                center = Offset(p(182f), p(78f)),
            )
            drawCircle(
                color = GoldAccent.copy(alpha = 0.75f),
                radius = p(1.6f),
                center = Offset(p(170f), p(176f)),
            )
            drawCircle(
                color = MilkyIvory.copy(alpha = 0.65f),
                radius = p(1.2f),
                center = Offset(p(72f), p(166f)),
            )
        }
    }
}
