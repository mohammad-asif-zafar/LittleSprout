package com.hathway.littlesprout.presentation.parents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.img_back_button
import littlesprout.shared.generated.resources.littlesprout_support_header_background
import littlesprout.shared.generated.resources.littlesprout_support_header_background_landscape
import org.jetbrains.compose.resources.painterResource

data class SupportTier(
    val amount: String, val label: String, val emoji: String
)

@Composable
fun SupportCheckoutScreen(
    onBackClick: () -> Unit, onPaymentSuccess: (String, String) -> Unit
) {
    val tiers = listOf(
        SupportTier("RM 3", "A little encouragement", "❤️"),
        SupportTier("RM 5", "Help us grow", "⭐"),
        SupportTier("RM 10", "Support new content", "📖"),
        SupportTier("RM 20", "Help improve the app", "🌱"),
        SupportTier("RM 50", "Champion of LittleSprout", "👑"),
        SupportTier("Other", "Custom amount", "•••")
    )

    var selectedTier by remember { mutableStateOf(tiers[1]) } // RM 5 default
    var selectedPayment by remember { mutableStateOf("Google Play Billing") }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isLandscape = maxWidth > maxHeight
        val shortestSide = minOf(maxWidth, maxHeight)
        val isTablet = shortestSide >= 600.dp
        val isLargeTablet = shortestSide >= 840.dp
        val isCompactLandscape = isLandscape && !isTablet

        val topButtonSize = when {
            isLargeTablet -> 80.dp
            isTablet -> 68.dp
            else -> 56.dp
        }

        val bgResource = if (isLandscape) {
            Res.drawable.littlesprout_support_header_background_landscape
        } else {
            Res.drawable.littlesprout_support_header_background
        }

        // 1. Background with Header Artwork
        Image(
            painter = painterResource(bgResource),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        // 2. Top-Left Back Button (Placed in BoxWithConstraints so Alignment.TopStart works)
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

        // 3. Main Content Column
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(
                horizontal = when {
                    isLargeTablet -> 32.dp
                    isTablet -> 24.dp
                    else -> 16.dp
                }, vertical = if (isCompactLandscape) 8.dp else 16.dp
            ), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(if (isCompactLandscape) 120.dp else 200.dp))

            // Side-by-side in Landscape, Stacked in Portrait
            if (isLandscape) {
                Row(
                    modifier = Modifier.fillMaxSize()
                        .widthIn(max = if (isLargeTablet) 1200.dp else 1040.dp),
                    horizontalArrangement = Arrangement.spacedBy(if (isTablet) 28.dp else 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Left Side: Tiers Grid
                    Column(
                        modifier = Modifier.weight(1.15f).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(if (isTablet) 14.dp else 8.dp)
                    ) {
                        TiersGrid(
                            tiers = tiers,
                            selectedTier = selectedTier,
                            isTablet = isTablet,
                            isCompactLandscape = isCompactLandscape,
                            onSelectTier = { selectedTier = it })
                    }

                    // Right Side: Payment Methods & Pay Button
                    Column(
                        modifier = Modifier.weight(1f).fillMaxHeight()
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        PaymentSection(
                            selectedPayment = selectedPayment,
                            isTablet = isTablet,
                            isCompactLandscape = isCompactLandscape,
                            onSelectPayment = { selectedPayment = it })

                        Spacer(modifier = Modifier.height(if (isCompactLandscape) 8.dp else 16.dp))

                        PayButton(
                            amount = selectedTier.amount,
                            isTablet = isTablet,
                            isLargeTablet = isLargeTablet,
                            isCompactLandscape = isCompactLandscape,
                            onClick = { onPaymentSuccess(selectedTier.amount, selectedPayment) })
                    }
                }
            } else {
                // Portrait Mode (Mobile & Tablet)
                Column(
                    modifier = Modifier.widthIn(max = 640.dp).fillMaxWidth().weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(if (isTablet) 14.dp else 10.dp)
                ) {
                    TiersGrid(
                        tiers = tiers,
                        selectedTier = selectedTier,
                        isTablet = isTablet,
                        isCompactLandscape = false,
                        onSelectTier = { selectedTier = it })

                    Spacer(modifier = Modifier.height(if (isTablet) 8.dp else 4.dp))

                    PaymentSection(
                        selectedPayment = selectedPayment,
                        isTablet = isTablet,
                        isCompactLandscape = false,
                        onSelectPayment = { selectedPayment = it })

                    Spacer(modifier = Modifier.weight(1f))

                    PayButton(
                        amount = selectedTier.amount,
                        isTablet = isTablet,
                        isLargeTablet = isLargeTablet,
                        isCompactLandscape = false,
                        onClick = { onPaymentSuccess(selectedTier.amount, selectedPayment) })
                }
            }
        }
    }
}

@Composable
private fun TiersGrid(
    tiers: List<SupportTier>,
    selectedTier: SupportTier,
    isTablet: Boolean,
    isCompactLandscape: Boolean,
    onSelectTier: (SupportTier) -> Unit
) {
    val spacing = if (isTablet) 14.dp else if (isCompactLandscape) 8.dp else 10.dp
    Column(verticalArrangement = Arrangement.spacedBy(spacing)) {
        tiers.chunked(3).forEach { rowTiers ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing)
            ) {
                rowTiers.forEach { tier ->
                    TierCard(
                        tier = tier,
                        isSelected = selectedTier == tier,
                        isTablet = isTablet,
                        isCompactLandscape = isCompactLandscape,
                        modifier = Modifier.weight(1f)
                    ) {
                        onSelectTier(tier)
                    }
                }
            }
        }
    }
}

