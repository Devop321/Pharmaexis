package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ClinicalCalculatorData
import com.example.data.ClinicalDrugPreset
import java.text.DecimalFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DosageCalculatorScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val isHindi = viewModel.isHindi
    val focusManager = LocalFocusManager.current
    val df = DecimalFormat("#.##")

    val tabs = listOf(
        Pair(if (isHindi) "वजन व सिरप" else "Weight & Liquid", Icons.Default.Scale),
        Pair(if (isHindi) "त्वरित दवाएं" else "Drug Presets", Icons.Default.Medication),
        Pair(if (isHindi) "आईवी ड्रिप दर" else "IV Drip Rate", Icons.Default.WaterDrop),
        Pair(if (isHindi) "किडनी व BSA" else "BSA & Renal", Icons.Default.Biotech)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // 1. Top Mode Selector Bar (World-Class Tab Strip)
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(tabs.indices.toList()) { index ->
                    val isSelected = viewModel.calculatorActiveTab == index
                    val tabItem = tabs[index]

                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            viewModel.calculatorActiveTab = index
                            focusManager.clearFocus()
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = tabItem.second,
                                contentDescription = tabItem.first,
                                modifier = Modifier.size(16.dp),
                                tint = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.primary
                            )
                        },
                        label = {
                            Text(
                                text = tabItem.first,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                                fontSize = 13.sp
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                            labelColor = MaterialTheme.colorScheme.onSurface
                        ),
                        shape = RoundedCornerShape(percent = 50)
                    )
                }
            }
        }

        // 2. Animated Tab Content View with smooth transitions
        AnimatedContent(
            targetState = viewModel.calculatorActiveTab,
            transitionSpec = {
                (fadeIn(animationSpec = tween(220)) + slideInHorizontally { if (targetState > initialState) it / 4 else -it / 4 })
                    .togetherWith(fadeOut(animationSpec = tween(180)) + slideOutHorizontally { if (targetState > initialState) -it / 4 else it / 4 })
            },
            label = "CalculatorTabAnimation",
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
        ) { tabIndex ->
            when (tabIndex) {
                0 -> WeightAndLiquidCalculator(viewModel = viewModel, df = df, isHindi = isHindi)
                1 -> PresetDrugsCalculator(viewModel = viewModel, df = df, isHindi = isHindi)
                2 -> IvDripRateCalculator(viewModel = viewModel, df = df, isHindi = isHindi)
                3 -> BsaAndRenalCalculator(viewModel = viewModel, df = df, isHindi = isHindi)
            }
        }
    }
}

