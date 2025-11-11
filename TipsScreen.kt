package com.example.pinkc2.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class HealthTip(
    val title: String,
    val description: String,
    val category: String,
    val emoji: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TipsScreen(
    onBack: () -> Unit
) {
    val healthTips = listOf(
        HealthTip(
            title = "Stay Hydrated 💧",
            description = "Drink plenty of water during your period to reduce bloating and help with cramps. Aim for 8-10 glasses a day!",
            category = "General Wellness",
            emoji = "💧"
        ),
        HealthTip(
            title = "Heat Therapy 🔥",
            description = "Use a heating pad or hot water bottle on your lower abdomen to relieve menstrual cramps and relax muscles.",
            category = "Pain Relief",
            emoji = "🔥"
        ),
        HealthTip(
            title = "Gentle Exercise 🏃‍♀️",
            description = "Light exercises like walking, yoga, or stretching can help reduce cramps and improve your mood.",
            category = "Physical Activity",
            emoji = "🏃‍♀️"
        ),
        HealthTip(
            title = "Balanced Diet 🥗",
            description = "Eat iron-rich foods (leafy greens, beans), calcium (dairy), and magnesium (nuts) to support your body during menstruation.",
            category = "Nutrition",
            emoji = "🥗"
        ),
        HealthTip(
            title = "Proper Hygiene 🚿",
            description = "Change your pad every 4-6 hours, wash regularly, and wear comfortable, breathable cotton underwear.",
            category = "Hygiene",
            emoji = "🚿"
        ),
        HealthTip(
            title = "Rest & Relaxation 😴",
            description = "Get enough sleep and listen to your body. It's okay to take it easy during heavy flow days.",
            category = "Self Care",
            emoji = "😴"
        ),
        HealthTip(
            title = "Track Your Cycle 📊",
            description = "Use this app to track your periods, symptoms, and moods to better understand your cycle patterns.",
            category = "Cycle Tracking",
            emoji = "📊"
        ),
        HealthTip(
            title = "Comfort Foods 🍫",
            description = "Dark chocolate (in moderation) can boost mood and provide magnesium. Herbal teas like chamomile can also help.",
            category = "Nutrition",
            emoji = "🍫"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Health Tips & Advice 💝") },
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
                            text = "Your Wellness Journey 🌸",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Remember: Every body is different. Listen to yours and do what feels right for you! 💕",
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(healthTips.size) { index ->
                HealthTipCard(healthTips[index])
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun HealthTipCard(tip: HealthTip) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${tip.emoji} ${tip.title}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = tip.category,
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = tip.description,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}