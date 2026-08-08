package com.example.ui.screens.public

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary

@Composable
fun PublicUseCasesScreen() {
    val useCases = listOf(
        Triple("Real Estate", "Qualify buyer budgets, preferred locations (e.g. Golf Course Road), site visit schedules, and loan eligibility automatically in Hinglish.", Icons.Default.Home),
        Triple("Healthcare & Clinics", "Book doctor appointments, share clinic opening hours, collect patient symptoms, and send SMS reminders.", Icons.Default.MedicalServices),
        Triple("Education & Coaching", "Answer course fee queries for JEE/NEET/IAS batches, book trial classes, and collect student details.", Icons.Default.School),
        Triple("Restaurants & Hospitality", "Take table reservations, handle party bookings, answer menu price queries, and confirm orders.", Icons.Default.Restaurant),
        Triple("Salons & Wellness", "Schedule haircut, spa, and beauty treatment appointments, and manage stylist calendars.", Icons.Default.ContentCut),
        Triple("E-commerce & Retail", "Handle order status enquiries, return requests, payment confirmations, and product recommendations.", Icons.Default.ShoppingCart),
        Triple("Financial Services", "Screen loan applicants, collect basic KYC information, and schedule consultations with advisors.", Icons.Default.AccountBalance)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Industry Use Cases",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Tailored AI voice assistant personas for every business vertical.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(useCases) { (title, desc, icon) ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = VaaniEmeraldSecondary.copy(alpha = 0.12f),
                            modifier = Modifier.size(40.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = title,
                                    tint = VaaniEmeraldSecondary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = desc,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}
