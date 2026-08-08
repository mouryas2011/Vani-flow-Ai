package com.example.data.model

enum class Language(val displayName: String, val code: String) {
    HINGLISH("Hinglish", "hi-IN"),
    HINDI("Hindi", "hi-IN"),
    ENGLISH("English", "en-IN"),
    MARATHI("Marathi", "mr-IN"),
    GUJARATI("Gujarati", "gu-IN"),
    BENGALI("Bengali", "bn-IN"),
    TAMIL("Tamil", "ta-IN"),
    TELUGU("Telugu", "te-IN"),
    KANNADA("Kannada", "kn-IN"),
    MALAYALAM("Malayalam", "ml-IN"),
    PUNJABI("Punjabi", "pa-IN")
}

enum class LeadStatus(val label: String) {
    NEW("New"),
    CONTACTED("Contacted"),
    QUALIFIED("Qualified"),
    INTERESTED("Interested"),
    APPOINTMENT("Appointment"),
    CONVERTED("Converted"),
    LOST("Lost")
}

data class UserProfile(
    val uid: String,
    val email: String,
    val displayName: String,
    val organizationId: String,
    val role: String = "Owner" // Owner, Admin, Manager, Member
)

data class AgentItem(
    val id: String,
    val organizationId: String = "org_default",
    val name: String,
    val businessType: String,
    val purpose: String,
    val language: Language,
    val voice: String,
    val greeting: String,
    val systemInstructions: String,
    val temperature: Float = 0.7f,
    val fallbackResponse: String = "Mujhe samajh nahi aaya. Kya aap thoda detail mein bata sakte hain?",
    val maxCallDurationSeconds: Int = 300,
    val status: String = "active", // active, paused, draft
    val totalCalls: Int = 0,
    val leadsGenerated: Int = 0,
    val createdAt: String = "2026-08-01"
)

data class TranscriptItem(
    val sender: String, // "agent" or "user"
    val text: String,
    val timestamp: String
)

data class CallLogItem(
    val id: String,
    val organizationId: String = "org_default",
    val agentId: String,
    val agentName: String,
    val callerNumber: String,
    val callerName: String = "Unknown Caller",
    val durationSeconds: Int,
    val language: Language,
    val status: String, // completed, missed, failed, transferred
    val outcome: String, // Qualified Lead, Appointment Booked, Inquiry Solved, Unreachable, Escalated
    val summary: String,
    val transcriptJson: String, // Serialized list of TranscriptItem
    val intentDetected: String,
    val timestamp: String
)

data class LeadItem(
    val id: String,
    val organizationId: String = "org_default",
    val agentId: String,
    val name: String,
    val phone: String,
    val email: String = "",
    val businessName: String = "",
    val source: String = "Inbound Call",
    val status: LeadStatus = LeadStatus.NEW,
    val notes: String = "",
    val createdAt: String = "2026-08-05"
)

data class KnowledgeDocItem(
    val id: String,
    val title: String,
    val type: String, // PDF, TXT, DOCX, URL, Raw Text
    val status: String = "Indexed", // Indexed, Processing
    val uploadedAt: String = "2026-08-02",
    val snippet: String = ""
)

data class CampaignItem(
    val id: String,
    val name: String,
    val agentName: String,
    val totalContacts: Int,
    val completedCalls: Int,
    val answeredCalls: Int,
    val convertedLeads: Int,
    val status: String = "Active", // Active, Scheduled, Completed
    val scheduledDate: String = "2026-08-10"
)

data class IntegrationItem(
    val id: String,
    val name: String,
    val description: String,
    val category: String,
    val isConnected: Boolean = false,
    val iconName: String
)

data class PhoneNumberItem(
    val id: String,
    val number: String,
    val provider: String, // Exotel, Twilio, Vonage, Plivo
    val assignedAgentName: String,
    val country: String = "India (+91)",
    val status: String = "Active"
)
