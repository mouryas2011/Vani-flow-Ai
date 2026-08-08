package com.example.ui.screens.public

import androidx.compose.foundation.background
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
import com.example.ui.theme.VaaniPurplePrimary

@Composable
fun PublicFeaturesScreen(
    onNavigateToCreateAgent: () -> Unit
) {
    val featuresList = listOf(
        Triple("Multilingual AI Conversations", "Automate calls in Hindi, English, Hinglish, Marathi, Gujarati, Bengali, Tamil, Telugu, Kannada, Malayalam, and Punjabi.", Icons.Default.Translate),
        Triple("Lead Qualification Engine", "Smart conversation trees qualify prospective leads based on budget, location, and move-in/purchase timelines.", Icons.Default.FilterAlt),
        Triple("Appointment Scheduling", "Integrates with Google Calendar and local CRMs to book appointments without manual intervention.", Icons.Default.Event),
        Triple("Knowledge Base Indexer", "Upload PDFs, DOCX, FAQs, or paste website URLs to train your voice agent in seconds.", Icons.Default.Book),
        Triple("Call Transcripts & AI Summaries", "Review full audio transcripts, key intent tags, and automatically generated call summaries.", Icons.Default.Assignment),
        Triple("Human Handoff & Transfer", "Transfer high-value or escalated calls to human sales representatives instantly.", Icons.Default.CallSplit),
        Triple("Google Sheets & Webhooks", "Push lead data automatically to Google Sheets, Webhooks, WhatsApp, or Zapier.", Icons.Default.Extension),
        Triple("Outbound Campaign Manager", "Run bulk outbound call campaigns to engage past leads or confirm appointments.", Icons.Default.Campaign)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "VaaniFlow AI Platform Features",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Everything you need to automate voice conversations and grow sales.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(featuresList) { (title, desc, icon) ->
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
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = icon,
                                contentDescription = title,
                                tint = VaaniPurplePrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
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

        item {
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onNavigateToCreateAgent,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = VaaniPurplePrimary)
            ) {
                Text("Build Your Agent Now", fontWeight = FontWeight.Bold)
            }
        }
    }
}
