package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AcademicTeal

@Composable
fun FloatingWhatsAppButton(
    modifier: Modifier = Modifier,
    customMessage: String = "Hello Ksegs Prints! I need assistance with printing/academic support."
) {
    val context = LocalContext.current

    FloatingActionButton(
        onClick = {
            val url = "https://api.whatsapp.com/send?phone=2349042813467&text=${Uri.encode(customMessage)}"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                // Fallback to web browser or dialer if WhatsApp not installed
                val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/2349042813467"))
                context.startActivity(webIntent)
            }
        },
        containerColor = AcademicTeal,
        contentColor = Color.White,
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.testTag("whatsapp_floating_button")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Chat,
                contentDescription = "WhatsApp Quick Connect",
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "WhatsApp Chat",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
        }
    }
}
