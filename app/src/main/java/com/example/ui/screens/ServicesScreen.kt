package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DesignServices
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AcademicTeal
import com.example.ui.theme.MutedGold
import com.example.ui.theme.PrimaryNavy

@Composable
fun ServicesScreen(
    onRequestOrder: (String) -> Unit,
    onRequestQuote: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf("All") }

    val categories = listOf("All", "Printing", "Academic Support", "Design & Brand", "Business & Consulting")

    val serviceList = listOf(
        ServiceDetail(
            title = "Hardcover Printing & Binding",
            category = "Printing",
            description = "Gold embossed thesis binding, spiral/comb binding, softcovers & high-volume project print runs.",
            features = listOf("300+ DPI sharp clarity", "Gold/Silver cover embossing", "Express 24-hr delivery"),
            icon = Icons.Default.Print
        ),
        ServiceDetail(
            title = "Proposal & Research Writing",
            category = "Academic Support",
            description = "Structured literature review, methodology formulation, research problem statements & chapter drafts.",
            features = listOf("Original content & plagiarism check", "Statistical framework", "Supervisor feedback edits"),
            icon = Icons.Default.School
        ),
        ServiceDetail(
            title = "Dissertation Formatting & APA",
            category = "Academic Support",
            description = "Precision formatting for APA 7th, MLA, Chicago, and University-specific thesis guidelines.",
            features = listOf("Automated Table of Contents", "List of Tables & Figures", "Reference cross-validation"),
            icon = Icons.Default.Book
        ),
        ServiceDetail(
            title = "Proofreading & Language Editing",
            category = "Academic Support",
            description = "In-depth grammatical correction, academic tone enhancement, sentence flow & vocabulary polish.",
            features = listOf("Tracked changes version", "Grammar & syntax report", "Publication-ready standards"),
            icon = Icons.Default.Edit
        ),
        ServiceDetail(
            title = "Graphic & Logo Design",
            category = "Design & Brand",
            description = "Modern brand identity systems, corporate logos, marketing flyers, event banners & stickers.",
            features = listOf("High-res vector files (AI, SVG, PNG)", "Brand style guide", "3D Mockups"),
            icon = Icons.Default.DesignServices
        ),
        ServiceDetail(
            title = "Executive CV & Resume Writing",
            category = "Design & Brand",
            description = "ATS-compliant resumes tailored for academic fellowships, graduate trainee roles & executive jobs.",
            features = listOf("Keyword optimization", "Matching Cover Letter", "Editable Word & PDF formats"),
            icon = Icons.Default.Verified
        ),
        ServiceDetail(
            title = "Investor Business Plans",
            category = "Business & Consulting",
            description = "Comprehensive financial models, market analysis, competitor mapping & pitch-deck summaries.",
            features = listOf("5-year financial projections", "SWOT analysis", "Bank/Investor ready"),
            icon = Icons.Default.Business
        ),
        ServiceDetail(
            title = "Presentation & Slide Design",
            category = "Design & Brand",
            description = "Engaging PowerPoint and Canva slide decks for thesis defense, corporate meetings & seminars.",
            features = listOf("Custom infographics", "Data visualization", "Animation transitions"),
            icon = Icons.Default.Slideshow
        ),
        ServiceDetail(
            title = "Digital Strategy & Tech Consulting",
            category = "Business & Consulting",
            description = "Strategic guidance for campus portals, digital archives, SEO optimization & e-publishing.",
            features = listOf("System architecture", "SEO & Web integration", "Digital repository setup"),
            icon = Icons.Default.Psychology
        )
    )

    val filteredServices = if (selectedCategory == "All") {
        serviceList
    } else {
        serviceList.filter { it.category.equals(selectedCategory, ignoreCase = true) }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Ksegs Services Catalog",
            style = MaterialTheme.typography.headlineLarge.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        )
        Text(
            text = "Select a service below to configure print specs or request a customized quote.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Category Filter Chips
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categories) { category ->
                val isSelected = selectedCategory == category
                FilterChip(
                    selected = isSelected,
                    onClick = { selectedCategory = category },
                    label = { Text(text = category, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AcademicTeal,
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.testTag("filter_chip_$category")
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Services Grid / List
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            filteredServices.forEach { service ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().testTag("service_item_${service.title.take(10)}")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(AcademicTeal.copy(alpha = 0.12f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = service.icon,
                                    contentDescription = null,
                                    tint = AcademicTeal,
                                    modifier = Modifier.size(24.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = service.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                )
                                Text(
                                    text = service.category.uppercase(),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = MutedGold,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = service.description,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Features Bullets
                        service.features.forEach { feature ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(vertical = 2.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = AcademicTeal,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = feature,
                                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { onRequestOrder(service.title) },
                                colors = ButtonDefaults.buttonColors(containerColor = AcademicTeal),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.weight(1f).testTag("btn_order_${service.title.take(10)}")
                            ) {
                                Text("Instant Print", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }

                            OutlinedButton(
                                onClick = { onRequestQuote(service.title) },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary),
                                border = androidx.compose.foundation.BorderStroke(1.dp, AcademicTeal),
                                modifier = Modifier.weight(1f).testTag("btn_quote_${service.title.take(10)}")
                            ) {
                                Text("Custom Quote", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

private data class ServiceDetail(
    val title: String,
    val category: String,
    val description: String,
    val features: List<String>,
    val icon: ImageVector
)
