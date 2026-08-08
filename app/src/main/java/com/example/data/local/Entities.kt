package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "agents")
data class AgentEntity(
    @PrimaryKey val id: String,
    val organizationId: String,
    val name: String,
    val businessType: String,
    val purpose: String,
    val languageName: String,
    val voice: String,
    val greeting: String,
    val systemInstructions: String,
    val temperature: Float,
    val fallbackResponse: String,
    val maxCallDurationSeconds: Int,
    val status: String,
    val totalCalls: Int,
    val leadsGenerated: Int,
    val createdAt: String
)

@Entity(tableName = "calls")
data class CallLogEntity(
    @PrimaryKey val id: String,
    val organizationId: String,
    val agentId: String,
    val agentName: String,
    val callerNumber: String,
    val callerName: String,
    val durationSeconds: Int,
    val languageName: String,
    val status: String,
    val outcome: String,
    val summary: String,
    val transcriptJson: String,
    val intentDetected: String,
    val timestamp: String
)

@Entity(tableName = "leads")
data class LeadEntity(
    @PrimaryKey val id: String,
    val organizationId: String,
    val agentId: String,
    val name: String,
    val phone: String,
    val email: String,
    val businessName: String,
    val source: String,
    val statusLabel: String,
    val notes: String,
    val createdAt: String
)

@Entity(tableName = "knowledge_docs")
data class KnowledgeDocEntity(
    @PrimaryKey val id: String,
    val title: String,
    val type: String,
    val status: String,
    val uploadedAt: String,
    val snippet: String
)

@Entity(tableName = "campaigns")
data class CampaignEntity(
    @PrimaryKey val id: String,
    val name: String,
    val agentName: String,
    val totalContacts: Int,
    val completedCalls: Int,
    val answeredCalls: Int,
    val convertedLeads: Int,
    val status: String,
    val scheduledDate: String
)
