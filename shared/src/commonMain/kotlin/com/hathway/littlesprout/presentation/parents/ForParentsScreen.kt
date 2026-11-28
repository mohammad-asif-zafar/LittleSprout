package com.hathway.littlesprout.presentation.parents

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import littlesprout.shared.generated.resources.Res
import littlesprout.shared.generated.resources.img_dashboard_bg
import org.jetbrains.compose.resources.painterResource

@Composable
fun ForParentsScreen(
    onBackClick: () -> Unit,
    onProgressClick: () -> Unit,
    onPrivacySafetyClick: () -> Unit,
    onContentCreditsClick: () -> Unit,
    onContactDeveloperClick: () -> Unit,
    onWebsiteClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onAppInformationClick: () -> Unit,
    onSupportClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(Res.drawable.img_dashboard_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding()
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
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
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "For Parents",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF253128)
                        )
                        Text(
                            text = "Made for little explorers 🌱",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color(0xFF59675c)
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Support Banner
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onSupportClick() },
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                modifier = Modifier.size(48.dp),
                                color = Color(0xFFE8F5E9),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("❤️", fontSize = 24.sp)
                                }
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Support LittleSprout KIDZ",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = Color(0xFF24713d)
                                )
                                Text(
                                    text = "Help us create more fun and safe learning experiences for children.",
                                    fontSize = 12.sp,
                                    color = Color(0xFF59675c)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("›", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF59675c))
                        }
                    }
                }

                item { ParentMenuItem("Progress", "📊", onProgressClick) }
                item { ParentMenuItem("Privacy & Safety", "🛡️", onPrivacySafetyClick) }
                item { ParentMenuItem("Content & Credits", "📜", onContentCreditsClick) }
                item { ParentMenuItem("Contact Developer", "📧", onContactDeveloperClick) }
                item { ParentMenuItem("Website", "🌐", onWebsiteClick) }
                item { ParentMenuItem("Settings", "⚙️", onSettingsClick) }
                item { ParentMenuItem("App Information", "ℹ️", onAppInformationClick) }

                item { Spacer(modifier = Modifier.height(40.dp)) }
            }
        }
    }
}

@Composable
private fun ParentMenuItem(
    title: String,
    icon: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(40.dp),
                color = Color(0xFFF0FBF3),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(icon, fontSize = 20.sp)
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF253128)
            )
            Spacer(modifier = Modifier.weight(1f))
            Text("›", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF59675c))
        }
    }
}
