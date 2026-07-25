package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.AcademicTeal
import com.example.ui.theme.MutedGold
import com.example.ui.theme.PrimaryNavy

@Composable
fun OrderDialog(
    initialServiceTitle: String = "Hardcover Thesis Printing",
    onDismiss: () -> Unit,
    onSubmitOrder: (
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
    ) -> Unit
) {
    var serviceTitle by remember { mutableStateOf(initialServiceTitle) }
    var documentType by remember { mutableStateOf("Academic Thesis / Dissertation") }
    var pageCount by remember { mutableIntStateOf(150) }
    var copies by remember { mutableIntStateOf(3) }
    var selectedBinding by remember { mutableStateOf("Hardcover Gold Embossed") }
    var selectedColorOption by remember { mutableStateOf("Color Cover + B&W Text") }
    var deliveryAddress by remember { mutableStateOf("Main Campus Hostel / Department") }
    var notes by remember { mutableStateOf("Please ensure high-resolution cover embossing.") }
    var uploadedFileName by remember { mutableStateOf("Thesis_Draft_vFinal.pdf") }

    val bindingOptions = listOf(
        "Hardcover Gold Embossed",
        "Spiral / Comb Binding",
        "Softcover Glossy",
        "Saddle Stitch / Stapled"
    )

    val colorOptions = listOf(
        "Black & White",
        "Color Cover + B&W Text",
        "Full Color"
    )

    val priceEstimate by remember {
        derivedStateOf {
            val basePerPage = when (selectedColorOption) {
                "Full Color" -> 80.0
                "Color Cover + B&W Text" -> 35.0
                else -> 20.0
            }
            val bindingCost = when (selectedBinding) {
                "Hardcover Gold Embossed" -> 4500.0
                "Softcover Glossy" -> 2500.0
                "Spiral / Comb Binding" -> 1200.0
                else -> 500.0
            }
            ((pageCount * basePerPage) + bindingCost) * copies
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                // Header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Text(
                            text = "Instant Print Order",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                        Text(
                            text = "Configure print specs & calculate instant cost",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("order_dialog_close")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Document / Service Selection
                Text(
                    text = "Service Title",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                OutlinedTextField(
                    value = serviceTitle,
                    onValueChange = { serviceTitle = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                        .testTag("input_service_title"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AcademicTeal
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // File Upload Simulator
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = AcademicTeal.copy(alpha = 0.08f)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val sampleFiles = listOf(
                                "Dissertation_Final_2026.pdf",
                                "Project_Proposal_Edited.docx",
                                "Flyer_Print_300DPI.pdf",
                                "CV_Executive_Format.pdf"
                            )
                            uploadedFileName = sampleFiles.random()
                        }
                        .testTag("file_upload_card")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CloudUpload,
                            contentDescription = null,
                            tint = AcademicTeal,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Attached File:",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = uploadedFileName,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = AcademicTeal
                                )
                            )
                        }
                        Text(
                            text = "Change",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcademicTeal
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Page Count Slider
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Total Pages:", style = MaterialTheme.typography.labelLarge)
                    Text(
                        text = "$pageCount pages",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = AcademicTeal,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
                Slider(
                    value = pageCount.toFloat(),
                    onValueChange = { pageCount = it.toInt() },
                    valueRange = 10f..500f,
                    colors = SliderDefaults.colors(
                        thumbColor = AcademicTeal,
                        activeTrackColor = AcademicTeal
                    ),
                    modifier = Modifier.testTag("slider_pages")
                )

                // Copies Selector
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Copies Required:", style = MaterialTheme.typography.labelLarge)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Button(
                            onClick = { if (copies > 1) copies-- },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(4.dp),
                            modifier = Modifier.size(32.dp)
                        ) { Text("-") }
                        Text(
                            text = " $copies ",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                        Button(
                            onClick = { copies++ },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(4.dp),
                            modifier = Modifier.size(32.dp)
                        ) { Text("+") }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Binding Option Choice Chips
                Text(text = "Binding Style", style = MaterialTheme.typography.labelLarge)
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(top = 6.dp)
                ) {
                    bindingOptions.forEach { option ->
                        val isSelected = selectedBinding == option
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (isSelected) AcademicTeal.copy(alpha = 0.15f)
                                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                )
                                .border(
                                    width = if (isSelected) 1.5.dp else 0.dp,
                                    color = if (isSelected) AcademicTeal else Color.Transparent,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedBinding = option }
                                .padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = if (isSelected) Icons.Default.Check else Icons.Default.Description,
                                contentDescription = null,
                                tint = if (isSelected) AcademicTeal else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = option,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) AcademicTeal else MaterialTheme.colorScheme.onSurface
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Delivery Address
                Text(text = "Delivery Location / Campus Hub", style = MaterialTheme.typography.labelLarge)
                OutlinedTextField(
                    value = deliveryAddress,
                    onValueChange = { deliveryAddress = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp)
                        .testTag("input_delivery_address"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AcademicTeal
                    )
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Price Summary Banner
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = PrimaryNavy
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Column {
                            Text(
                                text = "Estimated Price",
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White.copy(alpha = 0.7f)
                            )
                            Text(
                                text = "₦${String.format("%,.0f", priceEstimate)}",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    color = MutedGold,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                        Button(
                            onClick = {
                                onSubmitOrder(
                                    serviceTitle,
                                    documentType,
                                    pageCount,
                                    copies,
                                    selectedBinding,
                                    selectedColorOption,
                                    priceEstimate,
                                    uploadedFileName,
                                    deliveryAddress,
                                    notes
                                )
                                onDismiss()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AcademicTeal
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.testTag("submit_order_button")
                        ) {
                            Text(text = "Confirm & Print", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
