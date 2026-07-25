package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        PrintOrder::class,
        ResourceItem::class,
        QuoteRequest::class,
        OpportunityItem::class
    ],
    version = 1,
    exportSchema = false
)
abstract class KsegsDatabase : RoomDatabase() {
    abstract fun printOrderDao(): PrintOrderDao
    abstract fun resourceDao(): ResourceDao
    abstract fun quoteDao(): QuoteDao
    abstract fun opportunityDao(): OpportunityDao

    companion object {
        @Volatile
        private var INSTANCE: KsegsDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): KsegsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    KsegsDatabase::class.java,
                    "ksegs_prints_db"
                )
                    .addCallback(KsegsDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class KsegsDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateInitialData(database)
                }
            }
        }

        private suspend fun populateInitialData(db: KsegsDatabase) {
            val resourceDao = db.resourceDao()
            val opportunityDao = db.opportunityDao()
            val orderDao = db.printOrderDao()

            // Initial Resources
            resourceDao.insertAllResources(
                listOf(
                    ResourceItem(
                        title = "Mastering Academic Research Frameworks",
                        category = "Thesis Framework",
                        description = "A comprehensive guide on constructing high-impact research methodologies for final-year project and master dissertations.",
                        fileType = "PDF",
                        fileSize = "4.2 MB",
                        isSaved = true,
                        downloadCount = 1240,
                        rating = 4.9f
                    ),
                    ResourceItem(
                        title = "Corporate & Commercial Law Exam Prep (2020-2025)",
                        category = "Past Questions",
                        description = "Curated collection of previous examination papers and model answers for advanced legal studies.",
                        fileType = "ZIP",
                        fileSize = "12.8 MB",
                        isSaved = false,
                        downloadCount = 890,
                        rating = 4.8f
                    ),
                    ResourceItem(
                        title = "Quantitative Data Analysis Excel Template",
                        category = "Template",
                        description = "Structured workbook with pre-built formulas for statistical validation, ANOVA, regression, and chart generation in social sciences.",
                        fileType = "XLSX",
                        fileSize = "850 KB",
                        isSaved = true,
                        downloadCount = 2100,
                        rating = 5.0f
                    ),
                    ResourceItem(
                        title = "APA 7th Edition Citation & Referencing Masterclass",
                        category = "Citation Guide",
                        description = "Deep dive into error-free APA 7th edition referencing styles, in-text citations, and bibliography structuring.",
                        fileType = "DOCX",
                        fileSize = "1.5 MB",
                        isSaved = false,
                        downloadCount = 3400,
                        rating = 4.9f
                    ),
                    ResourceItem(
                        title = "Advanced Econometrics Series & Practice Questions",
                        category = "Past Questions",
                        description = "Historical exam analysis and solved problem sets for Post-Graduate Economics & Finance students.",
                        fileType = "PDF",
                        fileSize = "5.9 MB",
                        isSaved = false,
                        downloadCount = 760,
                        rating = 4.7f
                    ),
                    ResourceItem(
                        title = "Executive CV & Cover Letter Writing Toolkit",
                        category = "Career Guide",
                        description = "ATS-compliant resume templates, powerful action verb banks, and tailored cover letters for graduates.",
                        fileType = "DOCX",
                        fileSize = "2.1 MB",
                        isSaved = true,
                        downloadCount = 1820,
                        rating = 4.9f
                    )
                )
            )

            // Initial Opportunities
            opportunityDao.insertAllOpportunities(
                listOf(
                    OpportunityItem(
                        title = "Commonwealth Master's & Doctoral Scholarships 2026/2027",
                        category = "Scholarship",
                        institutionOrProvider = "Commonwealth Scholarship Commission",
                        deadlineOrDate = "Deadline: Nov 15, 2026",
                        summary = "Full funding including tuition, monthly stipend, return airfare, and research grant for low/middle-income country scholars.",
                        fullDetails = "The Commonwealth Scholarship covers full tuition fees, monthly living allowance, return air travel, and thesis printing support. Eligible fields include STEM, Environmental Science, Health, and Social Development.",
                        isSaved = true,
                        isFeatured = true
                    ),
                    OpportunityItem(
                        title = "Post-UTME Screening & Cut-Off Marks Announcement",
                        category = "Post-UTME Update",
                        institutionOrProvider = "National University Admissions Board",
                        deadlineOrDate = "Published: July 2026",
                        summary = "Official departmental cut-off marks, registration guidelines, screening dates, and document verification steps.",
                        fullDetails = "All candidates are requested to upload O-Level results on the central portal prior to screening. Required documents include printed UTME slip, original birth certificate, and credentials.",
                        isSaved = false,
                        isFeatured = true
                    ),
                    OpportunityItem(
                        title = "Global Research Fellowship for Young Innovators",
                        category = "Postgraduate",
                        institutionOrProvider = "Ksegs Academic & Digital Solutions Hub",
                        deadlineOrDate = "Deadline: Aug 30, 2026",
                        summary = "Grant funding up to $5,000 for early-career researchers focusing on digital printing, sustainable packaging, and AI education tools.",
                        fullDetails = "Applicants must submit a 3-page research proposal, CV, and academic references. Outstanding proposals will receive printing, publication, and mentoring support.",
                        isSaved = false,
                        isFeatured = false
                    ),
                    OpportunityItem(
                        title = "Graduate Trainee Program & Graphic Design Internship",
                        category = "Jobs & Careers",
                        institutionOrProvider = "Ksegs Prints Concepts",
                        deadlineOrDate = "Rolling Applications",
                        summary = "Exciting career opportunity for creative graphic designers, digital strategists, and academic content writers in Lagos/Abuja campuses.",
                        fullDetails = "Join our fast-growing brand! Roles available in Brand Identity Design, Pre-press Printing Engineering, Academic Editing, and Customer Relations.",
                        isSaved = true,
                        isFeatured = false
                    )
                )
            )

            // Initial Orders
            orderDao.insertOrder(
                PrintOrder(
                    orderNumber = "KP-8942",
                    serviceTitle = "Hardcover Thesis Binding",
                    documentType = "PhD Dissertation (350 Pages)",
                    pageCount = 350,
                    copies = 4,
                    bindingType = "Hardcover Gold Embossed",
                    colorOption = "Color Covers + B&W Text",
                    priceEstimate = 48500.0,
                    status = "Printing",
                    uploadFileName = "PhD_Final_Thesis_Revised.pdf",
                    deliveryAddress = "Faculty of Law, Main Campus Hub"
                )
            )
            orderDao.insertOrder(
                PrintOrder(
                    orderNumber = "KP-8810",
                    serviceTitle = "Corporate Brand Identity & Flyers",
                    documentType = "Custom Business Cards & A5 Flyers",
                    pageCount = 2,
                    copies = 500,
                    bindingType = "Unbound (Glossy Finish)",
                    colorOption = "Full Color",
                    priceEstimate = 32000.0,
                    status = "Ready for Pickup",
                    uploadFileName = "Brand_Flyer_PrintReady.pdf",
                    deliveryAddress = "Ksegs Center, Suite 12 Campus Complex"
                )
            )
        }
    }
}
