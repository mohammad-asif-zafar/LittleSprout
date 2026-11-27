/*
package com.hathway.littlesprout.presentation.alphabet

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.scale
import androidx.compose.foundation.layout.offset
import com.hathway.littlesprout.domain.model.AlphabetItem
import com.hathway.littlesprout.presentation.common_components.ColoredText
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.aa
import littlesprout.shared.generated.resources.icon_home
import littlesprout.shared.generated.resources.icon_repeat
import littlesprout.shared.generated.resources.img_alphabet_bg
import littlesprout.shared.generated.resources.img_apple
import littlesprout.shared.generated.resources.img_back_button
import littlesprout.shared.generated.resources.img_sweep_left
import littlesprout.shared.generated.resources.img_sweep_right
import org.jetbrains.compose.resources.painterResource

@Composable
fun AlphabetContent(
    currentItem: AlphabetItem,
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

    Box(
        modifier = Modifier.fillMaxSize()
            .pointerInput(currentItem) {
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
        Image(
            painter = painterResource(Res.drawable.img_alphabet_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(Res.drawable.img_back_button),
                    contentDescription = "Back",
                    modifier = Modifier.size(56.dp).clickable { onBackClick() })

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier.size(56.dp)
                            .clickable { currentItem.audio?.let { onPlaySoundClick(it) } } // Passes the string out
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

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.weight(1f).fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                AnimatedContent(
                    targetState = currentItem, transitionSpec = {
                        (fadeIn(animationSpec = tween(400)) + scaleIn(
                            initialScale = 0.88f, animationSpec = tween(400)
                        )) togetherWith (fadeOut(animationSpec = tween(300)) + scaleOut(
                            targetScale = 0.95f, animationSpec = tween(300)
                        ))
                    }, modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) { targetItem ->
                    val infiniteTransition = rememberInfiniteTransition(label = "AlphabetAnimations")
                    val bounceY by infiniteTransition.animateFloat(
                        initialValue = -6f,
                        targetValue = 6f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(900, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "ObjectBounce"
                    )
                    val sparkleScale by infiniteTransition.animateFloat(
                        initialValue = 0.8f,
                        targetValue = 1.2f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(700, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "SparkleScale"
                    )

                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        androidx.compose.material3.Text(
                            text = "✨",
                            fontSize = 24.sp,
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(start = 16.dp, top = 16.dp)
                                .scale(sparkleScale)
                        )
                        androidx.compose.material3.Text(
                            text = "⭐",
                            fontSize = 28.sp,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(end = 16.dp, top = 16.dp)
                                .scale(sparkleScale)
                        )

                        Column(
                            modifier = Modifier.fillMaxSize().padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Image(
                                painter = painterResource(targetItem.letterImage),
                                contentDescription = "Letter ${targetItem.letter}",
                                modifier = Modifier.height(110.dp).fillMaxWidth(),
                                contentScale = ContentScale.Fit
                            )

                            Image(
                                painter = painterResource(targetItem.objectImage),
                                contentDescription = targetItem.description,
                                modifier = Modifier
                                    .height(170.dp)
                                    .fillMaxWidth()
                                    .offset(y = bounceY.dp)
                                    .clip(RoundedCornerShape(16.dp)),
                                contentScale = ContentScale.Fit
                            )
                            Box(
                                modifier = Modifier.fillMaxWidth()
                                    .wrapContentHeight()
                                    .defaultMinSize(minHeight = 80.dp)
                                    .padding(bottom = 8.dp), contentAlignment = Alignment.Center
                            ) {
                                ColoredText(
                                    text = targetItem.description.uppercase()
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isPreviousEnabled) {
                    Image(
                        painter = painterResource(Res.drawable.img_sweep_left),
                        contentDescription = "Previous",
                        modifier = Modifier.size(72.dp).clickable { onPreviousClick() })
                } else {
                    Spacer(modifier = Modifier.size(72.dp))
                }

                if (isNextEnabled) {
                    Image(
                        painter = painterResource(Res.drawable.img_sweep_right),
                        contentDescription = "Next",
                        modifier = Modifier.size(72.dp).clickable { onNextClick() })
                } else {
                    Spacer(modifier = Modifier.size(72.dp))
                }
            }
        }
    }
}

@Preview
@Composable
fun AlphabetScreenPreview() {
    MaterialTheme {
        val mockItem = AlphabetItem(
            letter = "Aa",
            letterImage = Res.drawable.aa,
            objectImage = Res.drawable.img_apple,
            description = "A for Apple",
            audio = "a_apple"
        )

        AlphabetContent(
            currentItem = mockItem,
            isPreviousEnabled = false,
            isNextEnabled = true,
            onBackClick = {},
            onHomeClick = {},
            onPreviousClick = {},
            onNextClick = {},
            isPlaying = false,
            onPlaySoundClick = {},
        )
    }
}
*/
package com.hathway.littlesprout.presentation.alphabet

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hathway.littlesprout.domain.model.AlphabetItem
import com.hathway.littlesprout.presentation.common_components.ColoredText
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.aa
import littlesprout.shared.generated.resources.icon_repeat
import littlesprout.shared.generated.resources.img_alphabet_bg
import littlesprout.shared.generated.resources.img_apple
import littlesprout.shared.generated.resources.img_back_button
import littlesprout.shared.generated.resources.img_sweep_left
import littlesprout.shared.generated.resources.img_sweep_right
import org.jetbrains.compose.resources.painterResource

