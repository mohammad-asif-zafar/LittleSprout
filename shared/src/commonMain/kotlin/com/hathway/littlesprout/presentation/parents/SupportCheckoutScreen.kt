package com.hathway.littlesprout.presentation.parents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.little_sprout
import littlesprout.shared.generated.resources.littlesprout_landscape_background
import littlesprout.shared.generated.resources.littlesprout_portrait_background
import org.jetbrains.compose.resources.painterResource

data class SupportTier(
    val amount: String,
    val label: String,
    val emoji: String
)

@Composable
fun SupportCheckoutScreen(
    onBackClick: () -> Unit,
    onPaymentSuccess: (String, String) -> Unit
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
    var showSuccessDialog by remember { mutableStateOf(false) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isLandscape = maxWidth > maxHeight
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

        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("←", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF253128))
                        }
                    }
                }
                Image(
                    painter = painterResource(Res.drawable.little_sprout),
                    contentDescription = "LittleSprout Logo",
                    modifier = Modifier.height(36.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.size(44.dp))
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Title & Subtitle
            Text(
                text = "Support LittleSprout KiDZ",
                fontSize = 22.sp,
                fontWeight = FontWeight.Black,
                color = Color(0xFF24713d),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Choose an amount to support continued development.",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF59675c),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Tiers Grid
            Column(
                modifier = Modifier.fillMaxWidth(if (isLandscape) 0.85f else 1f).weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Row 1
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    for (i in 0..2) {
                        TierCard(tier = tiers[i], isSelected = selectedTier == tiers[i], modifier = Modifier.weight(1f)) {
                            selectedTier = tiers[i]
                        }
                    }
                }
                // Row 2
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    for (i in 3..5) {
                        TierCard(tier = tiers[i], isSelected = selectedTier == tiers[i], modifier = Modifier.weight(1f)) {
                            selectedTier = tiers[i]
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Choose Payment Method",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF253128)
                )

                // Payment Method Cards
                PaymentMethodCard(
                    title = "Google Play Billing",
                    subtitle = "(Secure & Recommended)",
                    icon = "▶️",
                    isSelected = selectedPayment == "Google Play Billing"
                ) {
                    selectedPayment = "Google Play Billing"
                }

                PaymentMethodCard(
                    title = "Credit / Debit Card",
                    subtitle = "(via Google Play)",
                    icon = "💳",
                    isSelected = selectedPayment == "Credit / Debit Card"
                ) {
                    selectedPayment = "Credit / Debit Card"
                }

                Spacer(modifier = Modifier.weight(1f))

                // Continue Button
                Button(
                    onClick = { showSuccessDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF24713d)),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.fillMaxWidth().height(52.dp)
                ) {
                    Text("🔒 Continue to Pay ${selectedTier.amount}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            title = { Text("Thank You! 💚") },
            text = { Text("Your support of ${selectedTier.amount} via $selectedPayment means the world to us and helps keep Little Sprout magical and ad-free!") },
            confirmButton = {
                Button(onClick = {
                    showSuccessDialog = false
                    onPaymentSuccess(selectedTier.amount, selectedPayment)
                }) {
                    Text("Done")
                }
            }
        )
    }
}

@Composable
private fun TierCard(tier: SupportTier, isSelected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(95.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = if (isSelected) BorderStroke(2.dp, Color(0xFF24713d)) else BorderStroke(1.dp, Color(0xFFDFE9DF)),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize().padding(8.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(tier.emoji, fontSize = 20.sp)
                Spacer(modifier = Modifier.height(2.dp))
                Text(tier.amount, fontSize = 15.sp, fontWeight = FontWeight.Black, color = Color(0xFF253128))
                Text(tier.label, fontSize = 10.sp, fontWeight = FontWeight.Medium, color = Color(0xFF59675c), textAlign = TextAlign.Center, maxLines = 1)
            }
            if (isSelected) {
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = Color(0xFF24713d),
                    modifier = Modifier.size(18.dp).align(Alignment.TopEnd)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("✓", fontSize = 10.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun PaymentMethodCard(title: String, subtitle: String, icon: String, isSelected: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = if (isSelected) BorderStroke(2.dp, Color(0xFF24713d)) else BorderStroke(1.dp, Color(0xFFDFE9DF))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = onClick,
                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF24713d))
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(icon, fontSize = 22.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF253128))
                Text(subtitle, fontSize = 11.sp, color = Color(0xFF59675c))
            }
        }
    }
}
