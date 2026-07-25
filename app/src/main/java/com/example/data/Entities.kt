package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "print_orders")
data class PrintOrder(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val orderNumber: String,
    val serviceTitle: String,
    val documentType: String, // e.g. "Hardcover Thesis", "Flyers", "Project Binding", "Certificates"
    val pageCount: Int,
    val copies: Int,
    val bindingType: String, // e.g. "Spiral", "Hardcover Gold Embossed", "Softcover", "Stapled"
    val colorOption: String, // "Full Color", "Black & White", "Color Covers Only"
    val priceEstimate: Double,
    val status: String, // "Pending", "Processing", "Printing", "Ready for Pickup", "Delivered"
    val timestamp: Long = System.currentTimeMillis(),
    val uploadFileName: String = "",
    val deliveryAddress: String = "",
    val notes: String = ""
)

@Entity(tableName = "resources")
data class ResourceItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String, // "Past Questions", "Thesis Framework", "Template", "Citation Guide", "Dataset", "Career Guide"
    val description: String,
    val fileType: String, // "PDF", "ZIP", "XLSX", "DOCX"
    val fileSize: String,
    val isSaved: Boolean = false,
    val downloadCount: Int = 0,
    val rating: Float = 4.8f,
    val dateAdded: String = "2026"
)

@Entity(tableName = "quote_requests")
data class QuoteRequest(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val email: String,
    val phone: String,
    val serviceType: String,
    val projectDetails: String,
    val budgetRange: String,
    val status: String = "Submitted", // "Submitted", "In Review", "Quoted"
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "opportunities")
data class OpportunityItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String, // "Scholarship", "Post-UTME Update", "Postgraduate", "Jobs & Careers", "News"
    val institutionOrProvider: String,
    val deadlineOrDate: String,
    val summary: String,
    val fullDetails: String,
    val isSaved: Boolean = false,
    val isFeatured: Boolean = false
)
