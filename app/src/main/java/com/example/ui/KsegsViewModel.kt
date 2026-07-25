package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.KsegsDatabase
import com.example.data.KsegsRepository
import com.example.data.OpportunityItem
import com.example.data.PrintOrder
import com.example.data.QuoteRequest
import com.example.data.ResourceItem
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class KsegsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: KsegsRepository

    init {
        val database = KsegsDatabase.getDatabase(application, viewModelScope)
        repository = KsegsRepository(
            database.printOrderDao(),
            database.resourceDao(),
            database.quoteDao(),
            database.opportunityDao()
        )
    }

    // UI state flows
    val allOrders: StateFlow<List<PrintOrder>> = repository.allOrders
        .toStateFlow(emptyList())

    val allQuotes: StateFlow<List<QuoteRequest>> = repository.allQuotes
        .toStateFlow(emptyList())

    val allOpportunities: StateFlow<List<OpportunityItem>> = repository.allOpportunities
        .toStateFlow(emptyList())

    val savedOpportunities: StateFlow<List<OpportunityItem>> = repository.savedOpportunities
        .toStateFlow(emptyList())

    // Search and filter state for Resource Library
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    val filteredResources: StateFlow<List<ResourceItem>> = combine(
        repository.allResources,
        _searchQuery,
        _selectedCategory
    ) { resources, query, category ->
        resources.filter { item ->
            val matchesQuery = query.isBlank() ||
                    item.title.contains(query, ignoreCase = true) ||
                    item.description.contains(query, ignoreCase = true)
            val matchesCategory = category == "All" || item.category.equals(category, ignoreCase = true)
            matchesQuery && matchesCategory
        }
    }.toStateFlow(emptyList())

    val savedResources: StateFlow<List<ResourceItem>> = repository.savedResources
        .toStateFlow(emptyList())

    // Dark Mode state
    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    // Admin Mode toggle
    private val _isAdminMode = MutableStateFlow(false)
    val isAdminMode: StateFlow<Boolean> = _isAdminMode.asStateFlow()

    // Message events
    private val _userEvents = MutableSharedFlow<String>()
    val userEvents: SharedFlow<String> = _userEvents.asSharedFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun toggleDarkMode() {
        _isDarkMode.value = !_isDarkMode.value
    }

    fun toggleAdminMode() {
        _isAdminMode.value = !_isAdminMode.value
        viewModelScope.launch {
            _userEvents.emit(if (_isAdminMode.value) "Switched to Admin Dashboard" else "Switched to Client View")
        }
    }

    fun toggleSaveResource(resource: ResourceItem) {
        viewModelScope.launch {
            val newSaveState = !resource.isSaved
            repository.toggleSaveResource(resource.id, newSaveState)
            _userEvents.emit(if (newSaveState) "Saved '${resource.title}'" else "Removed from saved resources")
        }
    }

    fun downloadResource(resource: ResourceItem) {
        viewModelScope.launch {
            repository.recordResourceDownload(resource.id)
            _userEvents.emit("Downloading '${resource.title}' (${resource.fileSize})...")
        }
    }

    fun toggleSaveOpportunity(item: OpportunityItem) {
        viewModelScope.launch {
            val newSaveState = !item.isSaved
            repository.toggleSaveOpportunity(item.id, newSaveState)
            _userEvents.emit(if (newSaveState) "Saved opportunity: ${item.title}" else "Unsaved opportunity")
        }
    }

    // Submit Instant Print Order
    fun submitPrintOrder(
        serviceTitle: String,
        documentType: String,
        pageCount: Int,
        copies: Int,
        bindingType: String,
        colorOption: String,
        priceEstimate: Double,
        uploadFileName: String,
        deliveryAddress: String,
        notes: String,
        onSuccess: (String) -> Unit
    ) {
        viewModelScope.launch {
            val orderNum = repository.createPrintOrder(
                serviceTitle = serviceTitle,
                documentType = documentType,
                pageCount = pageCount,
                copies = copies,
                bindingType = bindingType,
                colorOption = colorOption,
                priceEstimate = priceEstimate,
                uploadFileName = if (uploadFileName.isBlank()) "Document_Print_File.pdf" else uploadFileName,
                deliveryAddress = deliveryAddress,
                notes = notes
            )
            _userEvents.emit("Order $orderNum created successfully!")
            onSuccess(orderNum)
        }
    }

    // Submit Quote Request
    fun submitQuoteRequest(
        name: String,
        email: String,
        phone: String,
        serviceType: String,
        projectDetails: String,
        budgetRange: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            repository.submitQuoteRequest(
                name = name,
                email = email,
                phone = phone,
                serviceType = serviceType,
                projectDetails = projectDetails,
                budgetRange = budgetRange
            )
            _userEvents.emit("Quote request for '$serviceType' submitted!")
            onSuccess()
        }
    }

    // Admin: Update Order Status
    fun adminUpdateOrderStatus(orderId: Long, newStatus: String) {
        viewModelScope.launch {
            repository.updateOrderStatus(orderId, newStatus)
            _userEvents.emit("Order #$orderId status updated to $newStatus")
        }
    }

    // Admin: Publish new Opportunity
    fun adminAddOpportunity(
        title: String,
        category: String,
        institution: String,
        deadline: String,
        summary: String,
        fullDetails: String,
        isFeatured: Boolean
    ) {
        viewModelScope.launch {
            repository.addOpportunity(title, category, institution, deadline, summary, fullDetails, isFeatured)
            _userEvents.emit("Published new opportunity: $title")
        }
    }

    // Admin: Upload new Resource
    fun adminAddResource(
        title: String,
        category: String,
        description: String,
        fileType: String,
        fileSize: String
    ) {
        viewModelScope.launch {
            repository.addResource(title, category, description, fileType, fileSize)
            _userEvents.emit("Added resource material: $title")
        }
    }

    private fun <T> kotlinx.coroutines.flow.Flow<T>.toStateFlow(initialValue: T): StateFlow<T> {
        val flow = this
        val stateFlow = MutableStateFlow(initialValue)
        viewModelScope.launch {
            flow.collect { stateFlow.value = it }
        }
        return stateFlow.asStateFlow()
    }
}
