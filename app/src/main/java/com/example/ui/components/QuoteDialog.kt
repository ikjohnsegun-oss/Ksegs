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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
fun QuoteDialog(
    initialServiceType: String = "Academic Support & Project Writing",
    onDismiss: () -> Unit,
    onSubmitQuote: (
        name: String,
        email: String,
        phone: String,
        serviceType: String,
        projectDetails: String,
        budgetRange: String
    ) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var serviceType by remember { mutableStateOf(initialServiceType) }
    var projectDetails by remember { mutableStateOf("") }
    var budgetRange by remember { mutableStateOf("₦20,000 - ₦50,000") }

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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Request Custom Quote",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                        Text(
                            text = "Consult our experts for tailored academic & digital solutions",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onDismiss, modifier = Modifier.testTag("quote_dialog_close")) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Full Name", style = MaterialTheme.typography.labelLarge)
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { Text("e.g. John Segun") },
                    modifier = Modifier.fillMaxWidth().testTag("input_quote_name"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "Email & Phone Number", style = MaterialTheme.typography.labelLarge)
                Row(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("Email") },
                        modifier = Modifier.weight(1f).testTag("input_quote_email"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        placeholder = { Text("Phone") },
                        modifier = Modifier.weight(1f).padding(start = 8.dp).testTag("input_quote_phone"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "Service Required", style = MaterialTheme.typography.labelLarge)
                OutlinedTextField(
                    value = serviceType,
                    onValueChange = { serviceType = it },
                    modifier = Modifier.fillMaxWidth().testTag("input_quote_service"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "Project Scope & Guidelines", style = MaterialTheme.typography.labelLarge)
                OutlinedTextField(
                    value = projectDetails,
                    onValueChange = { projectDetails = it },
                    placeholder = { Text("Describe requirements, word count, deadline, formatting style...") },
                    modifier = Modifier.fillMaxWidth().height(100.dp).testTag("input_quote_details"),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AcademicTeal)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (name.isNotBlank()) {
                            onSubmitQuote(name, email, phone, serviceType, projectDetails, budgetRange)
                            onDismiss()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AcademicTeal),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().testTag("submit_quote_button")
                ) {
                    Text("Submit Quote Request", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
