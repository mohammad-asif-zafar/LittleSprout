package com.hathway.littlesprout.presentation.parents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.img_back_button
import littlesprout.shared.generated.resources.littlesprout_thank_you_landscape
import littlesprout.shared.generated.resources.littlesprout_thank_you_portrait
import org.jetbrains.compose.resources.painterResource

@Composable
fun SupportSuccessScreen(
    onBackClick: () -> Unit, onAwesomeClick: () -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isLandscape = maxWidth > maxHeight
        val shortestSide = minOf(maxWidth, maxHeight)
        val isTablet = shortestSide >= 600.dp
        val isLargeTablet = shortestSide >= 840.dp

        val topButtonSize = when {
            isLargeTablet -> 80.dp
            isTablet -> 68.dp
            else -> 56.dp
        }

        val supportArt = if (isLandscape) {
            Res.drawable.littlesprout_thank_you_landscape
        } else {
            Res.drawable.littlesprout_thank_you_portrait
        }

        Image(
            painter = painterResource(supportArt),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        // 2. Top-Left Back Button
        Image(
            painter = painterResource(Res.drawable.img_back_button),
            contentDescription = "Back",
            modifier = Modifier.align(Alignment.TopStart).statusBarsPadding().padding(
                when {
                    isLargeTablet -> 32.dp
                    isTablet -> 24.dp
                    else -> 16.dp
                }
            ).size(topButtonSize).clickable { onBackClick() })

        // 3. Bottom Support Button
        GlossyGreenButton(
            text = "Awesome", // Or "Awesome!"
            showCheckmark = true,
            onClick = onBackClick,
            fontSize = when {
                isLargeTablet -> 20.sp
                isTablet -> 18.sp
                else -> 16.sp
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(
                    horizontal = if (isTablet) 32.dp else 20.dp,
                    vertical = when {
                        isLargeTablet -> 36.dp
                        isTablet -> 24.dp
                        else -> 16.dp
                    }
                )
                .widthIn(
                    max = when {
                        isLargeTablet -> 500.dp
                        isLandscape || isTablet -> 420.dp
                        else -> 600.dp
                    }
                )
                .fillMaxWidth()
                .height(
                    when {
                        isLargeTablet -> 68.dp
                        isTablet -> 60.dp
                        else -> 52.dp
                    }
                )
        )

    }
}

@Composable
fun GlossyGreenButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 18.sp,
    showCheckmark: Boolean = true
) {
    val mainGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF5ED433), // Bright lime green top
            Color(0xFF28A428), // Mid vibrant green
            Color(0xFF0E7C22)  // Deep emerald green bottom
        )
    )

    val topGlossGradient = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.45f),
            Color.White.copy(alpha = 0.0f)
        )
    )

    Box(
        modifier = modifier
            .shadow(elevation = 6.dp, shape = CircleShape)
            .clip(CircleShape)
            .background(mainGradient)
            .border(BorderStroke(2.dp, Color(0xFF0E691D)), CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        // Top Inner Glossy Highlight
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .fillMaxHeight(0.48f)
                .padding(horizontal = 6.dp, vertical = 2.dp)
                .clip(CircleShape)
                .background(topGlossGradient)
        )

        // Icon + Label
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            if (showCheckmark) {
                OutlinedCheckmark(modifier = Modifier.size((fontSize.value * 1.25f).dp))
                Spacer(modifier = Modifier.width(10.dp))
            }

            Text(
                text = text,
                style = TextStyle(
                    fontSize = fontSize,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    shadow = Shadow(
                        color = Color(0xFF0B5416),
                        offset = Offset(0f, 2f),
                        blurRadius = 3f
                    )
                )
            )
        }
    }
}

