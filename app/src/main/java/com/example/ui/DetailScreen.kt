package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MedicineData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    medicine: MedicineData,
    isHindi: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Intercept hardware or gesture back button to close DetailScreen
    BackHandler {
        onBack()
    }

    val data = if (isHindi) medicine.hi else medicine.en
    val categoryText = if (isHindi) medicine.category_hi else medicine.category_en

    Scaffold(
        topBar = {
            Surface(
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(start = 12.dp, end = 20.dp, top = 14.dp, bottom = 18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = medicine.name,
                                fontWeight = FontWeight.Black,
                                fontSize = 20.sp,
                                color = Color.White,
                                letterSpacing = (-0.5).sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${medicine.generic} • ${medicine.letter}",
                                fontWeight = FontWeight.Medium,
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Dosage Form Badges in Top Header
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(start = 48.dp)
                    ) {
                        Text(
                            text = if (isHindi) "फॉर्मूलेशन:" else "Forms:",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        medicine.dosageForms.forEach { form ->
                            DosageBadge(form = form, isHindi = isHindi)
                        }
                    }
                }
            }
        },
        modifier = modifier.fillMaxSize().testTag("detail_screen")
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(14.dp))

            // 1. HOW TO TAKE & TIMING (Highlighted at top as requested)
            InfoCard(
                title = if (isHindi) "दवा लेने का सही तरीका और समय (How to Take)" else "How to Take & Administration Timing",
                content = data.timing,
                icon = Icons.Default.AccessTimeFilled,
                iconColor = MaterialTheme.colorScheme.primary,
                containerColor = MaterialTheme.colorScheme.surface,
                textColor = MaterialTheme.colorScheme.onSurface,
                isPrimary = true
            )

            Spacer(modifier = Modifier.height(6.dp))

            // 2. CLINICAL USES & INDICATIONS
            InfoCard(
                title = if (isHindi) "चिकित्सीय उपयोग (Clinical Uses)" else "Clinical Uses & Indications",
                content = data.uses,
                icon = Icons.Default.CheckCircle,
                iconColor = Color(0xFF0F766E) // Clinical Deep Teal
            )

            // 3. SIDE EFFECTS
            InfoCard(
                title = if (isHindi) "संभावित दुष्प्रभाव (Side Effects)" else "Side Effects & Adverse Reactions",
                content = data.sideEffects,
                icon = Icons.Default.ReportProblem,
                iconColor = Color(0xFFF59E0B) // Warning Amber
            )

            // 4. MECHANISM OF ACTION
            InfoCard(
                title = if (isHindi) "काम करने का तरीका (Mechanism of Action)" else "Mechanism of Action",
                content = data.mechanism,
                icon = Icons.Default.Psychology,
                iconColor = Color(0xFF0284C7) // Diagnostic Blue
            )

            // 5. FOOD & DIET INTERACTIONS
            InfoCard(
                title = if (isHindi) "भोजन और खान-पान का असर (Food Interactions)" else "Diet & Food Interactions",
                content = data.foodInteraction,
                icon = Icons.Default.Fastfood,
                iconColor = Color(0xFFD97706) // Warm Amber
            )

            // 6. CONTRAINDICATIONS & SAFETY WARNINGS
            InfoCard(
                title = if (isHindi) "कब न लें / सावधानियां (Safety Warnings)" else "Contraindications & Warnings",
                content = data.warnings,
                icon = Icons.Default.GppBad,
                iconColor = Color(0xFFEF4444) // ChatBubble Error Red
            )

            // 7. AVAILABLE PREPARATIONS CARD
            Card(
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                ),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.12f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalPharmacy,
                                contentDescription = "Pharmacy",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = if (isHindi) "उपलब्ध खुराक और रूप (Available Dosage Forms)" else "Available Preparations & Forms",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        medicine.dosageForms.forEach { form ->
                            DosageBadge(form = form, isHindi = isHindi)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (isHindi)
                            "यह दवा $categoryText वर्ग से संबंधित है। हमेशा डॉक्टर की पर्ची के अनुसार सही रूप (टैबलेट, सिरप या इंजेक्शन) में ही लें।"
                            else "This pharmaceutical belongs to the $categoryText class. Administer strictly in the medically prescribed dosage form.",
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun InfoCard(
    title: String,
    content: String,
    icon: ImageVector,
    iconColor: Color,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    isPrimary: Boolean = false,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
        ),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(iconColor.copy(alpha = 0.12f))
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.sp,
                    color = if (isPrimary) textColor else MaterialTheme.colorScheme.onSurface,
                    letterSpacing = 0.1.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = content,
                    fontSize = 14.sp,
                    lineHeight = 21.sp,
                    color = if (isPrimary) textColor.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
