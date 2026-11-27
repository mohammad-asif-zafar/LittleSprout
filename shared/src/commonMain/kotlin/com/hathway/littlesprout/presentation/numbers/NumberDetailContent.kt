package com.hathway.littlesprout.presentation.numbers

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hathway.littlesprout.domain.model.NumberItem
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.icon_home
import littlesprout.shared.generated.resources.icon_repeat
import littlesprout.shared.generated.resources.img_back_button
import littlesprout.shared.generated.resources.img_hand_two
import littlesprout.shared.generated.resources.img_number_item
import littlesprout.shared.generated.resources.img_sweep_left
import littlesprout.shared.generated.resources.img_sweep_right
import littlesprout.shared.generated.resources.img_two
import org.jetbrains.compose.resources.painterResource

@Composable
fun NumberDetailContent(
    currentItem: NumberItem,
    selectedIndex: Int,
    totalItemsCount: Int,
    isPlaying: Boolean,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    onPlaySoundClick: () -> Unit
) {
    var swipeOffset by remember { mutableStateOf(0f) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isLandscape = maxWidth > maxHeight
        val isTablet = minOf(maxWidth, maxHeight) >= 600.dp

        // Adaptive sizing tokens
        val outerPadding = if (isTablet) 24.dp else 16.dp
        val topButtonSize = if (isTablet) 68.dp else 56.dp
        val navButtonSize = if (isTablet) 84.dp else 64.dp
        val cardAudioButtonSize = if (isTablet) 68.dp else 54.dp
        val cardCornerRadius = if (isTablet) 36.dp else 28.dp
        val cardMaxWidth = when {
            isLandscape && isTablet -> 920.dp
            isLandscape -> 680.dp
            isTablet -> 620.dp
            else -> maxWidth
        }

        // Background Image
        Image(
            painter = painterResource(Res.drawable.img_number_item),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Main Layout
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(
                horizontal = outerPadding, vertical = if (isLandscape) 10.dp else outerPadding
            ), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(Res.drawable.img_back_button),
                    contentDescription = "Back",
                    modifier = Modifier.size(topButtonSize).clickable { onBackClick() })

                Image(
                    painter = painterResource(Res.drawable.icon_home),
                    contentDescription = "Home",
                    modifier = Modifier.size(topButtonSize).clickable { onHomeClick() })
            }

            Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 12.dp))

            // Main White Card Container with Swipe Support
            Box(
                modifier = Modifier.weight(1f).widthIn(max = cardMaxWidth).fillMaxWidth()
                    .clip(RoundedCornerShape(cardCornerRadius))
                    .background(Color.White.copy(alpha = 0.92f)).pointerInput(currentItem) {
                        detectHorizontalDragGestures(onDragEnd = {
                            if (swipeOffset > 150f && selectedIndex > 0) {
                                onPreviousClick()
                            } else if (swipeOffset < -150f) {
                                onNextClick()
                            }
                            swipeOffset = 0f
                        }, onHorizontalDrag = { change, dragAmount ->
                            change.consume()
                            swipeOffset += dragAmount
                        })
                    }) {
                // Core Card Content Layout with Toddler Animations
                AnimatedContent(
                    targetState = currentItem, transitionSpec = {
                        (fadeIn(animationSpec = tween(400)) + scaleIn(
                            initialScale = 0.88f, animationSpec = tween(400)
                        )) togetherWith (fadeOut(animationSpec = tween(300)) + scaleOut(
                            targetScale = 0.95f, animationSpec = tween(300)
                        ))
                    }, modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) { targetItem ->
                    val infiniteTransition = rememberInfiniteTransition(label = "DetailAnimations")

                    val numberYOffset by infiniteTransition.animateFloat(
                        initialValue = -8f, targetValue = 8f, animationSpec = infiniteRepeatable(
                            animation = tween(900, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ), label = "NumberBounce"
                    )

                    val handScale by infiniteTransition.animateFloat(
                        initialValue = 0.95f,
                        targetValue = 1.05f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(750, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "HandScale"
                    )

                    val sparkleScale by infiniteTransition.animateFloat(
                        initialValue = 0.8f, targetValue = 1.2f, animationSpec = infiniteRepeatable(
                            animation = tween(600, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ), label = "SparkleScale"
                    )

                    val annotatedString = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                color = Color(0xFFFF5252), fontWeight = FontWeight.Bold
                            )
                        ) {
                            append(targetItem.name)
                        }
                        withStyle(
                            style = SpanStyle(
                                color = Color(0xFF1565C0), fontWeight = FontWeight.Bold
                            )
                        ) {
                            append(" finger")
                            if (targetItem.value != 1) append("s")
                        }
                    }

                    Box(
                        modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                    ) {
                        // Decorative Sparkles positioned clear of the TopEnd audio button
                        Text(
                            text = "✨",
                            fontSize = if (isTablet) 32.sp else 24.sp,
                            modifier = Modifier.align(Alignment.TopStart)
                                .padding(start = 20.dp, top = 16.dp).scale(sparkleScale)
                        )
                        Text(
                            text = "⭐",


                            fontSize = if (isTablet) 34.sp else 26.sp,
                            modifier = Modifier.align(Alignment.BottomStart)
                                .padding(start = 20.dp, bottom = 16.dp).scale(sparkleScale)
                        )
                        if (isLandscape) {
// Landscape: Side-by-side layout with large counting fingers graphic
                            Row(
                                modifier = Modifier.fillMaxSize().padding(
                                    start = if (isTablet) 32.dp else 24.dp,
                                    end = if (isTablet) 76.dp else 64.dp,
                                    top = 12.dp,
                                    bottom = 12.dp
                                ),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Column(
                                    modifier = Modifier.weight(0.85f).fillMaxHeight(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Image(
                                        painter = painterResource(targetItem.gridImage),
                                        contentDescription = targetItem.name,
                                        modifier = Modifier.size(if (isTablet) 160.dp else 104.dp)
                                            .offset(y = numberYOffset.dp),
                                        contentScale = ContentScale.Fit
                                    )
                                    Spacer(modifier = Modifier.height(if (isTablet) 20.dp else 10.dp))
                                    Text(
                                        text = annotatedString,
                                        fontSize = if (isTablet) 34.sp else 24.sp
                                    )
                                }
                                Image(
                                    painter = painterResource(targetItem.detailImage),
                                    contentDescription = targetItem.fingerText,
                                    modifier = Modifier.weight(1.35f).fillMaxHeight(0.90f)
                                        .scale(handScale),
                                    contentScale = ContentScale.Fit
                                )
                            }
                        } else {
// Portrait: Vertical layout with expanded center counting fingers graphic
                            Column(
                                modifier = Modifier.fillMaxSize().padding(
                                    horizontal = if (isTablet) 28.dp else 16.dp,
                                    vertical = if (isTablet) 24.dp else 16.dp
                                ),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(if (isTablet) 16.dp else 8.dp)
                            ) {
                                Image(
                                    painter = painterResource(targetItem.gridImage),
                                    contentDescription = targetItem.name,
                                    modifier = Modifier.size(if (isTablet) 150.dp else 104.dp)
                                        .offset(y = numberYOffset.dp),
                                    contentScale = ContentScale.Fit
                                )
                                Image(
                                    painter = painterResource(targetItem.detailImage),
                                    contentDescription = targetItem.fingerText,
                                    modifier = Modifier.weight(1f).fillMaxWidth()
                                        .padding(horizontal = 8.dp).scale(handScale),
                                    contentScale = ContentScale.Fit
                                )
                                Text(
                                    text = annotatedString,
                                    fontSize = if (isTablet) 36.sp else 26.sp,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                            }
                        }
                    }
                }
// Audio / Repeat Button (Top Right of Card)
                Box(
                    modifier = Modifier.align(Alignment.TopEnd)
                        .padding(if (isTablet) 20.dp else 14.dp).size(cardAudioButtonSize)
                        .clickable { onPlaySoundClick() }.drawWithContent {
                            drawContent()
                            if (!isPlaying) {
                                drawLine(
                                    color = Color.Red,
                                    start = Offset(size.width * 0.25f, size.height * 0.25f),
                                    end = Offset(size.width * 0.75f, size.height * 0.75f),
                                    strokeWidth = 4.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                            }
                        }, contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(Res.drawable.icon_repeat),
                        contentDescription = if (isPlaying) "Stop Audio" else "Play Audio",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
            Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 14.dp))
// Bottom Navigation and Badge Row
            Row(
                modifier = Modifier.widthIn(max = cardMaxWidth).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
// Left Arrow
                if (selectedIndex > 0) {
                    Image(
                        painter = painterResource(Res.drawable.img_sweep_left),
                        contentDescription = "Previous",
                        modifier = Modifier.size(navButtonSize).clickable { onPreviousClick() })
                } else {
                    Spacer(modifier = Modifier.size(navButtonSize))
                }
// Center Bottom Badge
                val badgeStarScale by rememberInfiniteTransition(label = "BadgeStar").animateFloat(
                    initialValue = 0.9f, targetValue = 1.2f, animationSpec = infiniteRepeatable(
                        animation = tween(700, easing = FastOutSlowInEasing),
                        repeatMode = RepeatMode.Reverse
                    ), label = "StarScale"
                )
                Surface(
                    modifier = Modifier.height(if (isTablet) 64.dp else 52.dp),
                    shape = RoundedCornerShape(32.dp),
                    color = Color.White,
                    shadowElevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = if (isTablet) 28.dp else 18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Great job!",
                            fontSize = if (isTablet) 24.sp else 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1E88E5)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "⭐",
                            fontSize = if (isTablet) 26.sp else 20.sp,
                            modifier = Modifier.scale(badgeStarScale)
                        )
                    }
                }
// Right Arrow
                Image(
                    painter = painterResource(Res.drawable.img_sweep_right),
                    contentDescription = "Next",
                    modifier = Modifier.size(navButtonSize).clickable { onNextClick() })
            }
        }
    }
}

