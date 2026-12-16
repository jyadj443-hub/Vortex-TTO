package com.ipvio.stream

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Official VORTEX TV repository & WhatsApp support links (previous developer donation links removed). */
object Donate {
    const val REPO_URL = "https://github.com/jyadj443-hub/Vortex-TTO"
    val REPO_SHORT: String get() = REPO_URL.removePrefix("https://")
    const val SUPPORT_URL = SupportContact.WA_URL
}

/** Settings > Support & Activation: VORTEX TV WhatsApp support button, QR code, and official repository. */
@Composable
internal fun DonateSection(@Suppress("UNUSED_PARAMETER") ctx: Context) {
    SectionTitle("Support & Aktivierung")
    WhatsAppSupportButton()
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        QrImage(Donate.SUPPORT_URL, 160.dp)
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("WhatsApp Support", color = Accent2, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(SupportContact.PHONE_DISPLAY, color = Accent1, fontSize = 18.sp, fontWeight = FontWeight.Bold, raw = true)
            Text(Donate.SUPPORT_URL, color = Muted, fontSize = 15.sp, raw = true)
        }
    }
}
