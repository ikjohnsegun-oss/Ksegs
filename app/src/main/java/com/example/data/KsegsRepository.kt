package com.example.data

import kotlinx.coroutines.flow.Flow

class KsegsRepository(
    private val printOrderDao: PrintOrderDao,
    private val resourceDao: ResourceDao,
    private val quoteDao: QuoteDao,
    private val opportunityDao: OpportunityDao
) {
    val allOrders: Flow<List<PrintOrder>> = printOrderDao.getAllOrders()
    val allResources: Flow<List<ResourceItem>> = resourceDao.getAllResources()
    val savedResources: Flow<List<ResourceItem>> = resourceDao.getSavedResources()
    val allQuotes: Flow<List<QuoteRequest>> = quoteDao.getAllQuotes()
    val allOpportunities: Flow<List<OpportunityItem>> = opportunityDao.getAllOpportunities()
    val savedOpportunities: Flow<List<OpportunityItem>> = opportunityDao.getSavedOpportunities()

    fun searchResources(query: String): Flow<List<ResourceItem>> {
        return if (query.isBlank()) {
            resourceDao.getAllResources()
        } else {
            resourceDao.searchResources(query)
        }
    }

    suspend fun createPrintOrder(
        serviceTitle: String,
        documentType: String,
        pageCount: Int,
        copies: Int,
        bindingType: String,
        colorOption: String,
        priceEstimate: Double,
        uploadFileName: String,
        deliveryAddress: String,
        notes: String
    ): String {
        val randomNum = (1000..9999).random()
        val orderNum = "KP-$randomNum"
        val order = PrintOrder(
            orderNumber = orderNum,
            serviceTitle = serviceTitle,
            documentType = documentType,
            pageCount = pageCount,
            copies = copies,
            bindingType = bindingType,
            colorOption = colorOption,
            priceEstimate = priceEstimate,
            status = "Pending",
            uploadFileName = uploadFileName,
            deliveryAddress = deliveryAddress,
            notes = notes
        )
        printOrderDao.insertOrder(order)
        return orderNum
    }

    suspend fun updateOrderStatus(id: Long, newStatus: String) {
        printOrderDao.updateOrderStatus(id, newStatus)
    }

    suspend fun toggleSaveResource(id: Long, isSaved: Boolean) {
        resourceDao.toggleSaveResource(id, isSaved)
    }

    suspend fun recordResourceDownload(id: Long) {
        resourceDao.incrementDownloadCount(id)
    }

    suspend fun submitQuoteRequest(
        name: String,
        email: String,
        phone: String,
        serviceType: String,
        projectDetails: String,
        budgetRange: String
    ): Long {
        val quote = QuoteRequest(
            name = name,
            email = email,
            phone = phone,
            serviceType = serviceType,
            projectDetails = projectDetails,
            budgetRange = budgetRange
        )
        return quoteDao.insertQuote(quote)
    }

    suspend fun updateQuoteStatus(id: Long, status: String) {
        quoteDao.updateQuoteStatus(id, status)
    }

    suspend fun toggleSaveOpportunity(id: Long, isSaved: Boolean) {
        opportunityDao.toggleSaveOpportunity(id, isSaved)
    }

    suspend fun addOpportunity(
        title: String,
        category: String,
        institution: String,
        deadline: String,
        summary: String,
        fullDetails: String,
        isFeatured: Boolean
    ) {
        opportunityDao.insertOpportunity(
            OpportunityItem(
                title = title,
                category = category,
                institutionOrProvider = institution,
                deadlineOrDate = deadline,
                summary = summary,
                fullDetails = fullDetails,
                isFeatured = isFeatured
            )
        )
    }

    suspend fun addResource(
        title: String,
        category: String,
        description: String,
        fileType: String,
        fileSize: String
    ) {
        resourceDao.insertResource(
            ResourceItem(
                title = title,
                category = category,
                description = description,
                fileType = fileType,
                fileSize = fileSize
            )
        )
    }
}
