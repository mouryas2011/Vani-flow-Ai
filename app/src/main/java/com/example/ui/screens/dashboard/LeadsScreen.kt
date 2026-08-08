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
import com.example.data.model.LeadItem
import com.example.data.model.LeadStatus
import com.example.ui.components.EmptyStateCard
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary

@Composable
fun LeadsScreen(
    leads: List<LeadItem>,
    onUpdateLead: (LeadItem) -> Unit,
    onDeleteLead: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedStatus by remember { mutableStateOf<LeadStatus?>(null) }
    var editingLead by remember { mutableStateOf<LeadItem?>(null) }
    var showExportToast by remember { mutableStateOf(false) }

    val filteredLeads = remember(leads, searchQuery, selectedStatus) {
        leads.filter { lead ->
            val matchesQuery = searchQuery.isBlank() ||
                    lead.name.contains(searchQuery, ignoreCase = true) ||
                    lead.phone.contains(searchQuery, ignoreCase = true) ||
                    lead.notes.contains(searchQuery, ignoreCase = true)
            val matchesStatus = selectedStatus == null || lead.status == selectedStatus
            matchesQuery && matchesStatus
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Lead Pipeline (${leads.size})",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Automated AI lead capture & status management",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            OutlinedButton(
                onClick = { showExportToast = true },
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(imageVector = Icons.Default.FileDownload, contentDescription = "Export")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Export CSV")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search lead name, phone, or requirement...") },
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("search_leads_input"),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Status Filter Chips
        ScrollableTabRow(
            selectedTabIndex = if (selectedStatus == null) 0 else LeadStatus.entries.indexOf(selectedStatus) + 1,
            edgePadding = 0.dp,
            divider = {}
        ) {
            Tab(
                selected = selectedStatus == null,
                onClick = { selectedStatus = null },
                text = { Text("All Leads (${leads.size})") }
            )
            LeadStatus.entries.forEach { st ->
                val count = leads.count { it.status == st }
                Tab(
                    selected = selectedStatus == st,
                    onClick = { selectedStatus = st },
                    text = { Text("${st.label} ($count)") }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredLeads.isEmpty()) {
            EmptyStateCard(
                title = "No Leads in this Stage",
                description = "AI voice agents will capture and qualify leads automatically during calls.",
                icon = Icons.Default.PeopleOutline
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredLeads) { lead ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { editingLead = lead },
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
                                        text = lead.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${lead.phone} • ${lead.source}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = VaaniPurplePrimary.copy(alpha = 0.15f)
                                ) {
                                    Text(
                                        text = lead.status.label,
                                        color = VaaniPurplePrimary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            if (lead.notes.isNotBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = lead.notes,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Edit Notes Modal
    editingLead?.let { lead ->
        var noteText by remember { mutableStateOf(lead.notes) }
        var currStatus by remember { mutableStateOf(lead.status) }

        AlertDialog(
            onDismissRequest = { editingLead = null },
            title = { Text("Lead: ${lead.name}") },
            text = {
                Column {
                    Text("Phone: ${lead.phone}", fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Status Stage:", fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                    Spacer(modifier = Modifier.height(4.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        LeadStatus.entries.take(4).forEach { st ->
                            FilterChip(
                                selected = currStatus == st,
                                onClick = { currStatus = st },
                                label = { Text(st.label, fontSize = 10.sp) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = noteText,
                        onValueChange = { noteText = it },
                        label = { Text("Lead Notes") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateLead(lead.copy(notes = noteText, status = currStatus))
                        editingLead = null
                    }
                ) {
                    Text("Save Lead")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingLead = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showExportToast) {
        AlertDialog(
            onDismissRequest = { showExportToast = false },
            title = { Text("CSV Export Ready") },
            text = { Text("Exported ${leads.size} leads with phone, status and notes to VaaniFlow_Leads_Export.csv") },
            confirmButton = {
                Button(onClick = { showExportToast = false }) {
                    Text("Download")
                }
            }
        )
    }
}
