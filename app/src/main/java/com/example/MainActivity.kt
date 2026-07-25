package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.KsegsViewModel
import com.example.ui.components.AdminPublishDialog
import com.example.ui.components.BottomNavigationBar
import com.example.ui.components.FloatingWhatsAppButton
import com.example.ui.components.HeaderTopBar
import com.example.ui.components.OrderDialog
import com.example.ui.components.QuoteDialog
import com.example.ui.screens.AboutCeoScreen
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.ClientDashboardScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OpportunitiesHubScreen
import com.example.ui.screens.ResourcesScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.KsegsPrintsTheme
import kotlinx.coroutines.flow.collectLatest

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KsegsPrintsApp()
        }
    }
}

@Composable
fun KsegsPrintsApp(
    viewModel: KsegsViewModel = viewModel()
) {
    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val isAdminMode by viewModel.isAdminMode.collectAsState()

    val orders by viewModel.allOrders.collectAsState()
    val quotes by viewModel.allQuotes.collectAsState()
    val opportunities by viewModel.allOpportunities.collectAsState()
    val savedOpportunities by viewModel.savedOpportunities.collectAsState()
    val resources by viewModel.filteredResources.collectAsState()
    val savedResources by viewModel.savedResources.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()

    var currentRoute by remember { mutableStateOf("home") }

    // Dialog States
    var showOrderDialog by remember { mutableStateOf(false) }
    var orderDialogInitialTitle by remember { mutableStateOf("Hardcover Thesis Printing") }

    var showQuoteDialog by remember { mutableStateOf(false) }
    var quoteDialogInitialService by remember { mutableStateOf("Academic Support & Project Writing") }

    var showAdminPublishDialog by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.userEvents.collectLatest { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    KsegsPrintsTheme(darkTheme = isDarkMode) {
        Scaffold(
            topBar = {
                HeaderTopBar(
                    isDarkMode = isDarkMode,
                    isAdminMode = isAdminMode,
                    onToggleDarkMode = { viewModel.toggleDarkMode() },
                    onToggleAdminMode = { viewModel.toggleAdminMode() },
                    onNavigateToAbout = { currentRoute = "about" }
                )
            },
            bottomBar = {
                BottomNavigationBar(
                    currentRoute = currentRoute,
                    onNavigate = { route -> currentRoute = route }
                )
            },
            floatingActionButton = {
                FloatingWhatsAppButton()
            },
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            },
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isAdminMode && currentRoute == "dashboard") {
                    AdminDashboardScreen(
                        orders = orders,
                        quotes = quotes,
                        onUpdateOrderStatus = { orderId, newStatus ->
                            viewModel.adminUpdateOrderStatus(orderId, newStatus)
                        },
                        onOpenPublishDialog = { showAdminPublishDialog = true }
                    )
                } else {
                    when (currentRoute) {
                        "home" -> HomeScreen(
                            onNavigateToServices = { currentRoute = "services" },
                            onNavigateToOpportunities = { currentRoute = "opportunities" },
                            onNavigateToResources = { currentRoute = "resources" },
                            onRequestOrder = { serviceTitle ->
                                orderDialogInitialTitle = serviceTitle
                                showOrderDialog = true
                            },
                            onRequestQuote = { serviceTitle ->
                                quoteDialogInitialService = serviceTitle
                                showQuoteDialog = true
                            }
                        )
                        "services" -> ServicesScreen(
                            onRequestOrder = { serviceTitle ->
                                orderDialogInitialTitle = serviceTitle
                                showOrderDialog = true
                            },
                            onRequestQuote = { serviceTitle ->
                                quoteDialogInitialService = serviceTitle
                                showQuoteDialog = true
                            }
                        )
                        "opportunities" -> OpportunitiesHubScreen(
                            opportunities = opportunities,
                            onToggleSave = { opp -> viewModel.toggleSaveOpportunity(opp) }
                        )
                        "resources" -> ResourcesScreen(
                            resources = resources,
                            searchQuery = searchQuery,
                            selectedCategory = selectedCategory,
                            onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                            onCategorySelect = { viewModel.selectCategory(it) },
                            onToggleSave = { res -> viewModel.toggleSaveResource(res) },
                            onDownloadResource = { res -> viewModel.downloadResource(res) },
                            onRequestOrderPrint = { title ->
                                orderDialogInitialTitle = title
                                showOrderDialog = true
                            }
                        )
                        "dashboard" -> ClientDashboardScreen(
                            orders = orders,
                            savedResources = savedResources,
                            savedOpportunities = savedOpportunities
                        )
                        "about" -> AboutCeoScreen()
                        else -> HomeScreen(
                            onNavigateToServices = { currentRoute = "services" },
                            onNavigateToOpportunities = { currentRoute = "opportunities" },
                            onNavigateToResources = { currentRoute = "resources" },
                            onRequestOrder = { serviceTitle ->
                                orderDialogInitialTitle = serviceTitle
                                showOrderDialog = true
                            },
                            onRequestQuote = { serviceTitle ->
                                quoteDialogInitialService = serviceTitle
                                showQuoteDialog = true
                            }
                        )
                    }
                }
            }

            // Order Modal Dialog
            if (showOrderDialog) {
                OrderDialog(
                    initialServiceTitle = orderDialogInitialTitle,
                    onDismiss = { showOrderDialog = false },
                    onSubmitOrder = { serviceTitle, docType, pages, copies, binding, colorOpt, price, file, address, notes ->
                        viewModel.submitPrintOrder(
                            serviceTitle = serviceTitle,
                            documentType = docType,
                            pageCount = pages,
                            copies = copies,
                            bindingType = binding,
                            colorOption = colorOpt,
                            priceEstimate = price,
                            uploadFileName = file,
                            deliveryAddress = address,
                            notes = notes,
                            onSuccess = { currentRoute = "dashboard" }
                        )
                    }
                )
            }

            // Quote Modal Dialog
            if (showQuoteDialog) {
                QuoteDialog(
                    initialServiceType = quoteDialogInitialService,
                    onDismiss = { showQuoteDialog = false },
                    onSubmitQuote = { name, email, phone, service, details, budget ->
                        viewModel.submitQuoteRequest(
                            name = name,
                            email = email,
                            phone = phone,
                            serviceType = service,
                            projectDetails = details,
                            budgetRange = budget,
                            onSuccess = {}
                        )
                    }
                )
            }

            // Admin Publish Modal Dialog
            if (showAdminPublishDialog) {
                AdminPublishDialog(
                    onDismiss = { showAdminPublishDialog = false },
                    onAddOpportunity = { title, cat, inst, deadline, sum, full, featured ->
                        viewModel.adminAddOpportunity(title, cat, inst, deadline, sum, full, featured)
                    },
                    onAddResource = { title, cat, desc, type, size ->
                        viewModel.adminAddResource(title, cat, desc, type, size)
                    }
                )
            }
        }
    }
}
