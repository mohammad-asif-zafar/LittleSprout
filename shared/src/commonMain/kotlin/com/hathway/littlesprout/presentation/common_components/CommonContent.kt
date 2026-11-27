package com.hathway.littlesprout.presentation.common_components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.bird_hornbill
import littlesprout.shared.generated.resources.common_bg
import littlesprout.shared.generated.resources.common_card_bg
import littlesprout.shared.generated.resources.icon_repeat
import littlesprout.shared.generated.resources.img_back_button
import littlesprout.shared.generated.resources.img_sweep_left
import littlesprout.shared.generated.resources.img_sweep_right
import org.jetbrains.compose.resources.painterResource

@Composable
fun CommonContent(
    currentItem: CommonItem,
    isPreviousEnabled: Boolean,
    isNextEnabled: Boolean,
    isPlaying: Boolean,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    onPlaySoundClick: (String) -> Unit
) {
    var swipeOffset by remember { mutableStateOf(0f) }

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize().pointerInput(currentItem) {
            detectHorizontalDragGestures(onDragEnd = {
                if (swipeOffset > 150f && isPreviousEnabled) {
                    onPreviousClick()
                } else if (swipeOffset < -150f && isNextEnabled) {
                    onNextClick()
                }
                swipeOffset = 0f
            }, onHorizontalDrag = { change, dragAmount ->
                change.consume()
                swipeOffset += dragAmount
            })
        }) {
        val isLandscape = maxWidth > maxHeight
        val isTablet = minOf(maxWidth, maxHeight) >= 600.dp

        // Adaptive sizing tokens
        val outerPadding = if (isTablet) 24.dp else 16.dp
        val topButtonSize = if (isTablet) 68.dp else 56.dp
        val navButtonSize = if (isTablet) 88.dp else 68.dp
        val cardMaxWidth = when {
            isLandscape && isTablet -> 920.dp
            isLandscape -> 680.dp
            isTablet -> 620.dp
            else -> maxWidth
        }

        Image(
            painter = painterResource(Res.drawable.common_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(
                horizontal = outerPadding, vertical = if (isLandscape) 10.dp else outerPadding
            ), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(Res.drawable.img_back_button),
                    contentDescription = "Back",
                    modifier = Modifier.size(topButtonSize).clickable { onBackClick() })

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier.size(topButtonSize)
                            .clickable { currentItem.audio?.let { onPlaySoundClick(it) } }
                            .drawWithContent {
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
            }

            Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 12.dp))

            // Main Card Container
            Box(
                modifier = Modifier.weight(1f).widthIn(max = cardMaxWidth).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(Res.drawable.common_card_bg),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )

                AnimatedContent(
                    targetState = currentItem, transitionSpec = {
                        (fadeIn(animationSpec = tween(400)) + scaleIn(
                            initialScale = 0.88f, animationSpec = tween(400)
                        )) togetherWith (fadeOut(animationSpec = tween(300)) + scaleOut(
                            targetScale = 0.95f, animationSpec = tween(300)
                        ))
                    }, modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) { targetItem ->
                    val infiniteTransition = rememberInfiniteTransition(label = "CommonAnimations")
                    val bounceY by infiniteTransition.animateFloat(
                        initialValue = -6f, targetValue = 6f, animationSpec = infiniteRepeatable(
                            animation = tween(900, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ), label = "CommonBounce"
                    )
                    val sparkleScale by infiniteTransition.animateFloat(
                        initialValue = 0.8f, targetValue = 1.2f, animationSpec = infiniteRepeatable(
                            animation = tween(700, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ), label = "SparkleScale"
                    )

                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "✨",
                            fontSize = if (isTablet) 32.sp else 24.sp,
                            modifier = Modifier.align(Alignment.TopStart).padding(
                                start = if (isTablet) 28.dp else 20.dp,
                                top = if (isTablet) 24.dp else 18.dp
                            ).scale(sparkleScale)
                        )
                        Text(
                            text = "⭐",
                            fontSize = if (isTablet) 36.sp else 28.sp,
                            modifier = Modifier.align(Alignment.TopEnd).padding(
                                end = if (isTablet) 28.dp else 20.dp,
                                top = if (isTablet) 24.dp else 18.dp
                            ).scale(sparkleScale)
                        )

                        if (isLandscape) {
                            // Landscape: Label on the left, large bouncing illustration on the right
                            Row(
                                modifier = Modifier.fillMaxSize().padding(
                                    horizontal = if (isTablet) 36.dp else 28.dp,
                                    vertical = if (isTablet) 20.dp else 14.dp
                                ),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier.weight(0.75f).wrapContentHeight(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    ColoredText(
                                        text = targetItem.description.uppercase()
                                    )
                                }
                                Box(
                                    modifier = Modifier.weight(1.45f).fillMaxHeight(0.92f)
                                        .offset(y = bounceY.dp), contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(targetItem.objectImage),
                                        contentDescription = targetItem.description,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Fit
                                    )
                                }
                            }
                        } else {
// Portrait: Large center illustration with label underneath
                            Column(
                                modifier = Modifier.fillMaxSize().padding(
                                    horizontal = if (isTablet) 32.dp else 22.dp,
                                    vertical = if (isTablet) 28.dp else 20.dp
                                ),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(if (isTablet) 16.dp else 10.dp)
                            ) {
                                Spacer(modifier = Modifier.height(if (isTablet) 12.dp else 6.dp))
                                Box(
                                    modifier = Modifier.weight(1f).fillMaxWidth()
                                        .offset(y = bounceY.dp), contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(targetItem.objectImage),
                                        contentDescription = targetItem.description,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Fit
                                    )
                                }
                                Box(
                                    modifier = Modifier.fillMaxWidth().wrapContentHeight()
                                        .padding(bottom = 6.dp), contentAlignment = Alignment.Center
                                ) {
                                    ColoredText(
                                        text = targetItem.description.uppercase()
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 14.dp))
// Bottom Navigation Arrows
            Row(
                modifier = Modifier.widthIn(max = cardMaxWidth).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isPreviousEnabled) {
                    Image(
                        painter = painterResource(Res.drawable.img_sweep_left),
                        contentDescription = "Previous",
                        modifier = Modifier.size(navButtonSize).clickable { onPreviousClick() })
                } else {
                    Spacer(modifier = Modifier.size(navButtonSize))
                }
                if (isNextEnabled) {
                    Image(
                        painter = painterResource(Res.drawable.img_sweep_right),
                        contentDescription = "Next",
                        modifier = Modifier.size(navButtonSize).clickable { onNextClick() })
                } else {
                    Spacer(modifier = Modifier.size(navButtonSize))
                }
            }
        }
    }
}

