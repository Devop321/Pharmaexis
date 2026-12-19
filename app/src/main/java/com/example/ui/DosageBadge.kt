package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

/**
 * Clinical Dosage Badge
 * Clean, medical pill badge indicating dosage forms with distinct clinical hues.
 */
@Composable
fun DosageBadge(
    form: String,
    isHindi: Boolean,
    modifier: Modifier = Modifier
) {
    val (label, icon, bgColor, textColor, borderColor) = when {
        form.contains("Tablet", ignoreCase = true) -> Quintuple(
            if (isHindi) "टैबलेट" else "Tablet",
            "💊",
            Color(0xFFE0F2FE),
            Color(0xFF0369A1),
            Color(0xFFBAE6FD)
        )
        form.contains("Capsule", ignoreCase = true) -> Quintuple(
            if (isHindi) "कैप्सूल" else "Capsule",
            "💊",
            Color(0xFFE6F4F1),
            Color(0xFF0F766E),
            Color(0xFF99F6E4)
        )
        form.contains("Syrup", ignoreCase = true) || form.contains("Suspension", ignoreCase = true) -> Quintuple(
            if (isHindi) "सिरप" else "Syrup",
            "🥄",
            Color(0xFFFEF3C7),
            Color(0xFFB45309),
            Color(0xFFFDE68A)
        )
        form.contains("Injection", ignoreCase = true) || form.contains("Infusion", ignoreCase = true) -> Quintuple(
            if (isHindi) "इंजेक्शन" else "Injection",
            "💉",
            Color(0xFFFFE4E6),
            Color(0xFFBE123C),
            Color(0xFFFECDD3)
        )
        form.contains("Drops", ignoreCase = true) -> Quintuple(
            if (isHindi) "ड्रॉप्स" else "Drops",
            "💧",
            Color(0xFFCFFAFE),
            Color(0xFF0E7490),
            Color(0xFFA5F3FC)
        )
        form.contains("Inhaler", ignoreCase = true) -> Quintuple(
            if (isHindi) "इन्हेलर" else "Inhaler",
            "🌬️",
            Color(0xFFE0F2FE),
            Color(0xFF0284C7),
            Color(0xFFBAE6FD)
        )
        form.contains("Ointment", ignoreCase = true) || form.contains("Gel", ignoreCase = true) || form.contains("Cream", ignoreCase = true) -> Quintuple(
            if (isHindi) "मलहम/जेल" else "Ointment/Gel",
            "🧴",
            Color(0xFFD1FAE5),
            Color(0xFF047857),
            Color(0xFFA7F3D0)
        )
        else -> Quintuple(
            form,
            "📦",
            Color(0xFFF1F5F9),
            Color(0xFF475569),
            Color(0xFFE2E8F0)
        )
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(percent = 50))
            .background(bgColor)
            .border(width = 1.dp, color = borderColor, shape = RoundedCornerShape(percent = 50))
            .padding(horizontal = 9.dp, vertical = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = icon, fontSize = 10.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                letterSpacing = 0.2.sp
            )
        }
    }
}

private data class Quintuple<A, B, C, D, E>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D,
    val fifth: E
)
