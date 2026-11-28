package com.hathway.littlesprout.presentation.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hathway.littlesprout.domain.model.DashboardItem
import com.hathway.littlesprout.presentation.util.CategoryConstants
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.icon_animals
import littlesprout.shared.generated.resources.icon_birds
import littlesprout.shared.generated.resources.icon_doctor
import littlesprout.shared.generated.resources.icon_fruits
import littlesprout.shared.generated.resources.icon_head
import littlesprout.shared.generated.resources.icon_tyrannosaurus
import littlesprout.shared.generated.resources.icon_vehicle
import littlesprout.shared.generated.resources.img_alphabet
import littlesprout.shared.generated.resources.img_colors
import littlesprout.shared.generated.resources.img_number
import littlesprout.shared.generated.resources.img_shapes
import littlesprout.shared.generated.resources.img_songs
import littlesprout.shared.generated.resources.littlesprout_landscape_background
import littlesprout.shared.generated.resources.littlesprout_portrait_background
import org.jetbrains.compose.resources.painterResource


@Composable
fun DashboardContent(
    items: List<DashboardItem>,
    onAnimalsClick: () -> Unit,
    onAlphabetClick: () -> Unit,
    onNumbersClick: () -> Unit,
    onColorsClick: () -> Unit,
    onShapesClick: () -> Unit,
    onMusicClick: () -> Unit,
    onFruitsClick: () -> Unit,
    onBirdsClick: () -> Unit,
    onVehicleClick: () -> Unit,
    onBodyPartsClick: () -> Unit,
    onProfessionalsClick: () -> Unit,
    onDinosaursClick: () -> Unit,
    onBannerClick: () -> Unit,
    onGoalClick: () -> Unit,
    onLetsGoClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isLandscape = maxWidth > maxHeight
        val screenHeight = maxHeight
        val screenWidth = maxWidth
        val bgResource = if (isLandscape) {
            Res.drawable.littlesprout_landscape_background
        } else {
            Res.drawable.littlesprout_portrait_background
        }


        Image(
            painter = painterResource(bgResource),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Box(
            modifier = Modifier.fillMaxSize().statusBarsPadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            val columns = if (isLandscape) 5 else 3
            val maxContentWidth = if (isLandscape) 900.dp else Dp.Infinity


            // Calculate percentage-based spacing
            val topPadding = if (isLandscape) screenHeight * 0.22f else screenHeight * 0.27f
            val horizontalPadding = screenWidth * 0.04f // ~4% of screen width
            val gridSpacing = screenWidth * 0.035f
            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                contentPadding = PaddingValues(
                    top = topPadding,
                    bottom = screenHeight * 0.03f,
                    start = horizontalPadding,
                    end = horizontalPadding
                ),
                horizontalArrangement = Arrangement.spacedBy(gridSpacing),
                verticalArrangement = Arrangement.spacedBy(gridSpacing),
                modifier = Modifier.fillMaxWidth(if (isLandscape) 0.9f else 1f)
                    .widthIn(max = maxContentWidth)
            ) {
                items(items) { item ->
                    DashboardGridItem(item) {
                        when (item.title) {
                            CategoryConstants.ALPHABET -> onAlphabetClick()
                            CategoryConstants.NUMBERS -> onNumbersClick()
                            CategoryConstants.COLORS -> onColorsClick()
                            CategoryConstants.SHAPES -> onShapesClick()
                            CategoryConstants.ANIMALS -> onAnimalsClick()
                            CategoryConstants.BIRDS -> onBirdsClick()
                            CategoryConstants.SONGS -> onMusicClick()
                            CategoryConstants.FRUITS -> onFruitsClick()
                            CategoryConstants.VEHICLE -> onVehicleClick()
                            CategoryConstants.BODY_PARTS -> onBodyPartsClick()
                            CategoryConstants.PROFESSIONALS -> onProfessionalsClick()
                            CategoryConstants.DINOSAURS -> onDinosaursClick()
                        }
                    }
                }

                // 4. Today's Goal Card
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            onClick = onGoalClick
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFFF9C4).copy(
                                alpha = 0.95f
                            )
                        ),
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(
                                horizontal = 16.dp, vertical = if (isLandscape) 8.dp else 12.dp
                            ), verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                modifier = Modifier.size(if (isLandscape) 36.dp else 44.dp),
                                color = Color.White,
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("⭐", fontSize = if (isLandscape) 18.sp else 22.sp)
                                }
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "TODAY'S GOAL",
                                    fontWeight = FontWeight.Black,
                                    fontSize = if (isLandscape) 13.sp else 16.sp,
                                    color = Color(0xFF3E2723),
                                    letterSpacing = 0.5.sp
                                )
                                Text(
                                    text = "Play, explore and learn something new!",
                                    fontSize = if (isLandscape) 11.sp else 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color(0xFF5D4037),
                                    maxLines = 1
                                )
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Button(
                                onClick = onLetsGoClick,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(
                                        0xFF4CAF50
                                    )
                                ),
                                shape = RoundedCornerShape(16.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp),
                                modifier = Modifier.height(if (isLandscape) 34.dp else 40.dp)
                            ) {
                                Text(
                                    text = "LET'S GO!",
                                    fontSize = if (isLandscape) 11.sp else 13.sp,
                                    fontWeight = FontWeight.Black
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DashboardGridItem(item: DashboardItem, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(15.dp))
            .clickable(
                interactionSource = interactionSource, indication = null, onClick = onClick
            )
    ) {
        Image(
            painter = painterResource(item.icon),
            contentDescription = item.title,
            modifier = Modifier.aspectRatio(1f).fillMaxWidth(),
            contentScale = ContentScale.Fit
        )
    }
}

@Preview
@Composable
fun DashboardScreenPreview() {
    MaterialTheme {
        val mockItems = listOf(
            DashboardItem(CategoryConstants.ANIMALS, Res.drawable.icon_animals),
            DashboardItem(CategoryConstants.ALPHABET, Res.drawable.img_alphabet),
            DashboardItem(CategoryConstants.NUMBERS, Res.drawable.img_number),
            DashboardItem(CategoryConstants.COLORS, Res.drawable.img_colors),
            DashboardItem(CategoryConstants.SHAPES, Res.drawable.img_shapes),
            DashboardItem(CategoryConstants.SONGS, Res.drawable.img_songs),
            DashboardItem(CategoryConstants.BIRDS, Res.drawable.icon_birds),
            DashboardItem(CategoryConstants.FRUITS, Res.drawable.icon_fruits),
            DashboardItem(CategoryConstants.VEHICLE, Res.drawable.icon_vehicle),
            DashboardItem(CategoryConstants.BODY_PARTS, Res.drawable.icon_head),
            DashboardItem(CategoryConstants.PROFESSIONALS, Res.drawable.icon_doctor),
            DashboardItem(CategoryConstants.DINOSAURS, Res.drawable.icon_tyrannosaurus)
        )

        DashboardContent(
            items = mockItems,
            onAlphabetClick = { },
            onNumbersClick = { },
            onColorsClick = { },
            onShapesClick = { },
            onAnimalsClick = { },
            onBirdsClick = { },
            onMusicClick = { },
            onFruitsClick = { },
            onVehicleClick = {},
            onBodyPartsClick = {},
            onProfessionalsClick = {},
            onDinosaursClick = {},
            onBannerClick = { },
            onGoalClick = { },
            onLetsGoClick = {})
    }
}