@Composable
private fun PaymentSection(
    selectedPayment: String,
    isTablet: Boolean,
    isCompactLandscape: Boolean,
    onSelectPayment: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(if (isCompactLandscape) 6.dp else 10.dp)) {
        Text(
            text = "Choose Payment Method",
            fontSize = if (isTablet) 18.sp else if (isCompactLandscape) 13.sp else 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF253128)
        )
        PaymentMethodCard(
            title = "Google Play Billing",
            subtitle = "(Secure & Recommended)",
            icon = "▶️",
            isSelected = selectedPayment == "Google Play Billing",
            isTablet = isTablet,
            isCompactLandscape = isCompactLandscape
        ) {
            onSelectPayment("Google Play Billing")
        }
        PaymentMethodCard(
            title = "Credit / Debit Card",
            subtitle = "(via Google Play)",
            icon = "💳",
            isSelected = selectedPayment == "Credit / Debit Card",
            isTablet = isTablet,
            isCompactLandscape = isCompactLandscape
        ) {
            onSelectPayment("Credit / Debit Card")
        }
    }
}

@Composable
private fun PayButton(
    amount: String,
    isTablet: Boolean,
    isLargeTablet: Boolean,
    isCompactLandscape: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF24713d)),
        shape = RoundedCornerShape(999.dp),
        modifier = Modifier.fillMaxWidth().height(
            when {
                isLargeTablet -> 64.dp
                isTablet -> 58.dp
                isCompactLandscape -> 44.dp
                else -> 52.dp
            }
        )
    ) {
        Text(
            "🔒 Continue to Pay $amount", fontSize = when {
                isLargeTablet -> 19.sp
                isTablet -> 17.sp
                isCompactLandscape -> 14.sp
                else -> 16.sp
            }, fontWeight = FontWeight.Bold, color = Color.White
        )
    }
}

@Composable
private fun TierCard(
    tier: SupportTier,
    isSelected: Boolean,
    isTablet: Boolean,
    isCompactLandscape: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val cardHeight = when {
        isTablet -> 115.dp
        isCompactLandscape -> 78.dp
        else -> 95.dp
    }
    Card(
        modifier = modifier.height(cardHeight).clickable(onClick = onClick),
        shape = RoundedCornerShape(if (isTablet) 24.dp else 18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = if (isSelected) BorderStroke(2.dp, Color(0xFF24713d)) else BorderStroke(
            1.dp, Color(0xFFDFE9DF)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize().padding(if (isCompactLandscape) 6.dp else 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    tier.emoji,
                    fontSize = if (isTablet) 26.sp else if (isCompactLandscape) 16.sp else 20.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    tier.amount,
                    fontSize = if (isTablet) 18.sp else if (isCompactLandscape) 13.sp else 15.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFF253128)
                )
                Text(
                    tier.label,
                    fontSize = if (isTablet) 12.sp else if (isCompactLandscape) 9.sp else 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF59675c),
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
            }
            if (isSelected) {
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = Color(0xFF24713d),
                    modifier = Modifier.size(if (isTablet) 22.dp else 18.dp).align(Alignment.TopEnd)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            "✓",
                            fontSize = if (isTablet) 12.sp else 10.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PaymentMethodCard(
    title: String,
    subtitle: String,
    icon: String,
    isSelected: Boolean,
    isTablet: Boolean,
    isCompactLandscape: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = if (isSelected) BorderStroke(2.dp, Color(0xFF24713d)) else BorderStroke(
            1.dp, Color(0xFFDFE9DF)
        )
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = if (isTablet) 16.dp else 10.dp,
                vertical = if (isTablet) 14.dp else if (isCompactLandscape) 6.dp else 10.dp
            ), verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = onClick,
                modifier = if (isCompactLandscape) Modifier.size(20.dp) else Modifier,
                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF24713d))
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                icon, fontSize = if (isTablet) 26.sp else if (isCompactLandscape) 18.sp else 22.sp
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    title,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (isTablet) 16.sp else if (isCompactLandscape) 13.sp else 14.sp,
                    color = Color(0xFF253128)
                )
                Text(
                    subtitle,
                    fontSize = if (isTablet) 13.sp else if (isCompactLandscape) 10.sp else 11.sp,
                    color = Color(0xFF59675c)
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
            SupportCheckoutScreen(onBackClick = {}, onPaymentSuccess = { _, _ -> })
        }
    }
}

@Preview
@Composable
private fun PreviewMobileLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 800.dp, height = 360.dp)) {
            SupportCheckoutScreen(onBackClick = {}, onPaymentSuccess = { _, _ -> })
        }
    }
}

@Preview
@Composable
private fun PreviewTabletPortrait() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 800.dp, height = 1280.dp)) {
            SupportCheckoutScreen(onBackClick = {}, onPaymentSuccess = { _, _ -> })
        }
    }
}

@Preview
@Composable
private fun PreviewTabletLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 1280.dp, height = 800.dp)) {
            SupportCheckoutScreen(onBackClick = {}, onPaymentSuccess = { _, _ -> })
        }
    }
}

@Preview
@Composable
private fun PreviewLargeTabletLandscape() {
    MaterialTheme {
        Box(modifier = Modifier.size(width = 1366.dp, height = 1024.dp)) {
            SupportCheckoutScreen(onBackClick = {}, onPaymentSuccess = { _, _ -> })
        }
    }
}