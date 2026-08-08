package com.example.data.local

import com.example.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VaaniFlowRepository(private val dao: VaaniFlowDao) {

    val allAgents: Flow<List<AgentItem>> = dao.getAllAgents().map { entities ->
        entities.map { it.toDomain() }
    }

    val allCalls: Flow<List<CallLogItem>> = dao.getAllCalls().map { entities ->
        entities.map { it.toDomain() }
    }

    val allLeads: Flow<List<LeadItem>> = dao.getAllLeads().map { entities ->
        entities.map { it.toDomain() }
    }

    val allKnowledgeDocs: Flow<List<KnowledgeDocItem>> = dao.getAllKnowledgeDocs().map { entities ->
        entities.map { it.toDomain() }
    }

    val allCampaigns: Flow<List<CampaignItem>> = dao.getAllCampaigns().map { entities ->
        entities.map { it.toDomain() }
    }

    suspend fun insertAgent(agent: AgentItem) {
        dao.insertAgent(agent.toEntity())
    }

    suspend fun updateAgent(agent: AgentItem) {
        dao.updateAgent(agent.toEntity())
    }

    suspend fun deleteAgent(id: String) {
        dao.deleteAgent(id)
    }

    suspend fun insertCall(call: CallLogItem) {
        dao.insertCall(call.toEntity())
    }

    suspend fun insertLead(lead: LeadItem) {
        dao.insertLead(lead.toEntity())
    }

    suspend fun updateLead(lead: LeadItem) {
        dao.updateLead(lead.toEntity())
    }

    suspend fun deleteLead(id: String) {
        dao.deleteLead(id)
    }

    suspend fun insertKnowledgeDoc(doc: KnowledgeDocItem) {
        dao.insertKnowledgeDoc(doc.toEntity())
    }

    suspend fun deleteKnowledgeDoc(id: String) {
        dao.deleteKnowledgeDoc(id)
    }

    suspend fun insertCampaign(campaign: CampaignItem) {
        dao.insertCampaign(campaign.toEntity())
    }

    suspend fun seedInitialDataIfEmpty() {
        if (dao.getAgentCount() == 0) {
            // Seed Agents
            val demoAgents = listOf(
                AgentItem(
                    id = "agent_1",
                    name = "Gurgaon Real Estate Qualifier",
                    businessType = "Real Estate",
                    purpose = "Lead Qualification",
                    language = Language.HINGLISH,
                    voice = "Aditi (Warm & Professional)",
                    greeting = "Namaste! Gurgaon Luxury Homes mein aapka swagat hai. Main aapki kya sahayata kar sakta hoon?",
                    systemInstructions = "You are a polite, knowledgeable Indian real estate assistant. Ask the caller for their budget (e.g., 1.5 Cr to 3 Cr), preferred location (Golf Course Road, Sohna Road), and target move-in date.",
                    temperature = 0.7f,
                    fallbackResponse = "Mujhe samajh nahi aaya. Kya aap thoda detail mein bata sakte hain?",
                    status = "active",
                    totalCalls = 384,
                    leadsGenerated = 112,
                    createdAt = "2026-08-01"
                ),
                AgentItem(
                    id = "agent_2",
                    name = "Apollo Dental Clinic Receptionist",
                    businessType = "Healthcare",
                    purpose = "Appointment Booking",
                    language = Language.HINDI,
                    voice = "Kavya (Soft Female)",
                    greeting = "Namaste! Apollo Dental Clinic mein aapka swagat hai. Kya aap doctor appointment book karna chahte hain?",
                    systemInstructions = "You are an empathetic clinic receptionist. Ask for the patient's name, preferred date/time slot, and primary dental concern.",
                    temperature = 0.6f,
                    fallbackResponse = "Kripya karke apna samay aur date dobara batayein.",
                    status = "active",
                    totalCalls = 245,
                    leadsGenerated = 89,
                    createdAt = "2026-08-03"
                ),
                AgentItem(
                    id = "agent_3",
                    name = "JEE/NEET Academy Counselor",
                    businessType = "Education",
                    purpose = "Admission Enquiry",
                    language = Language.ENGLISH,
                    voice = "Aarav (Energetic Male)",
                    greeting = "Hello! Welcome to Apex Coaching Institute. Are you enquiring for JEE 2027 or NEET preparations?",
                    systemInstructions = "Counsel prospective students for JEE and NEET coaching, highlight scholarship tests, and book a free trial class.",
                    temperature = 0.7f,
                    fallbackResponse = "Could you please clarify your stream and current class?",
                    status = "active",
                    totalCalls = 192,
                    leadsGenerated = 64,
                    createdAt = "2026-08-05"
                )
            )
            demoAgents.forEach { dao.insertAgent(it.toEntity()) }

            // Seed Calls
            val demoCalls = listOf(
                CallLogItem(
                    id = "call_101",
                    agentId = "agent_1",
                    agentName = "Gurgaon Real Estate Qualifier",
                    callerNumber = "+91 98765 43210",
                    callerName = "Rajesh Sharma",
                    durationSeconds = 185,
                    language = Language.HINGLISH,
                    status = "completed",
                    outcome = "Qualified Lead",
                    summary = "Caller interested in 3BHK on Golf Course Extension Road with 2.5 Cr budget. Site visit requested for Sunday.",
                    transcriptJson = """[{"sender":"agent","text":"Namaste! Gurgaon Luxury Homes mein aapka swagat hai. Main aapki kya sahayata kar sakta hoon?","timestamp":"10:02 AM"},{"sender":"user","text":"Haan ji, mujhe Golf Course Extension Road par 3BHK dekhna hai. Budget around 2.5 Cr hai.","timestamp":"10:02 AM"},{"sender":"agent","text":"Boht badhiya sir! Hamare paas DLF Phase 5 ke pass ready-to-move projects hain. Kya aap Sunday ko site visit ke liye comfortable hain?","timestamp":"10:03 AM"},{"sender":"user","text":"Haan, Sunday 11 AM par chalega. Details WhatsApp par bhej do.","timestamp":"10:03 AM"}]""",
                    intentDetected = "Property Visit Booking",
                    timestamp = "2026-08-07 10:02 AM"
                ),
                CallLogItem(
                    id = "call_102",
                    agentId = "agent_2",
                    agentName = "Apollo Dental Clinic Receptionist",
                    callerNumber = "+91 91234 56789",
                    callerName = "Pooja Verma",
                    durationSeconds = 120,
                    language = Language.HINDI,
                    status = "completed",
                    outcome = "Appointment Booked",
                    summary = "Patient booked teeth whitening slot for tomorrow 4:00 PM with Dr. Mehta.",
                    transcriptJson = """[{"sender":"agent","text":"Namaste! Apollo Dental Clinic mein aapka swagat hai. Kya aap appointment book karna chahte hain?","timestamp":"09:15 AM"},{"sender":"user","text":"Ji, mujhe kal shaam ko teeth cleaning ke liye aana hai. Slot milega?","timestamp":"09:15 AM"},{"sender":"agent","text":"Bilkul ma'am. Kal 4:00 PM par Dr. Mehta ka slot khaali hai. Kya main aapka naam confirm kar doon?","timestamp":"09:16 AM"}]""",
                    intentDetected = "Dental Appointment",
                    timestamp = "2026-08-07 09:15 AM"
                ),
                CallLogItem(
                    id = "call_103",
                    agentId = "agent_3",
                    agentName = "JEE/NEET Academy Counselor",
                    callerNumber = "+91 99887 76655",
                    callerName = "Amit Patel",
                    durationSeconds = 210,
                    language = Language.ENGLISH,
                    status = "completed",
                    outcome = "Inquiry Solved",
                    summary = "Parent enquired about Class 11 JEE integrated batch fee structure and weekend batch options.",
                    transcriptJson = """[{"sender":"agent","text":"Hello! Welcome to Apex Coaching. Are you enquiring for JEE 2027 or NEET preparations?","timestamp":"08:45 AM"},{"sender":"user","text":"My son is in Class 11. I want information on weekend JEE batches and scholarship test dates.","timestamp":"08:46 AM"}]""",
                    intentDetected = "Fee & Batch Enquiry",
                    timestamp = "2026-08-06 04:30 PM"
                )
            )
            demoCalls.forEach { dao.insertCall(it.toEntity()) }

            // Seed Leads
            val demoLeads = listOf(
                LeadItem(
                    id = "lead_1",
                    agentId = "agent_1",
                    name = "Rajesh Sharma",
                    phone = "+91 98765 43210",
                    email = "rajesh.sharma@example.com",
                    businessName = "Real Estate Prospect",
                    source = "AI Inbound Call",
                    status = LeadStatus.QUALIFIED,
                    notes = "Budget 2.5 Cr. Wants 3BHK on Golf Course Ext. Site visit booked for Sunday 11 AM.",
                    createdAt = "2026-08-07"
                ),
                LeadItem(
                    id = "lead_2",
                    agentId = "agent_2",
                    name = "Pooja Verma",
                    phone = "+91 91234 56789",
                    email = "pooja.v@example.com",
                    businessName = "Dental Patient",
                    source = "AI Inbound Call",
                    status = LeadStatus.APPOINTMENT,
                    notes = "Appointment confirmed with Dr. Mehta for 4 PM tomorrow.",
                    createdAt = "2026-08-07"
                ),
                LeadItem(
                    id = "lead_3",
                    agentId = "agent_3",
                    name = "Amit Patel",
                    phone = "+91 99887 76655",
                    email = "apatel@example.com",
                    businessName = "Apex Coaching Prospect",
                    source = "Outbound Campaign",
                    status = LeadStatus.INTERESTED,
                    notes = "Requested scholarship brochure on WhatsApp.",
                    createdAt = "2026-08-06"
                ),
                LeadItem(
                    id = "lead_4",
                    agentId = "agent_1",
                    name = "Vikram Malhotra",
                    phone = "+91 98111 22334",
                    email = "vikram.m@example.com",
                    businessName = "Commercial Investor",
                    source = "Website Call Widget",
                    status = LeadStatus.CONVERTED,
                    notes = "Signed booking agreement for retail shop plot in Sector 82.",
                    createdAt = "2026-08-04"
                )
            )
            demoLeads.forEach { dao.insertLead(it.toEntity()) }

            // Seed Knowledge Docs
            val demoDocs = listOf(
                KnowledgeDocItem(
                    id = "doc_1",
                    title = "Gurgaon_Luxury_Projects_Catalog_2026.pdf",
                    type = "PDF",
                    status = "Indexed",
                    uploadedAt = "2026-08-01",
                    snippet = "Contains floor plans, pricing sheets, and amenity details for Golf Course Extension Road properties."
                ),
                KnowledgeDocItem(
                    id = "doc_2",
                    title = "Apollo_Clinic_FAQs_and_Schedules.docx",
                    type = "DOCX",
                    status = "Indexed",
                    uploadedAt = "2026-08-02",
                    snippet = "Doctor availability times, treatment prices (cleaning, root canal, whitening), emergency contact protocols."
                ),
                KnowledgeDocItem(
                    id = "doc_3",
                    title = "Apex_JEE_NEET_Fee_Structure.txt",
                    type = "TXT",
                    status = "Indexed",
                    uploadedAt = "2026-08-03",
                    snippet = "Batch schedules, installment options, ASAT scholarship test dates and syllabus."
                )
            )
            demoDocs.forEach { dao.insertKnowledgeDoc(it.toEntity()) }

            // Seed Campaigns
            val demoCampaigns = listOf(
                CampaignItem(
                    id = "camp_1",
                    name = "August Real Estate Re-engagement",
                    agentName = "Gurgaon Real Estate Qualifier",
                    totalContacts = 500,
                    completedCalls = 420,
                    answeredCalls = 310,
                    convertedLeads = 68,
                    status = "Active",
                    scheduledDate = "2026-08-06"
                ),
                CampaignItem(
                    id = "camp_2",
                    name = "Monsoon Dental Checkup Outreach",
                    agentName = "Apollo Dental Clinic Receptionist",
                    totalContacts = 250,
                    completedCalls = 250,
                    answeredCalls = 195,
                    convertedLeads = 42,
                    status = "Completed",
                    scheduledDate = "2026-08-02"
                )
            )
            demoCampaigns.forEach { dao.insertCampaign(it.toEntity()) }
        }
    }

    // Mapping Helpers
    private fun AgentEntity.toDomain() = AgentItem(
        id = id,
        organizationId = organizationId,
        name = name,
        businessType = businessType,
        purpose = purpose,
        language = Language.entries.firstOrNull { it.displayName.equals(languageName, ignoreCase = true) } ?: Language.HINGLISH,
        voice = voice,
        greeting = greeting,
        systemInstructions = systemInstructions,
        temperature = temperature,
        fallbackResponse = fallbackResponse,
        maxCallDurationSeconds = maxCallDurationSeconds,
        status = status,
        totalCalls = totalCalls,
        leadsGenerated = leadsGenerated,
        createdAt = createdAt
    )

    private fun AgentItem.toEntity() = AgentEntity(
        id = id,
        organizationId = organizationId,
        name = name,
        businessType = businessType,
        purpose = purpose,
        languageName = language.displayName,
        voice = voice,
        greeting = greeting,
        systemInstructions = systemInstructions,
        temperature = temperature,
        fallbackResponse = fallbackResponse,
        maxCallDurationSeconds = maxCallDurationSeconds,
        status = status,
        totalCalls = totalCalls,
        leadsGenerated = leadsGenerated,
        createdAt = createdAt
    )

    private fun CallLogEntity.toDomain() = CallLogItem(
        id = id,
        organizationId = organizationId,
        agentId = agentId,
        agentName = agentName,
        callerNumber = callerNumber,
        callerName = callerName,
        durationSeconds = durationSeconds,
        language = Language.entries.firstOrNull { it.displayName.equals(languageName, ignoreCase = true) } ?: Language.HINGLISH,
        status = status,
        outcome = outcome,
        summary = summary,
        transcriptJson = transcriptJson,
        intentDetected = intentDetected,
        timestamp = timestamp
    )

    private fun CallLogItem.toEntity() = CallLogEntity(
        id = id,
        organizationId = organizationId,
        agentId = agentId,
        agentName = agentName,
        callerNumber = callerNumber,
        callerName = callerName,
        durationSeconds = durationSeconds,
        languageName = language.displayName,
        status = status,
        outcome = outcome,
        summary = summary,
        transcriptJson = transcriptJson,
        intentDetected = intentDetected,
        timestamp = timestamp
    )

    private fun LeadEntity.toDomain() = LeadItem(
        id = id,
        organizationId = organizationId,
        agentId = agentId,
        name = name,
        phone = phone,
        email = email,
        businessName = businessName,
        source = source,
        status = LeadStatus.entries.firstOrNull { it.label.equals(statusLabel, ignoreCase = true) } ?: LeadStatus.NEW,
        notes = notes,
        createdAt = createdAt
    )

    private fun LeadItem.toEntity() = LeadEntity(
        id = id,
        organizationId = organizationId,
        agentId = agentId,
        name = name,
        phone = phone,
        email = email,
        businessName = businessName,
        source = source,
        statusLabel = status.label,
        notes = notes,
        createdAt = createdAt
    )

    private fun KnowledgeDocEntity.toDomain() = KnowledgeDocItem(
        id = id,
        title = title,
        type = type,
        status = status,
        uploadedAt = uploadedAt,
        snippet = snippet
    )

    private fun KnowledgeDocItem.toEntity() = KnowledgeDocEntity(
        id = id,
        title = title,
        type = type,
        status = status,
        uploadedAt = uploadedAt,
        snippet = snippet
    )

    private fun CampaignEntity.toDomain() = CampaignItem(
        id = id,
        name = name,
        agentName = agentName,
        totalContacts = totalContacts,
        completedCalls = completedCalls,
        answeredCalls = answeredCalls,
        convertedLeads = convertedLeads,
        status = status,
        scheduledDate = scheduledDate
    )

    private fun CampaignItem.toEntity() = CampaignEntity(
        id = id,
        name = name,
        agentName = agentName,
        totalContacts = totalContacts,
        completedCalls = completedCalls,
        answeredCalls = answeredCalls,
        convertedLeads = convertedLeads,
        status = status,
        scheduledDate = scheduledDate
    )
}
