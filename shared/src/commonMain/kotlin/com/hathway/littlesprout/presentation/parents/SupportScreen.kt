package com.hathway.littlesprout.presentation.parents

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.img_back_button
import littlesprout.shared.generated.resources.littlesprout_support_landscape
import littlesprout.shared.generated.resources.littlesprout_support_version1
import org.jetbrains.compose.resources.painterResource

@Composable
fun SupportScreen(
    onBackClick: () -> Unit,
    onSupportClick: () -> Unit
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
            Res.drawable.littlesprout_support_landscape
        } else {
            Res.drawable.littlesprout_support_version1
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
            modifier = Modifier
                .align(Alignment.TopStart)
                .statusBarsPadding()
                .padding(
                    when {
                        isLargeTablet -> 32.dp
                        isTablet -> 24.dp
                        else -> 16.dp
                    }
                )
                .size(topButtonSize)
                .clickable { onBackClick() }
        )

        // 3. Bottom Support Button
        Button(
            onClick = onSupportClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF24713d)),
            shape = RoundedCornerShape(999.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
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
        ) {
            Text(
                text = "💚 Support the Developer",
                fontSize = when {
                    isLargeTablet -> 20.sp
                    isTablet -> 18.sp
                    else -> 16.sp
                },
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// ==========================================
// LANDSCAPE PREVIEWS (Mobile, Tablet, Large Tablet)
// ==========================================

@Preview
@Composable
private fun PreviewMobileLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 800.dp, height = 360.dp)) {
            SupportScreen(onBackClick = {}, onSupportClick = {})
        }
    }
}

@Preview
@Composable
private fun PreviewTabletLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 1280.dp, height = 800.dp)) {
            SupportScreen(onBackClick = {}, onSupportClick = {})
        }
    }
}

@Preview
@Composable
private fun PreviewLargeTabletLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 1366.dp, height = 1024.dp)) {
            SupportScreen(onBackClick = {}, onSupportClick = {})
        }
    }
}
