package com.example.ui.screens.dashboard

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CallLogItem
import com.example.ui.components.EmptyStateCard
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary

@Composable
fun CallLogsScreen(
    calls: List<CallLogItem>
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCard by remember { mutableStateOf<CallLogItem?>(null) }

    val filteredCalls = remember(calls, searchQuery) {
        if (searchQuery.isBlank()) calls
        else calls.filter {
            it.callerName.contains(searchQuery, ignoreCase = true) ||
                    it.callerNumber.contains(searchQuery, ignoreCase = true) ||
                    it.summary.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Call Analytics & Logs",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Full transcripts, AI summaries, and caller outcomes",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search by caller name, number, or transcript...") },
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("search_calls_input"),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredCalls.isEmpty()) {
            EmptyStateCard(
                title = "No Call Logs Found",
                description = "Incoming and outgoing calls will appear here in real-time.",
                icon = Icons.Default.PhoneCallback
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredCalls) { call ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedCard = call },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "${call.callerName} • ${call.callerNumber}",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "Agent: ${call.agentName} • ${call.timestamp}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = VaaniEmeraldSecondary.copy(alpha = 0.15f)
                                ) {
                                    Text(
                                        text = call.outcome,
                                        color = VaaniEmeraldSecondary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = call.summary,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }
    }

    // Call Detail Modal
    selectedCard?.let { call ->
        AlertDialog(
            onDismissRequest = { selectedCard = null },
            title = { Text(text = "Call Detail: ${call.callerName}", fontWeight = FontWeight.Bold) },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text("Caller Phone: ${call.callerNumber}", fontSize = 13.sp)
                    Text("Duration: ${call.durationSeconds} seconds", fontSize = 13.sp)
                    Text("Intent Detected: ${call.intentDetected}", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = VaaniPurplePrimary)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("AI Call Summary:", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(call.summary, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            },
            confirmButton = {
                Button(onClick = { selectedCard = null }) {
                    Text("Close")
                }
            }
        )
    }
}
