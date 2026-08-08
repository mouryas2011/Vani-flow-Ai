package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.AppDatabase
import com.example.data.local.VaaniFlowRepository
import com.example.data.model.*
import com.example.ui.screens.dashboard.*
import com.example.ui.screens.public.*
import com.example.ui.theme.VaaniFlowTheme
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary
import kotlinx.coroutines.launch

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    // Public
    object Landing : Screen("landing", "VaaniFlow AI", Icons.Default.Home)
    object Features : Screen("features", "Features", Icons.Default.FeaturedPlayList)
    object UseCases : Screen("use_cases", "Use Cases", Icons.Default.Business)
    object PublicIntegrations : Screen("public_integrations", "Integrations", Icons.Default.Extension)
    object Pricing : Screen("pricing", "Pricing", Icons.Default.Payments)
    object AboutContact : Screen("about", "About & Contact", Icons.Default.Info)
    object Auth : Screen("auth", "Sign In", Icons.Default.Lock)

    // Dashboard Console
    object DashboardHome : Screen("dashboard_home", "Dashboard", Icons.Default.Dashboard)
    object AgentsList : Screen("agents_list", "AI Agents", Icons.Default.SmartToy)
    object AgentWizard : Screen("agent_wizard", "Create Agent", Icons.Default.Add)
    object AgentTestConsole : Screen("agent_test", "Agent Test Simulator", Icons.Default.Mic)
    object CallLogs : Screen("call_logs", "Call Logs", Icons.Default.Call)
    object Leads : Screen("leads", "Leads", Icons.Default.People)
    object KnowledgeBase : Screen("knowledge_base", "Knowledge Base", Icons.Default.MenuBook)
    object Campaigns : Screen("campaigns", "Campaigns", Icons.Default.Campaign)
    object Integrations : Screen("integrations", "Integrations", Icons.Default.Extension)
    object PhoneNumbers : Screen("phone_numbers", "Phone Numbers", Icons.Default.Phone)
    object Analytics : Screen("analytics", "Analytics", Icons.Default.BarChart)
    object Billing : Screen("billing", "Billing", Icons.Default.CreditCard)
    object Settings : Screen("settings", "Settings", Icons.Default.Settings)
    object Admin : Screen("admin", "Admin", Icons.Default.AdminPanelSettings)
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = AppDatabase.getDatabase(this)
        val repository = VaaniFlowRepository(db.vaaniFlowDao())

        setContent {
            VaaniFlowTheme {
                val coroutineScope = rememberCoroutineScope()

                LaunchedEffect(Unit) {
                    repository.seedInitialDataIfEmpty()
                }

                val agents by repository.allAgents.collectAsState(initial = emptyList())
                val calls by repository.allCalls.collectAsState(initial = emptyList())
                val leads by repository.allLeads.collectAsState(initial = emptyList())
                val docs by repository.allKnowledgeDocs.collectAsState(initial = emptyList())
                val campaigns by repository.allCampaigns.collectAsState(initial = emptyList())

                var currentScreen by remember { mutableStateOf<Screen>(Screen.Landing) }
                var isAuthenticated by remember { mutableStateOf(false) }
                var selectedAgentForTestId by remember { mutableStateOf<String?>(null) }

                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ModalDrawerSheet(
                            modifier = Modifier.width(280.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = VaaniPurplePrimary,
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(imageVector = Icons.Default.Mic, contentDescription = null, tint = Color.White)
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text("VaaniFlow AI", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                                }

                                Spacer(modifier = Modifier.height(16.dp))
                                HorizontalDivider()
                                Spacer(modifier = Modifier.height(16.dp))

                                Text("PUBLIC PAGES", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(modifier = Modifier.height(8.dp))

                                val publicScreens = listOf(Screen.Landing, Screen.Features, Screen.UseCases, Screen.PublicIntegrations, Screen.Pricing, Screen.AboutContact)
                                publicScreens.forEach { scr ->
                                    NavigationDrawerItem(
                                        label = { Text(scr.title) },
                                        selected = currentScreen == scr,
                                        icon = { Icon(scr.icon, contentDescription = null) },
                                        onClick = {
                                            currentScreen = scr
                                            coroutineScope.launch { drawerState.close() }
                                        },
                                        modifier = Modifier.padding(vertical = 2.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(16.dp))
                                Text("CONSOLE & WORKSPACE", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(modifier = Modifier.height(8.dp))

                                val consoleScreens = listOf(
                                    Screen.DashboardHome, Screen.AgentsList, Screen.CallLogs, Screen.Leads,
                                    Screen.KnowledgeBase, Screen.Campaigns, Screen.Integrations, Screen.PhoneNumbers,
                                    Screen.Analytics, Screen.Billing, Screen.Settings, Screen.Admin
                                )

                                consoleScreens.forEach { scr ->
                                    NavigationDrawerItem(
                                        label = { Text(scr.title) },
                                        selected = currentScreen == scr,
                                        icon = { Icon(scr.icon, contentDescription = null) },
                                        onClick = {
                                            currentScreen = scr
                                            isAuthenticated = true
                                            coroutineScope.launch { drawerState.close() }
                                        },
                                        modifier = Modifier.padding(vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }
                ) {
                    Scaffold(
                        topBar = {
                            OptInTopAppBar(
                                title = currentScreen.title,
                                isConsole = isAuthenticated || currentScreen is Screen.DashboardHome,
                                onOpenDrawer = { coroutineScope.launch { drawerState.open() } },
                                onNavigateToAuth = { currentScreen = Screen.Auth },
                                onNavigateToCreateAgent = { currentScreen = Screen.AgentWizard }
                            )
                        },
                        bottomBar = {
                            // Public Bottom Nav for quick access
                            if (!isAuthenticated && currentScreen in listOf(Screen.Landing, Screen.Features, Screen.UseCases, Screen.Pricing, Screen.AboutContact)) {
                                NavigationBar {
                                    val navItems = listOf(Screen.Landing, Screen.Features, Screen.Pricing, Screen.Auth)
                                    navItems.forEach { scr ->
                                        NavigationBarItem(
                                            selected = currentScreen == scr,
                                            onClick = { currentScreen = scr },
                                            icon = { Icon(scr.icon, contentDescription = scr.title) },
                                            label = { Text(scr.title) }
                                        )
                                    }
                                }
                            } else if (isAuthenticated || currentScreen !in listOf(Screen.Landing, Screen.Features, Screen.UseCases, Screen.Pricing, Screen.AboutContact, Screen.Auth)) {
                                // Console Bottom Nav
                                NavigationBar {
                                    val consoleNavItems = listOf(Screen.DashboardHome, Screen.AgentsList, Screen.CallLogs, Screen.Leads)
                                    consoleNavItems.forEach { scr ->
                                        NavigationBarItem(
                                            selected = currentScreen == scr,
                                            onClick = { currentScreen = scr },
                                            icon = { Icon(scr.icon, contentDescription = scr.title) },
                                            label = { Text(scr.title) }
                                        )
                                    }
                                }
                            }
                        },
                        floatingActionButton = {
                            if (currentScreen in listOf(Screen.DashboardHome, Screen.AgentsList)) {
                                FloatingActionButton(
                                    onClick = { currentScreen = Screen.AgentWizard },
                                    containerColor = VaaniPurplePrimary,
                                    contentColor = Color.White,
                                    modifier = Modifier.testTag("global_fab_create_agent")
                                ) {
                                    Icon(imageVector = Icons.Default.Add, contentDescription = "Create Agent")
                                }
                            }
                        }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            when (currentScreen) {
                                is Screen.Landing -> LandingScreen(
                                    onNavigateToCreateAgent = {
                                        isAuthenticated = true
                                        currentScreen = Screen.AgentWizard
                                    },
                                    onNavigateToLogin = { currentScreen = Screen.Auth },
                                    onNavigateToPricing = { currentScreen = Screen.Pricing },
                                    onNavigateToFeatures = { currentScreen = Screen.Features }
                                )

                                is Screen.Features -> PublicFeaturesScreen(
                                    onNavigateToCreateAgent = {
                                        isAuthenticated = true
                                        currentScreen = Screen.AgentWizard
                                    }
                                )

                                is Screen.UseCases -> PublicUseCasesScreen()

                                is Screen.PublicIntegrations -> PublicIntegrationsScreen()

                                is Screen.Pricing -> PublicPricingScreen(
                                    onSelectPlan = {
                                        isAuthenticated = true
                                        currentScreen = Screen.DashboardHome
                                    }
                                )

                                is Screen.AboutContact -> PublicAboutContactScreen()

                                is Screen.Auth -> AuthScreen(
                                    onAuthSuccess = {
                                        isAuthenticated = true
                                        currentScreen = Screen.DashboardHome
                                    }
                                )

                                is Screen.DashboardHome -> DashboardHomeScreen(
                                    agents = agents,
                                    calls = calls,
                                    onNavigateToCreateAgent = { currentScreen = Screen.AgentWizard },
                                    onNavigateToTestAgent = { agentId ->
                                        selectedAgentForTestId = agentId
                                        currentScreen = Screen.AgentTestConsole
                                    },
                                    onNavigateToCalls = { currentScreen = Screen.CallLogs }
                                )

                                is Screen.AgentsList -> AgentsListScreen(
                                    agents = agents,
                                    onNavigateToCreateAgent = { currentScreen = Screen.AgentWizard },
                                    onNavigateToTestAgent = { agentId ->
                                        selectedAgentForTestId = agentId
                                        currentScreen = Screen.AgentTestConsole
                                    },
                                    onDeleteAgent = { agentId ->
                                        coroutineScope.launch { repository.deleteAgent(agentId) }
                                    },
                                    onTogglePauseAgent = { agent ->
                                        val newStatus = if (agent.status == "active") "paused" else "active"
                                        coroutineScope.launch { repository.updateAgent(agent.copy(status = newStatus)) }
                                    }
                                )

                                is Screen.AgentWizard -> AgentWizardScreen(
                                    onSaveAgent = { newAgent ->
                                        coroutineScope.launch {
                                            repository.insertAgent(newAgent)
                                            selectedAgentForTestId = newAgent.id
                                            currentScreen = Screen.AgentTestConsole
                                        }
                                    },
                                    onCancel = { currentScreen = Screen.AgentsList }
                                )

                                is Screen.AgentTestConsole -> {
                                    val targetAgent = agents.firstOrNull { it.id == selectedAgentForTestId } ?: agents.firstOrNull()
                                    AgentTestConsoleScreen(
                                        agent = targetAgent,
                                        onBack = { currentScreen = Screen.AgentsList }
                                    )
                                }

                                is Screen.CallLogs -> CallLogsScreen(calls = calls)

                                is Screen.Leads -> LeadsScreen(
                                    leads = leads,
                                    onUpdateLead = { updated ->
                                        coroutineScope.launch { repository.updateLead(updated) }
                                    },
                                    onDeleteLead = { leadId ->
                                        coroutineScope.launch { repository.deleteLead(leadId) }
                                    }
                                )

                                is Screen.KnowledgeBase -> KnowledgeBaseScreen(
                                    docs = docs,
                                    onAddDoc = { doc ->
                                        coroutineScope.launch { repository.insertKnowledgeDoc(doc) }
                                    },
                                    onDeleteDoc = { docId ->
                                        coroutineScope.launch { repository.deleteKnowledgeDoc(docId) }
                                    }
                                )

                                is Screen.Campaigns -> CampaignsScreen(
                                    campaigns = campaigns,
                                    onAddCampaign = { camp ->
                                        coroutineScope.launch { repository.insertCampaign(camp) }
                                    }
                                )

                                is Screen.Integrations -> IntegrationsScreen()

                                is Screen.PhoneNumbers -> PhoneNumbersScreen()

                                is Screen.Analytics -> AnalyticsScreen()

                                is Screen.Billing -> BillingScreen()

                                is Screen.Settings -> SettingsScreen()

                                is Screen.Admin -> AdminScreen()
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OptInTopAppBar(
    title: String,
    isConsole: Boolean,
    onOpenDrawer: () -> Unit,
    onNavigateToAuth: () -> Unit,
    onNavigateToCreateAgent: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = VaaniPurplePrimary,
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(imageVector = Icons.Default.Mic, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = onOpenDrawer) {
                Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
            }
        },
        actions = {
            if (!isConsole) {
                TextButton(onClick = onNavigateToAuth) {
                    Text("Sign In", fontWeight = FontWeight.Bold, color = VaaniPurplePrimary)
                }
            } else {
                IconButton(onClick = onNavigateToCreateAgent) {
                    Icon(imageVector = Icons.Default.AddCircleOutline, contentDescription = "Create Agent", tint = VaaniPurplePrimary)
                }
            }
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}