private val previewMockNumberItem = NumberItem(
    value = 2,
    name = "Two",
    gridImage = Res.drawable.img_two,
    detailImage = Res.drawable.img_hand_two,
    fingerText = "Two fingers",
    soundRes = "audio_two.mp3"
)

@Preview(
    name = "1. Phone Portrait", widthDp = 360, heightDp = 800, showBackground = true
)
@Composable
fun NumberDetailPhonePortraitPreview() {
    MaterialTheme {
        NumberDetailContent(
            currentItem = previewMockNumberItem,
            selectedIndex = 1,
            totalItemsCount = 10,
            isPlaying = false,
            onBackClick = {},
            onHomeClick = {},
            onPreviousClick = {},
            onNextClick = {},
            onPlaySoundClick = {})
    }
}

@Preview(
    name = "2. Phone Landscape", widthDp = 800, heightDp = 360, showBackground = true
)
@Composable
fun NumberDetailPhoneLandscapePreview() {
    MaterialTheme {
        NumberDetailContent(
            currentItem = previewMockNumberItem,
            selectedIndex = 1,
            totalItemsCount = 10,
            isPlaying = true,
            onBackClick = {},
            onHomeClick = {},
            onPreviousClick = {},
            onNextClick = {},
            onPlaySoundClick = {})
    }
}

@Preview(
    name = "3. Tablet Portrait", widthDp = 800, heightDp = 1280, showBackground = true
)
@Composable
fun NumberDetailTabletPortraitPreview() {
    MaterialTheme {
        NumberDetailContent(
            currentItem = previewMockNumberItem,
            selectedIndex = 1,
            totalItemsCount = 10,
            isPlaying = false,
            onBackClick = {},
            onHomeClick = {},
            onPreviousClick = {},
            onNextClick = {},
            onPlaySoundClick = {})
    }
}

@Preview(
    name = "4. Tablet Landscape", widthDp = 1280, heightDp = 800, showBackground = true
)
@Composable
fun NumberDetailTabletLandscapePreview() {
    MaterialTheme {
        NumberDetailContent(
            currentItem = previewMockNumberItem,
            selectedIndex = 1,
            totalItemsCount = 10,
            isPlaying = true,
            onBackClick = {},
            onHomeClick = {},
            onPreviousClick = {},
            onNextClick = {},
            onPlaySoundClick = {})
    }
}