private val previewMockCommonItem = CommonItem(
    letter = "Pp",
    letterImage = Res.drawable.bird_hornbill,
    objectImage = Res.drawable.bird_hornbill,
    description = "Hornbill",
    audio = "hornbill"
)

@Preview(
    name = "1. Phone Portrait", widthDp = 360, heightDp = 800, showBackground = true
)
@Composable
fun CommonContentPhonePortraitPreview() {
    MaterialTheme {
        CommonContent(
            currentItem = previewMockCommonItem,
            isPreviousEnabled = true,
            isNextEnabled = true,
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
fun CommonContentPhoneLandscapePreview() {
    MaterialTheme {
        CommonContent(
            currentItem = previewMockCommonItem,
            isPreviousEnabled = true,
            isNextEnabled = true,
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
fun CommonContentTabletPortraitPreview() {
    MaterialTheme {
        CommonContent(
            currentItem = previewMockCommonItem,
            isPreviousEnabled = true,
            isNextEnabled = true,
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
fun CommonContentTabletLandscapePreview() {
    MaterialTheme {
        CommonContent(
            currentItem = previewMockCommonItem,
            isPreviousEnabled = true,
            isNextEnabled = true,
            isPlaying = true,
            onBackClick = {},
            onHomeClick = {},
            onPreviousClick = {},
            onNextClick = {},
            onPlaySoundClick = {})
    }
}