// =========================================================================
// TAB 1: Weight & Liquid Suspension Dosing Engine (mg/kg & mL per dose)
// =========================================================================
@Composable
private fun WeightAndLiquidCalculator(
    viewModel: MainViewModel,
    df: DecimalFormat,
    isHindi: Boolean
) {
    val focusManager = LocalFocusManager.current
    val quickWeights = listOf(5.0, 10.0, 15.0, 20.0, 30.0, 50.0, 70.0)
    val frequencies = listOf(
        Pair(1, if (isHindi) "दिन में 1 बार (OD)" else "Once daily (OD)"),
        Pair(2, if (isHindi) "दिन में 2 बार (BD)" else "Twice daily (BD)"),
        Pair(3, if (isHindi) "दिन में 3 बार (TID)" else "Three times (TID)"),
        Pair(4, if (isHindi) "दिन में 4 बार (QID)" else "Four times (QID)")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = if (isHindi) "वजन अनुसार सटीक खुराक एवं सिरप मात्रा" else "Pediatric & Weight-Based Liquid Dosing",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 17.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = if (isHindi) "मरीज के वजन और सिरप की क्षमता से सटीक मिलीलीटर (mL) निकालें" else "Compute single dose (mg) and exact liquid volume (mL) to administer.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Weight Input + Unit Toggle (Kg / Lbs)
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = viewModel.weightInput,
                onValueChange = {
                    viewModel.weightInput = it
                    viewModel.calculateLiquidDose()
                },
                label = {
                    Text(text = if (isHindi) "मरीज का वजन" else "Patient Weight")
                },
                trailingIcon = {
                    Text(
                        text = if (viewModel.isWeightInLbs) "lbs" else "kg",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("calculator_weight_input")
            )

            Spacer(modifier = Modifier.width(10.dp))

            // Kg / Lbs Switch Button
            OutlinedButton(
                onClick = {
                    viewModel.isWeightInLbs = !viewModel.isWeightInLbs
                    viewModel.calculateLiquidDose()
                },
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.height(56.dp)
            ) {
                Text(
                    text = if (viewModel.isWeightInLbs) "LBS" else "KG",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Quick weight buttons
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(quickWeights) { w ->
                SuggestionChip(
                    onClick = {
                        viewModel.weightInput = w.toInt().toString()
                        viewModel.calculateLiquidDose()
                    },
                    label = { Text("${w.toInt()} kg", fontSize = 11.sp) }
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Dose Density (mg/kg/dose)
        OutlinedTextField(
            value = viewModel.dosageInput,
            onValueChange = {
                viewModel.dosageInput = it
                viewModel.calculateLiquidDose()
            },
            label = {
                Text(text = if (isHindi) "खुराक दर (mg प्रति Kg प्रति डोज)" else "Prescribed Dose (mg / kg / dose)")
            },
            placeholder = { Text("e.g. 15") },
            trailingIcon = { Text("mg/kg", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(end = 12.dp)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().testTag("calculator_dose_input")
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Frequency Selector
        Text(
            text = if (isHindi) "दवा लेने की आवृत्ति (Frequency):" else "Dosing Frequency:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            frequencies.forEach { freq ->
                val isSelected = viewModel.frequencyInput == freq.first
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        viewModel.frequencyInput = freq.first
                        viewModel.calculateLiquidDose()
                    },
                    label = { Text(freq.second.substringBefore(" ("), fontSize = 12.sp) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Liquid Concentration Fields (e.g. 250 mg in 5 mL)
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = if (isHindi) "सिरप की क्षमता (Suspension Bottle Strength):" else "Liquid Suspension Strength:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = viewModel.concentrationMgInput,
                        onValueChange = {
                            viewModel.concentrationMgInput = it
                            viewModel.calculateLiquidDose()
                        },
                        label = { Text("Amount (mg)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    )
                    Text(" in ", fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp))
                    OutlinedTextField(
                        value = viewModel.concentrationMlInput,
                        onValueChange = {
                            viewModel.concentrationMlInput = it
                            viewModel.calculateLiquidDose()
                        },
                        label = { Text("Volume (mL)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // CLINICAL OUTPUT RESULTS CARD
        AnimatedVisibility(visible = viewModel.calculatedSingleDoseMg > 0.0) {
            Card(
                shape = RoundedCornerShape(22.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth().testTag("calculator_result_card")
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isHindi) "क्लिनिकल प्रिस्क्रिप्शन गणना" else "CLINICAL DOSE PRESCRIPTION",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 12.sp,
                            letterSpacing = 1.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "✓ Verified Formula",
                            fontSize = 11.sp,
                            color = Color(0xFF10B981),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Single Dose Highlight Box
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (isHindi) "एक बार की खुराक (Single Dose):" else "Single Dose To Administer:",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text(
                                    text = "${df.format(viewModel.calculatedSingleDoseMg)} mg",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (viewModel.calculatedSingleDoseMl > 0.0) {
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = "(= ${df.format(viewModel.calculatedSingleDoseMl)} mL सिरप)",
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0369A1)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Daily Total Breakdown
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp)
                    ) {
                        Column {
                            Text(
                                text = if (isHindi) "24 घंटे की कुल खुराक:" else "24-Hour Total Dose:",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${df.format(viewModel.calculatedDailyDoseMg)} mg / day",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        if (viewModel.calculatedDailyDoseMl > 0.0) {
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = if (isHindi) "दिनभर की कुल सिरप:" else "Total Daily Volume:",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "${df.format(viewModel.calculatedDailyDoseMl)} mL / day",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Practical Patient Directive
                    Surface(
                        color = Color(0xFFFEF3C7),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(10.dp)
                        ) {
                            Text("📋", fontSize = 16.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isHindi)
                                    "निर्देश: सिरप की शीशी को हिलाएं और सिरिंज/चम्मच से नापकर ठीक ${df.format(viewModel.calculatedSingleDoseMl)} mL दिन में ${viewModel.frequencyInput} बार दें।"
                                    else "Directive: Shake suspension well. Give ${df.format(viewModel.calculatedSingleDoseMl)} mL orally ${viewModel.frequencyInput} time(s) a day.",
                                fontSize = 12.sp,
                                color = Color(0xFF92400E),
                                fontWeight = FontWeight.Medium,
                                lineHeight = 16.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

// =========================================================================
// TAB 2: Quick Clinical Drug Presets (Pediatric & Emergency Protocols)
// =========================================================================
@Composable
private fun PresetDrugsCalculator(
    viewModel: MainViewModel,
    df: DecimalFormat,
    isHindi: Boolean
) {
    val presets = ClinicalCalculatorData.presets
    val selected = viewModel.selectedPreset ?: presets.first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = if (isHindi) "दवाओं के आधिकारिक क्लीनिकल प्रोटोकॉल" else "Official Clinical Drug Presets",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 17.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = if (isHindi) "प्रमुख दवाओं के मानक बाल रोग दिशानिर्देश एवं अधिकतम सुरक्षित सीमाएं" else "One-tap BNF & AAP pediatric dosing with safety ceilings.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Horizontal Preset Pills
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(presets) { preset ->
                val isSelected = selected.id == preset.id
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.selectDrugPreset(preset) },
                    label = {
                        Text(
                            text = if (isHindi) preset.nameHi.substringBefore(" (") else preset.nameEn,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Normal
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Selected Preset Clinical Details Card
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (isHindi) selected.nameHi else selected.nameEn,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHindi) selected.clinicalNotesHi else selected.clinicalNotesEn,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 16.sp
                )

                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Text(text = if (isHindi) "मानक दर:" else "Standard Dose:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "${selected.standardDosePerKg} mg/kg", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                    Column {
                        Text(text = if (isHindi) "आवृत्ति:" else "Frequency:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = if (isHindi) selected.frequencyLabelHi else selected.frequencyLabelEn, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(text = if (isHindi) "अधिकतम खुराक:" else "Max Single:", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "${selected.maxSingleDoseMg.toInt()} mg", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(0xFFDC2626))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Patient Weight Input for Preset
        OutlinedTextField(
            value = viewModel.presetWeightInput,
            onValueChange = {
                viewModel.presetWeightInput = it
                viewModel.calculatePresetDose()
            },
            label = { Text(if (isHindi) "मरीज का वजन (Kg)" else "Child / Patient Weight (Kg)") },
            placeholder = { Text("e.g. 15") },
            trailingIcon = { Text("kg", fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 12.dp)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // RESULT DISPLAY
        AnimatedVisibility(visible = viewModel.presetCalculatedSingleMg > 0.0) {
            Card(
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = if (isHindi) "सुरक्षित खुराक परिणाम" else "CALCULATED SAFE DOSAGE",
                        fontWeight = FontWeight.Black,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column {
                            Text(
                                text = "${df.format(viewModel.presetCalculatedSingleMg)} mg",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isHindi) "प्रति खुराक (Single Dose)" else "Per Single Dose",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        if (viewModel.presetCalculatedSingleMl > 0.0) {
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "${df.format(viewModel.presetCalculatedSingleMl)} mL",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFF0284C7)
                                )
                                Text(
                                    text = "(${selected.standardSuspensionMg.toInt()}mg/5mL)",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    if (viewModel.presetExceedsMax) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            color = Color(0xFFFEE2E2),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (isHindi)
                                    "⚠️ अधिकतम वयस्क सीमा (${selected.maxSingleDoseMg.toInt()} mg) पार हो रही थी, इसलिए खुराक को सुरक्षित सीमा पर सीमित कर दिया गया है।"
                                    else "⚠️ Computed dose exceeded maximum safe single ceiling (${selected.maxSingleDoseMg.toInt()} mg); capped to safe adult limit.",
                                fontSize = 11.sp,
                                color = Color(0xFFB91C1C),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

// =========================================================================
// TAB 3: IV Infusion & Drip Rate Engine (mL/hr, gtt/min, sec/drop)
// =========================================================================
@Composable
private fun IvDripRateCalculator(
    viewModel: MainViewModel,
    df: DecimalFormat,
    isHindi: Boolean
) {
    val dripSets = ClinicalCalculatorData.dripSets

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = if (isHindi) "आईवी इन्फ्यूजन एवं ड्रिप दर कैलकुलेटर" else "IV Infusion & Drop Rate Engine",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 17.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = if (isHindi) "ड्रिप सेट (20/60 gtt), बॉटल वॉल्यूम और समय से सटीक बूंद प्रति मिनट निकालें" else "Calculate exact flow rate (mL/hr), drops per min (gtt/min), and seconds per drop.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Total Volume Input (mL)
        OutlinedTextField(
            value = viewModel.ivVolumeInput,
            onValueChange = {
                viewModel.ivVolumeInput = it
                viewModel.calculateIvDripRate()
            },
            label = { Text(if (isHindi) "कुल चढ़ाने वाला वॉल्यूम (mL)" else "Total Volume to Infuse (mL)") },
            placeholder = { Text("e.g. 500, 1000") },
            trailingIcon = { Text("mL", fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 12.dp)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Infusion Time (Hours and Minutes)
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = viewModel.ivHoursInput,
                onValueChange = {
                    viewModel.ivHoursInput = it
                    viewModel.calculateIvDripRate()
                },
                label = { Text(if (isHindi) "घंटे (Hours)" else "Hours") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = viewModel.ivMinutesInput,
                onValueChange = {
                    viewModel.ivMinutesInput = it
                    viewModel.calculateIvDripRate()
                },
                label = { Text(if (isHindi) "मिनट (Minutes)" else "Minutes") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Drop Factor Set Selector
        Text(
            text = if (isHindi) "ड्रिप सेट चुनें (Drop Factor):" else "Select IV Tubing Drop Factor:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(6.dp))
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            dripSets.forEach { setOpt ->
                val isSelected = viewModel.selectedDropFactor == setOpt.dropFactor
                Card(
                    onClick = {
                        viewModel.selectedDropFactor = setOpt.dropFactor
                        viewModel.calculateIvDripRate()
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = {
                                viewModel.selectedDropFactor = setOpt.dropFactor
                                viewModel.calculateIvDripRate()
                            }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isHindi) setOpt.nameHi else setOpt.nameEn,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // RESULTS OUTPUT
        AnimatedVisibility(visible = viewModel.calculatedFlowRateMlPerHr > 0.0) {
            Card(
                shape = RoundedCornerShape(22.dp),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = if (isHindi) "आईवी इन्फ्यूजन दर परिणाम" else "IV FLOW RATE & DRIP TIMING",
                        fontWeight = FontWeight.Black,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.primary,
                        letterSpacing = 1.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Flow Rate
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.weight(1f).padding(end = 6.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = if (isHindi) "पंप प्रवाह दर" else "Flow Rate",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${df.format(viewModel.calculatedFlowRateMlPerHr)}",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text("mL / hour", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        // Drop Rate
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.weight(1f).padding(start = 6.dp)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = if (isHindi) "ड्रिप दर (Drip Rate)" else "Drip Rate",
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${viewModel.calculatedDripRateGttPerMin.toInt()}",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFF0369A1)
                                )
                                Text("gtt (drops) / min", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Cadence / Seconds per drop
                    Surface(
                        color = Color(0xFFEDE9FE),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text("💧", fontSize = 20.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = if (isHindi)
                                        "ड्रिप समय: हर ${df.format(viewModel.calculatedSecondsPerDrop)} सेकंड में 1 बूंद गिरनी चाहिए।"
                                        else "Drop Interval: 1 drop every ${df.format(viewModel.calculatedSecondsPerDrop)} seconds.",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF5B21B6)
                                )
                                Text(
                                    text = if (isHindi) "मैनुअल रोलर क्लैंप को घड़ी देखकर सेट करें।" else "Adjust manual roller clamp to match this rhythm.",
                                    fontSize = 11.sp,
                                    color = Color(0xFF7C3AED)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}

// =========================================================================
// TAB 4: Body Surface Area (BSA) & Renal Function (CrCl / eGFR)
// =========================================================================
@Composable
private fun BsaAndRenalCalculator(
    viewModel: MainViewModel,
    df: DecimalFormat,
    isHindi: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Section A: Body Surface Area (BSA - Mosteller)
        Text(
            text = if (isHindi) "1. बॉडी सरफेस एरिया (BSA - मोस्टेलर सूत्र)" else "1. Body Surface Area (BSA - Mosteller)",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = if (isHindi) "कीमोथेरेपी और बाल चिकित्सा खुराक (mg/m²) के लिए प्रयुक्त" else "Gold standard for chemotherapy and specialized pediatric dosing.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = viewModel.bsaHeightCmInput,
                onValueChange = {
                    viewModel.bsaHeightCmInput = it
                    viewModel.calculateBsaAndCrCl()
                },
                label = { Text(if (isHindi) "ऊंचाई (cm)" else "Height (cm)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = viewModel.bsaWeightKgInput,
                onValueChange = {
                    viewModel.bsaWeightKgInput = it
                    viewModel.calculateBsaAndCrCl()
                },
                label = { Text(if (isHindi) "वजन (kg)" else "Weight (kg)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // BSA Result Pill
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(
                    text = if (isHindi) "गणना किया गया BSA:" else "Calculated BSA:",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${df.format(viewModel.calculatedBsaM2)} m²",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
        Spacer(modifier = Modifier.height(20.dp))

        // Section B: Renal Function (Cockcroft-Gault Creatinine Clearance)
        Text(
            text = if (isHindi) "2. किडनी फंक्शन एवं क्रिएटिनिन क्लीयरेंस (CrCl)" else "2. Renal Function & CrCl (Cockcroft-Gault)",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = if (isHindi) "किडनी की बीमारी में दवा की खुराक कम करने की आवश्यकता जांचें" else "Assess renal drug clearance and dosage reduction requirement.",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedTextField(
                value = viewModel.crclAgeInput,
                onValueChange = {
                    viewModel.crclAgeInput = it
                    viewModel.calculateBsaAndCrCl()
                },
                label = { Text(if (isHindi) "उम्र (वर्ष)" else "Age (years)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = viewModel.crclSerumCreatinineInput,
                onValueChange = {
                    viewModel.crclSerumCreatinineInput = it
                    viewModel.calculateBsaAndCrCl()
                },
                label = { Text(if (isHindi) "सीरम क्रिएटिनिन" else "Serum Cr (mg/dL)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Gender Selector
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (isHindi) "मरीज का लिंग:" else "Patient Sex:",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            FilterChip(
                selected = !viewModel.crclIsFemale,
                onClick = {
                    viewModel.crclIsFemale = false
                    viewModel.calculateBsaAndCrCl()
                },
                label = { Text(if (isHindi) "पुरुष (Male)" else "Male") }
            )
            FilterChip(
                selected = viewModel.crclIsFemale,
                onClick = {
                    viewModel.crclIsFemale = true
                    viewModel.calculateBsaAndCrCl()
                },
                label = { Text(if (isHindi) "महिला (Female)" else "Female") }
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // CrCl Result Box
        if (viewModel.calculatedCrCl > 0.0) {
            val statusColor = when {
                viewModel.calculatedCrCl >= 90.0 -> Color(0xFF10B981)
                viewModel.calculatedCrCl >= 60.0 -> Color(0xFFF59E0B)
                viewModel.calculatedCrCl >= 30.0 -> Color(0xFFEA580C)
                else -> Color(0xFFDC2626)
            }

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = statusColor.copy(alpha = 0.1f)),
                border = androidx.compose.foundation.BorderStroke(1.dp, statusColor.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isHindi) "अनुमानित क्रिएटिनिन क्लीयरेंस:" else "Estimated CrCl:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${df.format(viewModel.calculatedCrCl)} mL/min",
                            fontWeight = FontWeight.Black,
                            fontSize = 22.sp,
                            color = statusColor
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = viewModel.crclStaging,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = statusColor
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
    }
}
