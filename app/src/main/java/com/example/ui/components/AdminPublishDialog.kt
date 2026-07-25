package com.example.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.ui.theme.AcademicTeal

@Composable
fun AdminPublishDialog(
    onDismiss: () -> Unit,
    onAddOpportunity: (
        title: String,
        category: String,
        institution: String,
        deadline: String,
        summary: String,
        fullDetails: String,
        isFeatured: Boolean
    ) -> Unit,
    onAddResource: (
        title: String,
        category: String,
        description: String,
        fileType: String,
        fileSize: String
    ) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    // Opportunity state
    var oppTitle by remember { mutableStateOf("") }
    var oppCategory by remember { mutableStateOf("Scholarship") }
    var oppInstitution by remember { mutableStateOf("Federal Ministry of Education") }
    var oppDeadline by remember { mutableStateOf("Deadline: Dec 2026") }
    var oppSummary by remember { mutableStateOf("") }

    // Resource state
    var resTitle by remember { mutableStateOf("") }
    var resCategory by remember { mutableStateOf("Past Questions") }
    var resDescription by remember { mutableStateOf("") }
    var resFileType by remember { mutableStateOf("PDF") }
    var resFileSize by remember { mutableStateOf("3.5 MB") }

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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Admin Content Manager",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = onDismiss, modifier = Modifier.testTag("admin_dialog_close")) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                TabRow(selectedTabIndex = selectedTab) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Publish Opportunity") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Add Resource") }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (selectedTab == 0) {
                    // Opportunity Form
                    Text(text = "Title / Headline", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = oppTitle,
                        onValueChange = { oppTitle = it },
                        modifier = Modifier.fillMaxWidth().testTag("admin_opp_title"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(text = "Category (Scholarship, Post-UTME, Job)", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = oppCategory,
                        onValueChange = { oppCategory = it },
                        modifier = Modifier.fillMaxWidth().testTag("admin_opp_category"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(text = "Institution / Sponsor", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = oppInstitution,
                        onValueChange = { oppInstitution = it },
                        modifier = Modifier.fillMaxWidth().testTag("admin_opp_institution"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(text = "Summary / Overview", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = oppSummary,
                        onValueChange = { oppSummary = it },
                        modifier = Modifier.fillMaxWidth().height(90.dp).testTag("admin_opp_summary"),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            if (oppTitle.isNotBlank()) {
                                onAddOpportunity(
                                    oppTitle,
                                    oppCategory,
                                    oppInstitution,
                                    oppDeadline,
                                    oppSummary,
                                    oppSummary,
                                    true
                                )
                                onDismiss()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AcademicTeal),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().testTag("admin_publish_opp_btn")
                    ) {
                        Text("Publish Announcement", fontWeight = FontWeight.Bold)
                    }
                } else {
                    // Resource Form
                    Text(text = "Resource Title", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = resTitle,
                        onValueChange = { resTitle = it },
                        modifier = Modifier.fillMaxWidth().testTag("admin_res_title"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(text = "Category (Past Questions, Thesis, Template)", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = resCategory,
                        onValueChange = { resCategory = it },
                        modifier = Modifier.fillMaxWidth().testTag("admin_res_category"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(text = "Description", style = MaterialTheme.typography.labelLarge)
                    OutlinedTextField(
                        value = resDescription,
                        onValueChange = { resDescription = it },
                        modifier = Modifier.fillMaxWidth().height(90.dp).testTag("admin_res_description"),
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            if (resTitle.isNotBlank()) {
                                onAddResource(resTitle, resCategory, resDescription, resFileType, resFileSize)
                                onDismiss()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AcademicTeal),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth().testTag("admin_publish_res_btn")
                    ) {
                        Text("Add Resource to Library", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
