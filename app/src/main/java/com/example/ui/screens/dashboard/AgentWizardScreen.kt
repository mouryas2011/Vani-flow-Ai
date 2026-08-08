package com.example.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AgentItem
import com.example.data.model.Language
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AgentWizardScreen(
    onSaveAgent: (AgentItem) -> Unit,
    onCancel: () -> Unit
) {
    var step by remember { mutableIntStateOf(1) }

    var agentName by remember { mutableStateOf("") }
    var businessType by remember { mutableStateOf("Real Estate") }
    var purpose by remember { mutableStateOf("Lead Qualification") }
    var selectedLanguage by remember { mutableStateOf(Language.HINGLISH) }
    var selectedVoice by remember { mutableStateOf("Aditi (Warm & Professional)") }
    var greeting by remember { mutableStateOf("Namaste! Aapka swagat hai. Main aapki kya sahayata kar sakta hoon?") }
    var systemInstructions by remember { mutableStateOf("You are a helpful, professional Indian business assistant. Ask callers for their requirements, budget, and preferred appointment time.") }
    var fallbackResponse by remember { mutableStateOf("Mujhe samajh nahi aaya. Kya aap thoda detail mein bata sakte hain?") }

    val businessTypes = listOf("Real Estate", "Healthcare", "Education", "Salons", "Restaurants", "E-commerce", "Financial Services", "Agencies", "Customer Support")
    val purposes = listOf("Lead Qualification", "Appointment Booking", "Inbound Support", "Outbound Sales", "FAQ Assistant")
    val voices = listOf("Aditi (Warm & Professional)", "Kavya (Soft Female)", "Aarav (Energetic Male)", "Vihaan (Deep Male)")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Step Indicator Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Create AI Voice Agent",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = VaaniPurplePrimary.copy(alpha = 0.12f)
            ) {
                Text(
                    text = "Step $step of 5",
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    color = VaaniPurplePrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Progress Bar
        LinearProgressIndicator(
            progress = { step / 5f },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = VaaniPurplePrimary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        Box(modifier = Modifier.weight(1f)) {
            when (step) {
                1 -> {
                    // Step 1: Basic Info & Industry
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        item {
                            Text("Step 1: Agent Identity & Industry", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = agentName,
                                onValueChange = { agentName = it },
                                label = { Text("Agent Name (e.g. Gurgaon Property Qualifier)") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("wizard_agent_name_input"),
                                shape = RoundedCornerShape(12.dp),
                                singleLine = true
                            )
                        }

                        item {
                            Text("Select Business Industry:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(8.dp))

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                businessTypes.forEach { type ->
                                    val isSelected = businessType == type
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { businessType = type },
                                        label = { Text(type) },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = VaaniPurplePrimary,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                2 -> {
                    // Step 2: Purpose & Language
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        item {
                            Text("Step 2: Core Purpose & Language", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))

                            Text("Primary Agent Purpose:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(8.dp))

                            purposes.forEach { p ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable { purpose = p },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (purpose == p) VaaniPurplePrimary.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface
                                    ),
                                    border = if (purpose == p) androidx.compose.foundation.BorderStroke(2.dp, VaaniPurplePrimary) else null
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RadioButton(selected = purpose == p, onClick = { purpose = p })
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(p, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Primary Language (11 Regional Indian Languages):", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(8.dp))

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Language.entries.forEach { lang ->
                                    val isSelected = selectedLanguage == lang
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { selectedLanguage = lang },
                                        label = { Text(lang.displayName) },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = VaaniEmeraldSecondary,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }
                        }
                    }
                }

                3 -> {
                    // Step 3: Voice & Greeting
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        item {
                            Text("Step 3: Voice Model & Opening Greeting", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))

                            Text("Select AI Voice Model:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(8.dp))

                            voices.forEach { v ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                        .clickable { selectedVoice = v },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (selectedVoice == v) VaaniPurplePrimary.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface
                                    )
                                ) {
                                    Row(
                                        modifier = Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(imageVector = Icons.Default.RecordVoiceOver, contentDescription = null, tint = VaaniPurplePrimary)
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(v, fontWeight = FontWeight.Medium)
                                    }
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedTextField(
                                value = greeting,
                                onValueChange = { greeting = it },
                                label = { Text("Initial Greeting Message") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(100.dp),
                                shape = RoundedCornerShape(12.dp)
                            )
                        }
                    }
                }

                4 -> {
                    // Step 4: System Instructions & Rules
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        item {
                            Text("Step 4: System Instructions & Prompt Rules", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = systemInstructions,
                                onValueChange = { systemInstructions = it },
                                label = { Text("System Instructions (Persona, questions to ask)") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp),
                                shape = RoundedCornerShape(12.dp)
                            )
                        }

                        item {
                            OutlinedTextField(
                                value = fallbackResponse,
                                onValueChange = { fallbackResponse = it },
                                label = { Text("Fallback Response (When input is unclear)") },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            )
                        }
                    }
                }

                5 -> {
                    // Step 5: Review & Deploy
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        item {
                            Text("Step 5: Review & Deploy AI Agent", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text("Agent Summary", fontWeight = FontWeight.Bold, color = VaaniPurplePrimary)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text("Name: ${if (agentName.isBlank()) "My AI Assistant" else agentName}", fontWeight = FontWeight.SemiBold)
                                    Text("Industry: $businessType • Purpose: $purpose")
                                    Text("Language: ${selectedLanguage.displayName} • Voice: $selectedVoice")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text("Greeting:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("\"$greeting\"", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Action Buttons Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (step > 1) {
                OutlinedButton(
                    onClick = { step-- },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Back")
                }
            } else {
                OutlinedButton(
                    onClick = onCancel,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Cancel")
                }
            }

            Button(
                onClick = {
                    if (step < 5) {
                        step++
                    } else {
                        val newAgent = AgentItem(
                            id = "agent_${System.currentTimeMillis()}",
                            name = if (agentName.isBlank()) "$businessType AI Voice Agent" else agentName,
                            businessType = businessType,
                            purpose = purpose,
                            language = selectedLanguage,
                            voice = selectedVoice,
                            greeting = greeting,
                            systemInstructions = systemInstructions,
                            fallbackResponse = fallbackResponse,
                            createdAt = "2026-08-07"
                        )
                        onSaveAgent(newAgent)
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = VaaniPurplePrimary),
                modifier = Modifier.testTag("wizard_next_deploy_btn")
            ) {
                Text(if (step == 5) "Deploy Agent Now" else "Continue", fontWeight = FontWeight.Bold)
            }
        }
    }
}
