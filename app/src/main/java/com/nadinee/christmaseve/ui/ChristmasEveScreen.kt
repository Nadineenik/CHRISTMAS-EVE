package com.nadinee.christmaseve.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nadinee.christmaseve.R
import com.nadinee.christmaseve.ui.components.ChristmasStar
import com.nadinee.christmaseve.ui.components.CountdownDisplay
import com.nadinee.christmaseve.ui.components.CountdownState
import com.nadinee.christmaseve.ui.components.WinterSkyCanvas
import com.nadinee.christmaseve.ui.theme.ChristmasEveTheme
import com.nadinee.christmaseve.ui.theme.ChristmasTextTokens
import com.nadinee.christmaseve.ui.theme.DarkOnSurfaceVariant
import com.nadinee.christmaseve.ui.theme.DarkSurface
import com.nadinee.christmaseve.ui.theme.GoldGlow
import com.nadinee.christmaseve.ui.theme.MilkyIvory
import com.nadinee.christmaseve.ui.theme.NightSkyBottom
import com.nadinee.christmaseve.ui.theme.NightSkyTop

@Composable
fun ChristmasEveScreen(
    modifier: Modifier = Modifier,
    previewCountdownState: CountdownState? = null,
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(DarkSurface),
    ) {
        val isExpandedWidth = maxWidth >= 640.dp

        // Full-bleed winter night sky canvas: twinkling stars, golden light particles & slow snowfall
        WinterSkyCanvas()

        // Vertical night sky gradient scrim + centered content column
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        0.0f to NightSkyTop.copy(alpha = 0.85f),
                        0.5f to DarkSurface.copy(alpha = 0.75f),
                        1.0f to NightSkyBottom.copy(alpha = 0.90f),
                    ),
                )
                .safeDrawingPadding()
                .padding(horizontal = 24.dp, vertical = 32.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                // Header
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 448.dp)
                        .padding(top = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = stringResource(R.string.header_title),
                        style = if (isExpandedWidth) {
                            ChristmasTextTokens.DisplayLarge
                        } else {
                            ChristmasTextTokens.DisplayLargeMobile
                        },
                        color = MilkyIvory,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = stringResource(R.string.header_subtitle),
                        style = ChristmasTextTokens.BodyMedium,
                        color = DarkOnSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                }

                // Central glowing Christmas star illustration
                ChristmasStar(
                    size = if (isExpandedWidth) 256.dp else 224.dp,
                    modifier = Modifier.padding(vertical = 16.dp),
                )

                // Live countdown grid or celebratory card
                CountdownDisplay(
                    isExpandedWidth = isExpandedWidth,
                    overrideState = previewCountdownState,
                )

                // Bottom festive phrase
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 448.dp)
                        .padding(top = 8.dp, bottom = 16.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = stringResource(R.string.footer_phrase),
                        style = ChristmasTextTokens.TitleMedium,
                        color = GoldGlow,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

@Preview(
    name = "Countdown Active",
    showBackground = true,
    widthDp = 390,
    heightDp = 844,
)
@Composable
private fun ChristmasEveCountdownPreview() {
    ChristmasEveTheme {
        ChristmasEveScreen(
            previewCountdownState = CountdownState(
                days = "11",
                hours = "22",
                minutes = "27",
                seconds = "59",
                isCelebration = false,
            ),
        )
    }
}

@Preview(
    name = "Celebration State",
    showBackground = true,
    widthDp = 390,
    heightDp = 844,
)
@Composable
private fun ChristmasEveCelebrationPreview() {
    ChristmasEveTheme {
        ChristmasEveScreen(
            previewCountdownState = CountdownState(
                days = "00",
                hours = "00",
                minutes = "00",
                seconds = "00",
                isCelebration = true,
            ),
        )
    }
}
