package com.example.ui.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.IntegrationItem
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary

@Composable
fun IntegrationsScreen() {
    var integrationsList by remember {
        mutableStateOf(
            listOf(
                IntegrationItem("int_1", "Google Sheets", "Real-time sync calls and leads to spreadsheet", "Database", true, "sheets"),
                IntegrationItem("int_2", "Google Calendar", "Auto-schedule appointments with attendees", "Productivity", true, "calendar"),
                IntegrationItem("int_3", "Webhooks API", "Trigger custom HTTP POST endpoints on call end", "Developer", true, "webhook"),
                IntegrationItem("int_4", "WhatsApp Business", "Send post-call WhatsApp confirmations & brochures", "Messaging", false, "whatsapp"),
                IntegrationItem("int_5", "HubSpot CRM", "Sync qualified leads directly into CRM deals", "CRM", false, "hubspot"),
                IntegrationItem("int_6", "Zapier & Make", "Connect with 5000+ app workflows", "Automation", false, "zapier")
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Connected Integrations",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Sync call data, transcripts, and lead records with external services",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(integrationsList) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = VaaniPurplePrimary.copy(alpha = 0.12f),
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(imageVector = Icons.Default.Extension, contentDescription = null, tint = VaaniPurplePrimary)
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = item.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(text = item.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Switch(
                            checked = item.isConnected,
                            onCheckedChange = { isChecked ->
                                integrationsList = integrationsList.map {
                                    if (it.id == item.id) it.copy(isConnected = isChecked) else it
                                }
                            },
                            colors = SwitchDefaults.colors(checkedThumbColor = VaaniEmeraldSecondary)
                        )
                    }
                }
            }
        }
    }
}
