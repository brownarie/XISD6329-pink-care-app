package com.example.pinkc2.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

data class PadRecommendation(
    val type: String,
    val brand: String,
    val description: String,
    val bestFor: String,
    val absorbency: String,
    val features: List<String>,
    val emoji: String,
    val imageUrl: String,
    val price: String,
    val size: String,
    val material: String,
    val comfortRating: Int,
    val protectionRating: Int,
    val ecoFriendly: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PadsRecommendationScreen(
    onBack: () -> Unit
) {
    var selectedPad by remember { mutableStateOf<PadRecommendation?>(null) }

    if (selectedPad != null) {
        PadDetailScreen(
            pad = selectedPad!!,
            onBack = { selectedPad = null }
        )
    } else {
        PadListScreen(
            onBack = onBack,
            onPadSelected = { pad -> selectedPad = pad }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PadListScreen(
    onBack: () -> Unit,
    onPadSelected: (PadRecommendation) -> Unit
) {
    val padRecommendations = listOf(
        PadRecommendation(
            type = "Ultra-Thin Pads",
            brand = "Always Ultra Thin",
            description = "Super thin but highly absorbent pads with wings for maximum protection",
            bestFor = "Light to medium flow, everyday use",
            absorbency = "Medium",
            features = listOf("Wings available", "Quick absorption", "Comfortable", "Odor control"),
            emoji = "🌸",
            imageUrl = "https://m.media-amazon.com/images/I/611R3BVNKgL._AC_SY300_SX300_QL70_ML2_.jpg",
            price = "$8.99 for 24 pads",
            size = "Regular (225mm)",
            material = "Cotton cover, super absorbent core",
            comfortRating = 4,
            protectionRating = 4,
            ecoFriendly = false
        ),
        PadRecommendation(
            type = "Overnight Pads",
            brand = "Stayfree Overnight",
            description = "Extra long and absorbent for night use and heavy flow days",
            bestFor = "Heavy flow & overnight protection",
            absorbency = "Heavy",
            features = listOf("Extra long (280mm)", "Secure wings", "Maximum protection", "Leak-proof"),
            emoji = "🌙",
            imageUrl = "https://m.media-amazon.com/images/I/41Gizwc6VZL._AC_SX450_.jpg",
            price = "$10.99 for 20 pads",
            size = "Overnight (280mm)",
            material = "Soft cover, ultra-absorbent core",
            comfortRating = 5,
            protectionRating = 5,
            ecoFriendly = false
        ),
        PadRecommendation(
            type = "Organic Cotton Pads",
            brand = "Seventh Generation",
            description = "Natural and hypoallergenic pads made from organic cotton",
            bestFor = "Sensitive skin, eco-conscious users",
            absorbency = "Light to Medium",
            features = listOf("100% organic", "Fragrance-free", "Eco-friendly", "Chlorine-free"),
            emoji = "🍃",
            imageUrl = "https://m.media-amazon.com/images/I/71An-n7R5qL._AC_SX450_.jpg",
            price = "$12.99 for 18 pads",
            size = "Regular (225mm)",
            material = "100% organic cotton",
            comfortRating = 5,
            protectionRating = 3,
            ecoFriendly = true
        ),
        PadRecommendation(
            type = "Pantyliners",
            brand = "Carefree Pantyliners",
            description = "Light protection for everyday use and light discharge days",
            bestFor = "Light days, discharge, backup protection",
            absorbency = "Light",
            features = listOf("Discreet", "Comfortable", "Daily use", "Breathable"),
            emoji = "✨",
            imageUrl = "https://m.media-amazon.com/images/I/61ffRCh6jRL._AC_SY450_.jpg",
            price = "$5.99 for 40 liners",
            size = "Pantyliner (150mm)",
            material = "Soft non-woven cover",
            comfortRating = 5,
            protectionRating = 2,
            ecoFriendly = false
        ),
        PadRecommendation(
            type = "Super Plus Pads",
            brand = "Kotex Super Plus",
            description = "Maximum absorbency for heavy flow days with secure fit",
            bestFor = "Heavy flow days, first days of period",
            absorbency = "Super Heavy",
            features = listOf("Lock-in core", "Wide back", "Secure fit", "Rapid absorption"),
            emoji = "💧",
            imageUrl = "https://m.media-amazon.com/images/I/61PI9B2fIbL._AC_SY450_.jpg",
            price = "$9.99 for 16 pads",
            size = "Super (250mm)",
            material = "3D capture core, soft cover",
            comfortRating = 4,
            protectionRating = 5,
            ecoFriendly = false
        ),
        PadRecommendation(
            type = "Sports Pads",
            brand = "Always Xtra Protection",
            description = "Designed for active lifestyle with flexible fit",
            bestFor = "Exercise & active days",
            absorbency = "Medium to Heavy",
            features = listOf("Flexible", "Sweat-resistant", "Comfortable movement", "Secure wings"),
            emoji = "🏃‍♀️",
            imageUrl = "https://m.media-amazon.com/images/I/61fCMQpmOuL._AC_SX450_.jpg",
            price = "$8.49 for 20 pads",
            size = "Regular (225mm)",
            material = "FlexFit material, absorbent core",
            comfortRating = 5,
            protectionRating = 4,
            ecoFriendly = false
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pads Recommendations 🛍️") },
                navigationIcon = {
                    Button(
                        onClick = onBack,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text("⬅️ Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Finding Your Perfect Pad 💝",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Choose based on your flow intensity and lifestyle needs. Tap on any pad to see detailed information! 📱",
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(padRecommendations.size) { index ->
                PadRecommendationCard(
                    pad = padRecommendations[index],
                    onClick = { onPadSelected(padRecommendations[index]) }
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PadRecommendationCard(
    pad: PadRecommendation,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Pad Image with URL - Updated to use rememberAsyncImagePainter
                Card(
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(80.dp)
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(
                            model = pad.imageUrl
                        ),
                        contentDescription = "${pad.brand} ${pad.type}",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.size(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${pad.emoji} ${pad.type}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = pad.absorbency,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = pad.brand,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = pad.description,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Price and Eco badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = pad.price,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                if (pad.ecoFriendly) {
                    Text(
                        text = "🌱 Eco-Friendly",
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PadDetailScreen(
    pad: PadRecommendation,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${pad.brand} Details") },
                navigationIcon = {
                    Button(
                        onClick = onBack,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text("⬅️ Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            item {
                // Product Image
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Image(
                        painter = rememberAsyncImagePainter(model = pad.imageUrl),
                        contentDescription = "${pad.brand} ${pad.type}",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                // Basic Info
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "${pad.emoji} ${pad.type}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = pad.brand,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = pad.description,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                // Specifications
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "📋 Specifications",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        SpecificationRow("💰 Price", pad.price)
                        SpecificationRow("📏 Size", pad.size)
                        SpecificationRow("🧵 Material", pad.material)
                        SpecificationRow("💧 Absorbency", pad.absorbency)
                        SpecificationRow("🎯 Best For", pad.bestFor)

                        Spacer(modifier = Modifier.height(8.dp))

                        // Ratings
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            RatingDisplay("Comfort", pad.comfortRating)
                            RatingDisplay("Protection", pad.protectionRating)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                // Features
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "⭐ Features",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        pad.features.forEach { feature ->
                            Text(
                                text = "• $feature",
                                fontSize = 14.sp,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            item {
                // Usage Tips
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "💡 Usage Tips",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "• Change every 4-6 hours for optimal hygiene",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "• Store in a cool, dry place",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "• Dispose of properly in designated bins",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                // Buy Now Button
                Button(
                    onClick = {
                        // In a real app, this would open a purchase link
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text("🛒 Buy Now - ${pad.price}", fontSize = 16.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun SpecificationRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 14.sp)
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun RatingDisplay(category: String, rating: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = category, fontSize = 12.sp)
        Text(text = "⭐".repeat(rating), fontSize = 16.sp)
        Text(text = "$rating/5", fontSize = 10.sp)
    }
}