package com.hathway.littlesprout.presentation.animals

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hathway.littlesprout.domain.model.AnimalItem
import com.hathway.littlesprout.presentation.common_components.ColoredText
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.animal_bg
import littlesprout.shared.generated.resources.icon_repeat
import littlesprout.shared.generated.resources.img_back_button
import littlesprout.shared.generated.resources.img_cat
import littlesprout.shared.generated.resources.img_sweep_left
import littlesprout.shared.generated.resources.img_sweep_right
import org.jetbrains.compose.resources.painterResource

@Composable
fun AnimalsContent(
    currentItem: AnimalItem,
    currentIndex: Int,
    totalItemsCount: Int,
    isPlaying: Boolean,
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    onPlaySoundClick: () -> Unit
) {
    var swipeOffset by remember { mutableStateOf(0f) }

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize().pointerInput(currentIndex) {
            detectHorizontalDragGestures(onDragEnd = {
                if (swipeOffset > 150f && currentIndex > 0) {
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
        val isLandscape = maxWidth > maxHeight
        val isTablet = minOf(maxWidth, maxHeight) >= 600.dp

        // Adaptive sizing tokens
        val outerPadding = if (isTablet) 24.dp else 16.dp
        val topButtonSize = if (isTablet) 68.dp else 56.dp
        val navButtonSize = if (isTablet) 84.dp else 64.dp
        val cardCornerRadius = if (isTablet) 36.dp else 28.dp
        val cardMaxWidth = when {
            isLandscape && isTablet -> 920.dp
            isLandscape -> 680.dp
            isTablet -> 620.dp
            else -> maxWidth
        }

        Image(
            painter = painterResource(Res.drawable.animal_bg),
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
                modifier = Modifier.fillMaxWidth(),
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
                        modifier = Modifier.size(topButtonSize).clickable { onPlaySoundClick() }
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

            // Main Animal Flashcard
            Box(
                modifier = Modifier.weight(1f).widthIn(max = cardMaxWidth).fillMaxWidth()
                    .clip(RoundedCornerShape(cardCornerRadius))
                    .background(Color.White.copy(alpha = 0.92f))
            ) {
                AnimatedContent(
                    targetState = currentItem, transitionSpec = {
                        (fadeIn(animationSpec = tween(400)) + scaleIn(
                            initialScale = 0.85f, animationSpec = tween(400)
                        )) togetherWith (fadeOut(animationSpec = tween(300)) + scaleOut(
                            targetScale = 0.95f, animationSpec = tween(300)
                        ))
                    }, modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) { targetAnimal ->
                    val infiniteTransition = rememberInfiniteTransition(label = "AnimalAnimations")
                    val bounceY by infiniteTransition.animateFloat(
                        initialValue = -6f, targetValue = 6f, animationSpec = infiniteRepeatable(
                            animation = tween(900, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ), label = "AnimalBounce"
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
                            fontSize = if (isTablet) 32.sp else 26.sp,
                            modifier = Modifier.align(Alignment.TopStart)
                                .padding(start = 20.dp, top = 16.dp).scale(sparkleScale)
                        )
                        Text(
                            text = "⭐",
                            fontSize = if (isTablet) 36.sp else 30.sp,
                            modifier = Modifier.align(Alignment.TopEnd)
                                .padding(end = 20.dp, top = 16.dp).scale(sparkleScale)
                        )

                        if (isLandscape) {
                            // Landscape: Name on the left, large bouncing animal on the right
                            Row(
                                modifier = Modifier.fillMaxSize()
                                    .padding(horizontal = 28.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier.weight(0.75f).wrapContentHeight(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    ColoredText(
                                        text = targetAnimal.name.uppercase()
                                    )
                                }
                                Box(
                                    modifier = Modifier.weight(1.45f).fillMaxHeight(0.92f)
                                        .offset(y = bounceY.dp), contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(targetAnimal.image),
                                        contentDescription = targetAnimal.name,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Fit
                                    )
                                }
                            }
                        } else {
// Portrait: Large center animal image with name underneath
                            Column(
                                modifier = Modifier.fillMaxSize().padding(
                                    horizontal = if (isTablet) 28.dp else 16.dp,
                                    vertical = if (isTablet) 24.dp else 16.dp
                                ),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(if (isTablet) 16.dp else 10.dp)
                            ) {
                                Spacer(modifier = Modifier.height(if (isTablet) 12.dp else 4.dp))
                                Box(
                                    modifier = Modifier.weight(1f).fillMaxWidth()
                                        .padding(horizontal = 8.dp).offset(y = bounceY.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Image(
                                        painter = painterResource(targetAnimal.image),
                                        contentDescription = targetAnimal.name,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Fit
                                    )
                                }
                                Box(
                                    modifier = Modifier.fillMaxWidth().wrapContentHeight()
                                        .padding(bottom = 6.dp), contentAlignment = Alignment.Center
                                ) {
                                    ColoredText(
                                        text = targetAnimal.name.uppercase()
                                    )
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 14.dp))
// Bottom Navigation and Badge Row
            Row(
                modifier = Modifier.widthIn(max = cardMaxWidth).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (currentIndex > 0) {
                    Image(
                        painter = painterResource(Res.drawable.img_sweep_left),
                        contentDescription = "Previous",
                        modifier = Modifier.size(navButtonSize).clickable { onPreviousClick() })
                } else {
                    Spacer(modifier = Modifier.size(navButtonSize))
                }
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
                Image(
                    painter = painterResource(Res.drawable.img_sweep_right),
                    contentDescription = "Next",
                    modifier = Modifier.size(navButtonSize).clickable { onNextClick() })
            }
        }
    }
}

private val previewMockAnimal = AnimalItem(
    name = "Cat", image = Res.drawable.img_cat
)

@Preview(
    name = "1. Phone Portrait", widthDp = 360, heightDp = 800, showBackground = true
)
@Composable
fun AnimalsPhonePortraitPreview() {
    MaterialTheme {
        AnimalsContent(
            currentItem = previewMockAnimal,
            currentIndex = 1,
            totalItemsCount = 5,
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
fun AnimalsPhoneLandscapePreview() {
    MaterialTheme {
        AnimalsContent(
            currentItem = previewMockAnimal,
            currentIndex = 1,
            totalItemsCount = 5,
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
fun AnimalsTabletPortraitPreview() {
    MaterialTheme {
        AnimalsContent(
            currentItem = previewMockAnimal,
            currentIndex = 1,
            totalItemsCount = 5,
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
fun AnimalsTabletLandscapePreview() {
    MaterialTheme {
        AnimalsContent(
            currentItem = previewMockAnimal,
            currentIndex = 1,
            totalItemsCount = 5,
            isPlaying = true,
            onBackClick = {},
            onHomeClick = {},
            onPreviousClick = {},
            onNextClick = {},
            onPlaySoundClick = {})
    }
}