package com.example.ui.screens.public

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary

data class PricingPlan(
    val title: String,
    val price: String,
    val period: String = "/month",
    val description: String,
    val isPopular: Boolean = false,
    val features: List<String>
)

@Composable
fun PublicPricingScreen(
    onSelectPlan: (String) -> Unit
) {
    val plans = listOf(
        PricingPlan(
            title = "FREE",
            price = "₹0",
            description = "Ideal for testing and exploring AI voice agents.",
            features = listOf("100 AI Call Minutes", "1 Active Voice Agent", "Hindi & Hinglish Support", "Web Live Demo Simulator", "Community Support")
        ),
        PricingPlan(
            title = "STARTER",
            price = "₹999",
            description = "For local businesses & growing clinics.",
            isPopular = true,
            features = listOf("1,000 AI Call Minutes", "3 Active Voice Agents", "11 Indian Regional Languages", "Google Sheets Integration", "Call Transcripts & Lead Export", "Standard Email Support")
        ),
        PricingPlan(
            title = "GROWTH",
            price = "₹2,999",
            description = "For high-volume real estate & agencies.",
            features = listOf("5,000 AI Call Minutes", "10 Active Voice Agents", "Outbound Call Campaigns", "Webhooks & CRM Integrations", "Custom Telephony (Exotel/Twilio)", "Priority 24/7 Support")
        ),
        PricingPlan(
            title = "BUSINESS",
            price = "Custom",
            period = "",
            description = "Enterprise scale with custom AI fine-tuning.",
            features = listOf("Unlimited AI Minutes", "Unlimited Agents", "Custom Voice Cloning", "Dedicated Infrastructure", "SLA & On-Premise Support")
        )
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Simple, Transparent Pricing",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Choose the right plan to scale your customer voice automation.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
        }

        items(plans) { plan ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (plan.isPopular) Modifier.border(2.dp, VaaniPurplePrimary, RoundedCornerShape(20.dp))
                        else Modifier
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    if (plan.isPopular) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = VaaniPurplePrimary,
                            modifier = Modifier.padding(bottom = 12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(imageVector = Icons.Default.Star, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("MOST POPULAR", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Text(text = plan.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Spacer(modifier = Modifier.height(4.dp))

                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(text = plan.price, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurface)
                        Text(text = plan.period, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 4.dp, start = 4.dp))
                    }

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = plan.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
                    Spacer(modifier = Modifier.height(16.dp))

                    plan.features.forEach { feat ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = VaaniEmeraldSecondary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = feat, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = { onSelectPlan(plan.title) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(44.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (plan.isPopular) VaaniPurplePrimary else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (plan.isPopular) Color.White else MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        Text(text = if (plan.title == "BUSINESS") "Contact Sales" else "Get Started", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