@Composable
private fun OutlinedCheckmark(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val path = Path().apply {
            moveTo(size.width * 0.18f, size.height * 0.54f)
            lineTo(size.width * 0.42f, size.height * 0.78f)
            lineTo(size.width * 0.84f, size.height * 0.26f)
        }
        // Dark green outer stroke
        drawPath(
            path = path,
            color = Color(0xFF0B5416),
            style = Stroke(
                width = size.minDimension * 0.26f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
        // White inner checkmark
        drawPath(
            path = path,
            color = Color.White,
            style = Stroke(
                width = size.minDimension * 0.15f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
    }
}


@Composable
private fun ThankYouCard(
    isTablet: Boolean,
    isLargeTablet: Boolean,
    isCompactLandscape: Boolean,
    onAwesomeClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
        shape = RoundedCornerShape(if (isTablet) 32.dp else 24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(
                horizontal = if (isTablet) 32.dp else 20.dp,
                vertical = if (isCompactLandscape) 14.dp else if (isTablet) 32.dp else 22.dp
            ), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Thank You!",
                fontSize = when {
                    isLargeTablet -> 38.sp
                    isTablet -> 34.sp
                    isCompactLandscape -> 22.sp
                    else -> 26.sp
                },
                fontWeight = FontWeight.Black,
                color = Color(0xFF24713d),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(if (isCompactLandscape) 2.dp else 4.dp))
            Text(
                text = "Your support means a lot! 💚",
                fontSize = when {
                    isLargeTablet -> 20.sp
                    isTablet -> 18.sp
                    isCompactLandscape -> 13.sp
                    else -> 15.sp
                },
                fontWeight = FontWeight.Bold,
                color = Color(0xFF24713d),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(if (isCompactLandscape) 6.dp else 10.dp))
            Text(
                text = "It helps us continue to create more fun, safe and meaningful learning experiences for children.",
                fontSize = when {
                    isLargeTablet -> 17.sp
                    isTablet -> 15.sp
                    isCompactLandscape -> 11.sp
                    else -> 13.sp
                },
                fontWeight = FontWeight.Medium,
                color = Color(0xFF59675c),
                textAlign = TextAlign.Center,
                lineHeight = if (isTablet) 22.sp else if (isCompactLandscape) 15.sp else 18.sp
            )
            Spacer(modifier = Modifier.height(if (isCompactLandscape) 12.dp else if (isTablet) 24.dp else 18.dp))
            Button(
                onClick = onAwesomeClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF24713d)),
                shape = RoundedCornerShape(999.dp),
                modifier = Modifier.fillMaxWidth().height(
                    when {
                        isLargeTablet -> 64.dp
                        isTablet -> 58.dp
                        isCompactLandscape -> 42.dp
                        else -> 50.dp
                    }
                )
            ) {
                Text(
                    "✓ Awesome!", fontSize = when {
                        isLargeTablet -> 20.sp
                        isTablet -> 18.sp
                        isCompactLandscape -> 14.sp
                        else -> 16.sp
                    }, fontWeight = FontWeight.Bold, color = Color.White
                )
            }
        }
    }
}

// ==========================================
// CMP PREVIEWS (Mobile, Tablet, Large Tablet)
// ==========================================
@Preview
@Composable
private fun PreviewMobilePortrait() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 360.dp, height = 800.dp)) {
            SupportSuccessScreen(onBackClick = {}, onAwesomeClick = {})
        }
    }
}

@Preview
@Composable
private fun PreviewMobileLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 800.dp, height = 360.dp)) {
            SupportSuccessScreen(onBackClick = {}, onAwesomeClick = {})
        }
    }
}

@Preview
@Composable
private fun PreviewTabletPortrait() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 800.dp, height = 1280.dp)) {
            SupportSuccessScreen(onBackClick = {}, onAwesomeClick = {})
        }
    }
}

@Preview
@Composable
private fun PreviewTabletLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 1280.dp, height = 800.dp)) {
            SupportSuccessScreen(onBackClick = {}, onAwesomeClick = {})
        }
    }
}

@Preview
@Composable
private fun PreviewLargeTabletLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 1366.dp, height = 1024.dp)) {
            SupportSuccessScreen(onBackClick = {}, onAwesomeClick = {})
        }
    }
}
