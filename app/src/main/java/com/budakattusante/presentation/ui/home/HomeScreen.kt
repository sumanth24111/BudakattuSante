package com.budakattusante.presentation.ui.home

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.budakattusante.presentation.ui.theme.*

@Composable
fun HomeScreen(
    onNavigateToCatalog: () -> Unit,
    onNavigateToSupplyLog: () -> Unit,
    onNavigateToOrders: () -> Unit,
    onNavigateToMsp: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Hero Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(ForestGreenDark, ForestGreen, ForestGreenLight)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text("🌿", fontSize = 40.sp)
                Spacer(Modifier.height(8.dp))
                Text(
                    "ಬುಡಕಟ್ಟು-ಸಂತೆ",
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Budakattu Sante",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White.copy(alpha = 0.85f)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Forest-to-Home • Tribal Marketplace",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MossGreen
                )
            }

            // Decorative leaf motif
            Text(
                "🍃",
                fontSize = 120.sp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 16.dp, end = 8.dp)
                    .graphicsLayer(alpha = 0.15f)
            )
        }

        Spacer(Modifier.height(24.dp))

        // Mission strip
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            color = BambooGold.copy(alpha = 0.12f),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "🏹 Empowering tribal artisans by connecting them directly to urban buyers — no middlemen, fair prices.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(12.dp),
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "Explore",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                HomeNavCard(
                    emoji = "🛒",
                    title = "Forest Catalog",
                    subtitle = "Browse seasonal products",
                    color = ForestGreen,
                    onClick = onNavigateToCatalog,
                    modifier = Modifier.weight(1f)
                )
                HomeNavCard(
                    emoji = "📦",
                    title = "Pre-Orders",
                    subtitle = "Book before harvest",
                    color = HoneyAmber,
                    onClick = onNavigateToOrders,
                    modifier = Modifier.weight(1f)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                HomeNavCard(
                    emoji = "📋",
                    title = "Supply Log",
                    subtitle = "Track family supply",
                    color = EarthBrown,
                    onClick = onNavigateToSupplyLog,
                    modifier = Modifier.weight(1f)
                )
                HomeNavCard(
                    emoji = "📊",
                    title = "MSP Info",
                    subtitle = "Govt support prices",
                    color = BambooGold,
                    onClick = onNavigateToMsp,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(Modifier.height(28.dp))

        Text(
            "Impact",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ImpactStat("🏘️", "240+", "Families Empowered", Modifier.weight(1f))
            ImpactStat("🍯", "18", "Products Listed", Modifier.weight(1f))
            ImpactStat("💰", "₹8.2L", "Direct Payments", Modifier.weight(1f))
        }

        Spacer(Modifier.height(32.dp))
    }
}

@Composable
private fun HomeNavCard(
    emoji: String,
    title: String,
    subtitle: String,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.height(130.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f)),
        border = BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(emoji, fontSize = 28.sp)
            Column {
                Text(
                    title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun ImpactStat(emoji: String, value: String, label: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 20.sp)
            Text(
                value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = ForestGreen
            )
            Text(
                label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
