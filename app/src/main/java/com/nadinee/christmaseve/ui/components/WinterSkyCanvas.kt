package com.nadinee.christmaseve.ui.components

import android.provider.Settings
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
import com.nadinee.christmaseve.ui.theme.GoldAccent
import com.nadinee.christmaseve.ui.theme.GoldGlow
import com.nadinee.christmaseve.ui.theme.MilkyIvory
import kotlin.math.PI
import kotlin.math.floor
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

private data class Star(
    val x: Float,
    val y: Float,
    val radius: Float,
    val baseAlpha: Float,
    val speed: Float,
    val phase: Float,
    val isGold: Boolean,
)

private data class Snowflake(
    var x: Float,
    var y: Float,
    val radius: Float,
    val vy: Float,
    val vx: Float,
    var swayPhase: Float,
    val swaySpeed: Float,
    val alpha: Float,
)

private data class GoldParticle(
    val x: Float,
    var y: Float,
    val radius: Float,
    val vy: Float,
    val alpha: Float,
    var phase: Float,
)

@Composable
fun WinterSkyCanvas(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val density = LocalDensity.current.density
    val prefersReducedMotion = remember(context) {
        Settings.Global.getFloat(
            context.contentResolver,
            Settings.Global.ANIMATOR_DURATION_SCALE,
            1f,
        ) == 0f
    }

    var canvasSize by remember { mutableStateOf(IntSize.Zero) }
    var frameCounter by remember { mutableLongStateOf(0L) }

    val scene = remember(canvasSize, density) {
        val width = canvasSize.width.toFloat()
        val height = canvasSize.height.toFloat()
        if (width <= 0f || height <= 0f) {
            Triple(emptyList<Star>(), emptyList<Snowflake>(), emptyList<GoldParticle>())
        } else {
            val logicalWidth = width / density
            val logicalHeight = height / density
            val logicalArea = logicalWidth * logicalHeight
            val rng = Random(20261224)

            val starCount = min(110, floor(logicalArea / 7000f).toInt().coerceAtLeast(36))
            val stars = List(starCount) {
                Star(
                    x = rng.nextFloat() * width,
                    y = rng.nextFloat() * height * 0.85f,
                    radius = (0.6f + rng.nextFloat() * 1.4f) * density,
                    baseAlpha = 0.25f + rng.nextFloat() * 0.55f,
                    speed = 0.008f + rng.nextFloat() * 0.018f,
                    phase = rng.nextFloat() * (2f * PI.toFloat()),
                    isGold = rng.nextFloat() > 0.72f,
                )
            }

            val flakeCount = min(85, floor(logicalArea / 8500f).toInt().coerceAtLeast(28))
            val snowflakes = List(flakeCount) {
                Snowflake(
                    x = rng.nextFloat() * width,
                    y = rng.nextFloat() * height,
                    radius = (1.0f + rng.nextFloat() * 2.2f) * density,
                    vy = (0.25f + rng.nextFloat() * 0.55f) * density,
                    vx = (rng.nextFloat() - 0.5f) * 0.2f * density,
                    swayPhase = rng.nextFloat() * (2f * PI.toFloat()),
                    swaySpeed = 0.01f + rng.nextFloat() * 0.015f,
                    alpha = 0.25f + rng.nextFloat() * 0.5f,
                )
            }

            val particles = List(16) {
                GoldParticle(
                    x = width * (0.2f + rng.nextFloat() * 0.6f),
                    y = height * (0.18f + rng.nextFloat() * 0.55f),
                    radius = (1.0f + rng.nextFloat() * 1.6f) * density,
                    vy = (-0.08f - rng.nextFloat() * 0.14f) * density,
                    alpha = 0.15f + rng.nextFloat() * 0.35f,
                    phase = rng.nextFloat() * (2f * PI.toFloat()),
                )
            }

            Triple(stars, snowflakes, particles)
        }
    }

    LaunchedEffect(prefersReducedMotion, canvasSize) {
        if (prefersReducedMotion || canvasSize.width <= 0 || canvasSize.height <= 0) return@LaunchedEffect
        val width = canvasSize.width.toFloat()
        val height = canvasSize.height.toFloat()
        val (_, snowflakes, particles) = scene
        var lastFrameTime = 0L

        while (true) {
            withInfiniteAnimationFrameMillis { frameTimeMillis ->
                val dtScale = if (lastFrameTime == 0L) {
                    1f
                } else {
                    ((frameTimeMillis - lastFrameTime).coerceIn(1L, 50L)) / 16.6667f
                }
                lastFrameTime = frameTimeMillis

                for (i in particles.indices) {
                    val p = particles[i]
                    p.y += p.vy * dtScale
                    p.phase += 0.015f * dtScale
                    if (p.y < height * 0.1f) {
                        p.y = height * 0.72f
                    }
                }

                for (j in snowflakes.indices) {
                    val f = snowflakes[j]
                    f.swayPhase += f.swaySpeed * dtScale
                    f.y += f.vy * dtScale
                    f.x += (f.vx + sin(f.swayPhase) * 0.25f * density) * dtScale
                    if (f.y > height + 4f * density) {
                        f.y = -4f * density
                        f.x = Random.nextFloat() * width
                    }
                    if (f.x > width + 4f * density) f.x = -4f * density
                    if (f.x < -4f * density) f.x = width + 4f * density
                }

                frameCounter += 1L
            }
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .onSizeChanged { canvasSize = it },
    ) {
        val currentFrame = frameCounter
        val (stars, snowflakes, particles) = scene

        for (i in stars.indices) {
            val s = stars[i]
            val twinkle = if (prefersReducedMotion) {
                1f
            } else {
                0.6f + 0.4f * sin(currentFrame * s.speed + s.phase)
            }
            val color = if (s.isGold) GoldGlow else MilkyIvory
            drawCircle(
                color = color.copy(alpha = (s.baseAlpha * twinkle).coerceIn(0f, 1f)),
                radius = s.radius,
                center = Offset(s.x, s.y),
            )
        }

        for (k in particles.indices) {
            val p = particles[k]
            val pAlpha = (p.alpha * (0.65f + 0.35f * sin(p.phase))).coerceIn(0f, 1f)
            drawCircle(
                color = GoldAccent.copy(alpha = pAlpha),
                radius = p.radius,
                center = Offset(p.x, p.y),
            )
        }

        for (j in snowflakes.indices) {
            val f = snowflakes[j]
            drawCircle(
                color = MilkyIvory.copy(alpha = f.alpha),
                radius = f.radius,
                center = Offset(f.x, f.y),
            )
        }
    }
}