@Composable
fun AlphabetContent(
    currentItem: AlphabetItem,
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

        val outerPadding = if (isTablet) 24.dp else 16.dp
        val topButtonSize = if (isTablet) 68.dp else 56.dp
        val navButtonSize = if (isTablet) 84.dp else 68.dp
        val cardMaxWidth = when {
            isLandscape && isTablet -> 920.dp
            isLandscape -> 680.dp
            isTablet -> 620.dp
            else -> maxWidth
        }

        Image(
            painter = painterResource(Res.drawable.img_alphabet_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(
                horizontal = outerPadding, vertical = if (isLandscape) 12.dp else outerPadding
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

            // Main Flashcard
            Card(
                modifier = Modifier.weight(1f).widthIn(max = cardMaxWidth).fillMaxWidth()
                    .padding(vertical = 4.dp),
                shape = RoundedCornerShape(if (isTablet) 32.dp else 24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.92f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                AnimatedContent(
                    targetState = currentItem, transitionSpec = {
                        (fadeIn(animationSpec = tween(400)) + scaleIn(
                            initialScale = 0.88f, animationSpec = tween(400)
                        )) togetherWith (fadeOut(animationSpec = tween(300)) + scaleOut(
                            targetScale = 0.95f, animationSpec = tween(300)
                        ))
                    }, modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                ) { targetItem ->
                    val infiniteTransition =
                        rememberInfiniteTransition(label = "AlphabetAnimations")
                    val bounceY by infiniteTransition.animateFloat(
                        initialValue = -6f, targetValue = 6f, animationSpec = infiniteRepeatable(
                            animation = tween(900, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ), label = "ObjectBounce"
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
                            modifier = Modifier.align(Alignment.TopStart)
                                .padding(start = 16.dp, top = 16.dp).scale(sparkleScale)
                        )
                        Text(
                            text = "⭐",
                            fontSize = if (isTablet) 36.sp else 28.sp,
                            modifier = Modifier.align(Alignment.TopEnd)
                                .padding(end = 16.dp, top = 16.dp).scale(sparkleScale)
                        )

                        if (isLandscape) {
                            // Landscape: Larger right pane for the center object image
                            Row(
                                modifier = Modifier.fillMaxSize()
                                    .padding(horizontal = 24.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Column(
                                    modifier = Modifier.weight(0.85f).fillMaxHeight(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Image(
                                        painter = painterResource(targetItem.letterImage),
                                        contentDescription = "Letter ${targetItem.letter}",
                                        modifier = Modifier.height(if (isTablet) 150.dp else 96.dp)
                                            .fillMaxWidth(),
                                        contentScale = ContentScale.Fit
                                    )

                                    Spacer(modifier = Modifier.height(if (isTablet) 20.dp else 10.dp))

                                    Box(
                                        modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        ColoredText(text = targetItem.description.uppercase())
                                    }
                                }

                                Image(
                                    painter = painterResource(targetItem.objectImage),
                                    contentDescription = targetItem.description,
                                    modifier = Modifier.weight(1.35f).fillMaxHeight(0.92f)
                                        .offset(y = bounceY.dp).clip(RoundedCornerShape(16.dp)),
                                    contentScale = ContentScale.Fit
                                )
                            }
                        } else {
// Portrait: Center object image takes all remaining vertical space
                            Column(
                                modifier = Modifier.fillMaxSize().padding(
                                    horizontal = if (isTablet) 24.dp else 16.dp,
                                    vertical = if (isTablet) 24.dp else 16.dp
                                ),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(if (isTablet) 16.dp else 8.dp)
                            ) {
                                Image(
                                    painter = painterResource(targetItem.letterImage),
                                    contentDescription = "Letter ${targetItem.letter}",
                                    modifier = Modifier.height(if (isTablet) 140.dp else 96.dp)
                                        .fillMaxWidth(),
                                    contentScale = ContentScale.Fit
                                )
                                Image(
                                    painter = painterResource(targetItem.objectImage),
                                    contentDescription = targetItem.description,
                                    modifier = Modifier.weight(1f).fillMaxWidth()
                                        .padding(horizontal = 8.dp).offset(y = bounceY.dp)
                                        .clip(RoundedCornerShape(16.dp)),
                                    contentScale = ContentScale.Fit
                                )
                                Box(
                                    modifier = Modifier.fillMaxWidth().wrapContentHeight()
                                        .padding(bottom = 4.dp), contentAlignment = Alignment.Center
                                ) {
                                    ColoredText(text = targetItem.description.uppercase())
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(if (isLandscape) 8.dp else 12.dp))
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

private val previewMockItem = AlphabetItem(
    letter = "Aa",
    letterImage = Res.drawable.aa,
    objectImage = Res.drawable.img_apple,
    description = "A for Apple",
    audio = "a_apple"
)

@Preview(
    name = "1. Phone Portrait", widthDp = 360, heightDp = 800, showBackground = true
)
@Composable
fun AlphabetPhonePortraitPreview() {
    MaterialTheme {
        AlphabetContent(
            currentItem = previewMockItem,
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
fun AlphabetPhoneLandscapePreview() {
    MaterialTheme {
        AlphabetContent(
            currentItem = previewMockItem,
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
fun AlphabetTabletPortraitPreview() {
    MaterialTheme {
        AlphabetContent(
            currentItem = previewMockItem,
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
fun AlphabetTabletLandscapePreview() {
    MaterialTheme {
        AlphabetContent(
            currentItem = previewMockItem,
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
