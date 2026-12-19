package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.MedicineData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val isHindi = viewModel.isHindi
    val filteredMedicines = remember(
        viewModel.searchQuery,
        viewModel.selectedLetter,
        viewModel.selectedCategory,
        viewModel.selectedDosageFilter,
        isHindi
    ) {
        viewModel.getFilteredMedicines()
    }
    val categoriesForAlph = remember(viewModel.selectedLetter, isHindi) {
        viewModel.getCategoriesForSelectedLetter()
    }
    val totalCountForLetter = remember(viewModel.selectedLetter) {
        viewModel.getTotalCountForSelectedLetter()
    }
    val focusManager = LocalFocusManager.current
    val listState = rememberLazyListState()
    val activeFiltersCount = viewModel.activeFilterCount()

    // Reset list to top & reveal header chrome whenever the selected letter changes
    LaunchedEffect(viewModel.selectedLetter) {
        listState.scrollToItem(0)
        viewModel.isHeaderChromeVisible = true
    }

    // Ensure header chrome always reappears when scrolled back to very top
    LaunchedEffect(listState.firstVisibleItemIndex, listState.firstVisibleItemScrollOffset) {
        if (listState.firstVisibleItemIndex == 0 && listState.firstVisibleItemScrollOffset <= 12) {
            viewModel.isHeaderChromeVisible = true
        }
    }

    // Smooth scroll-aware NestedScrollConnection:
    // Hides top bar & search/A-Z chrome when scrolling down into the list; brings them back on scroll up.
    val nestedScrollConnection = remember(listState) {
        var accumulatedDelta = 0f
        object : NestedScrollConnection {
            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                if (viewModel.searchQuery.isNotBlank()) {
                    viewModel.isHeaderChromeVisible = true
                    return Offset.Zero
                }
                val dy = consumed.y
                if (dy != 0f) {
                    // Reset accumulator on direction reversal for responsive feel
                    if ((dy < 0f && accumulatedDelta > 0f) || (dy > 0f && accumulatedDelta < 0f)) {
                        accumulatedDelta = 0f
                    }
                    accumulatedDelta += dy

                    if (accumulatedDelta < -22f &&
                        (listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 30)
                    ) {
                        viewModel.isHeaderChromeVisible = false
                        accumulatedDelta = 0f
                    } else if (accumulatedDelta > 16f) {
                        viewModel.isHeaderChromeVisible = true
                        accumulatedDelta = 0f
                    }
                }
                return Offset.Zero
            }
        }
    }

    val alphabets = ('A'..'Z').map { it.toString() }
    val dosageFilterOptions = listOf(
        Pair(null, if (isHindi) "सभी फॉर्म" else "All Forms"),
        Pair("Tablet", if (isHindi) "टैबलेट" else "Tablets"),
        Pair("Capsule", if (isHindi) "कैप्सूल" else "Capsules"),
        Pair("Syrup", if (isHindi) "सिरप" else "Syrups"),
        Pair("Injection", if (isHindi) "इंजेक्शन" else "Injections"),
        Pair("Inhaler", if (isHindi) "इनहेलर" else "Inhalers"),
        Pair("Ointment/Drops", if (isHindi) "ड्रॉप्स/मलहम" else "Drops/Ointment")
    )

    val showHomeChrome = viewModel.isHeaderChromeVisible || viewModel.searchQuery.isNotBlank()

    Box(
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(nestedScrollConnection)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            // Scroll-aware collapsible top controls (Search Bar + A-Z + Section Banner + Toggleable Filters)
            AnimatedVisibility(
                visible = showHomeChrome,
                enter = expandVertically(animationSpec = tween(220)) + fadeIn(animationSpec = tween(200)),
                exit = shrinkVertically(animationSpec = tween(220)) + fadeOut(animationSpec = tween(180))
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.height(10.dp))

                    // 1. Sleek Search Bar
                    OutlinedTextField(
                        value = viewModel.searchQuery,
                        onValueChange = { viewModel.updateSearchQuery(it) },
                        placeholder = {
                            Text(
                                text = if (isHindi) "1,300+ दवाओं या बीमारी में खोजें..." else "Search 1,300+ medicines...",
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        leadingIcon = {
                            Text(
                                text = "💊",
                                fontSize = 18.sp,
                                modifier = Modifier.padding(start = 12.dp, end = 4.dp)
                            )
                        },
                        trailingIcon = {
                            if (viewModel.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Clear search",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(percent = 50),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                            focusedLabelColor = MaterialTheme.colorScheme.primary,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("medicine_search_bar")
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // 2. Alphabet Scroller, Section Info Banner & Collapsible Filters
                    AnimatedVisibility(visible = viewModel.searchQuery.isEmpty()) {
                        Column {
                            // A-Z Letters Bar
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                contentPadding = PaddingValues(bottom = 4.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(alphabets) { letter ->
                                    val isSelected = viewModel.selectedLetter == letter
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = {
                                            viewModel.selectLetter(letter)
                                            focusManager.clearFocus()
                                        },
                                        label = {
                                            Text(
                                                text = letter,
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 14.sp
                                            )
                                        },
                                        border = FilterChipDefaults.filterChipBorder(
                                            enabled = true,
                                            selected = isSelected,
                                            borderColor = if (isSelected) Color.Transparent else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                                            selectedBorderColor = Color.Transparent
                                        ),
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                            containerColor = MaterialTheme.colorScheme.surface,
                                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        ),
                                        shape = RoundedCornerShape(percent = 50)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            // Compact Section Banner with 50-drug counter & Collapsible Filters Toggle Chip
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(18.dp),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                                ),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .clip(CircleShape)
                                                .background(MaterialTheme.colorScheme.primary)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (isHindi) "अनुभाग ${viewModel.selectedLetter}" else "Section ${viewModel.selectedLetter}",
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 14.sp,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.width(5.dp))
                                        Text(
                                            text = if (activeFiltersCount > 0) {
                                                "(${filteredMedicines.size}/$totalCountForLetter)"
                                            } else {
                                                "(${filteredMedicines.size})"
                                            },
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }

                                    // Collapsible Filters Toggle Chip (minimum 48dp touch height via FilterChip)
                                        FilterChip(
                                            selected = viewModel.isFiltersExpanded || activeFiltersCount > 0,
                                            onClick = {
                                                focusManager.clearFocus()
                                                viewModel.toggleFiltersExpanded()
                                            },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = Icons.Default.FilterList,
                                                    contentDescription = "Toggle Filters",
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            },
                                            label = {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Text(
                                                        text = if (isHindi) "फ़िल्टर" else "Filters",
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    if (activeFiltersCount > 0) {
                                                        Spacer(modifier = Modifier.width(4.dp))
                                                        Box(
                                                            contentAlignment = Alignment.Center,
                                                            modifier = Modifier
                                                                .size(16.dp)
                                                                .clip(CircleShape)
                                                                .background(MaterialTheme.colorScheme.primary)
                                                        ) {
                                                            Text(
                                                                text = "$activeFiltersCount",
                                                                fontSize = 10.sp,
                                                                fontWeight = FontWeight.Black,
                                                                color = Color.White
                                                            )
                                                        }
                                                    }
                                                }
                                            },
                                            trailingIcon = {
                                                Icon(
                                                    imageVector = if (viewModel.isFiltersExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            },
                                            shape = RoundedCornerShape(percent = 50),
                                            modifier = Modifier.testTag("home_filters_toggle_chip")
                                        )
                                }
                            }

                            // 3. Collapsible Dosage Form & Pharmacology Category Filters (hidden by default!)
                            AnimatedVisibility(
                                visible = viewModel.isFiltersExpanded,
                                enter = expandVertically(animationSpec = tween(200)) + fadeIn(animationSpec = tween(180)),
                                exit = shrinkVertically(animationSpec = tween(200)) + fadeOut(animationSpec = tween(150))
                            ) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Spacer(modifier = Modifier.height(8.dp))

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = if (isHindi) "दवा का रूप (Dosage Form):" else "Dosage Form Filter:",
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        )
                                        if (activeFiltersCount > 0) {
                                            Text(
                                                text = if (isHindi) "सभी साफ़ करें" else "Clear All",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier
                                                    .clickable { viewModel.clearAllFilters() }
                                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                                                    .testTag("home_clear_filters_link")
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(4.dp))
                                    LazyRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        contentPadding = PaddingValues(bottom = 4.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        items(dosageFilterOptions) { option ->
                                            val isSelected = viewModel.selectedDosageFilter == option.first
                                            FilterChip(
                                                selected = isSelected,
                                                onClick = { viewModel.selectDosageFilter(option.first) },
                                                label = {
                                                    Text(
                                                        text = option.second,
                                                        fontSize = 12.sp,
                                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                                    )
                                                },
                                                shape = RoundedCornerShape(percent = 50),
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondary,
                                                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                                                )
                                            )
                                        }
                                    }

                                    // 4. Pharmacological Classifications Filter Chips
                                    if (categoriesForAlph.isNotEmpty()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        LazyRow(
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                            contentPadding = PaddingValues(bottom = 4.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            item {
                                                val isAll = viewModel.selectedCategory == null
                                                InputChip(
                                                    selected = isAll,
                                                    onClick = { viewModel.selectCategory(null) },
                                                    label = {
                                                        Text(
                                                            text = if (isHindi) "सभी वर्ग" else "All Classes",
                                                            fontSize = 12.sp
                                                        )
                                                    },
                                                    colors = InputChipDefaults.inputChipColors(
                                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                                    )
                                                )
                                            }

                                            items(categoriesForAlph) { category ->
                                                val isSelected = viewModel.selectedCategory == category
                                                InputChip(
                                                    selected = isSelected,
                                                    onClick = { viewModel.selectCategory(category) },
                                                    label = {
                                                        Text(
                                                            text = category,
                                                            maxLines = 1,
                                                            fontSize = 12.sp
                                                        )
                                                    },
                                                    colors = InputChipDefaults.inputChipColors(
                                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                                    )
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                        }
                    }
                }
            }

            // 5. Scrollable 50-Medicine Real Catalog List
            if (filteredMedicines.isNotEmpty()) {
                LazyColumn(
                    state = listState,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(top = 6.dp, bottom = 14.dp),
                    modifier = Modifier.fillMaxWidth().weight(1f)
                ) {
                    itemsIndexed(filteredMedicines) { index, item ->
                        Card(
                            onClick = {
                                focusManager.clearFocus()
                                viewModel.selectedMedicineForDetail = item
                            },
                            shape = RoundedCornerShape(20.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                            ),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("medicine_card_${index}")
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer)
                                    ) {
                                        Text(
                                            text = item.letter,
                                            fontWeight = FontWeight.Black,
                                            fontSize = 18.sp,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = item.name,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 16.sp,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            letterSpacing = (-0.2).sp
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = item.generic,
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }

                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                                        contentDescription = "Forward arrow",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                                        modifier = Modifier.size(14.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                // Dosage Form Badges Row
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    item.dosageForms.forEach { form ->
                                        DosageBadge(form = form, isHindi = isHindi)
                                    }

                                    Spacer(modifier = Modifier.weight(1f))

                                    // Category Tag
                                    val cat = if (isHindi) item.category_hi else item.category_en
                                    Text(
                                        text = cat.substringBefore(" ->"),
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                Spacer(modifier = Modifier.height(6.dp))

                                // Quick Clinical Uses Snippet
                                val usesText = if (isHindi) item.hi.uses else item.en.uses
                                Text(
                                    text = usesText,
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            } else if (viewModel.searchQuery.isEmpty() && activeFiltersCount > 0) {
                // Active filter returned zero items for this letter
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.outlineVariant
                        ),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.fillMaxWidth().padding(24.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.FilterAltOff,
                                contentDescription = "No filtered medicines",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(40.dp)
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = if (isHindi) "इस फ़िल्टर में कोई दवा नहीं मिली" else "No matching medicines for active filters",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = { viewModel.clearAllFilters() },
                                shape = RoundedCornerShape(percent = 50),
                                modifier = Modifier.height(48.dp).testTag("empty_clear_filters_button")
                            ) {
                                Text(
                                    text = if (isHindi) "सभी फ़िल्टर हटाएं" else "Clear Filters",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            } else {
                // If Local Search is Empty, show ChatBubble Conversational "Ask Gemini" Bubble Panel
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.outlineVariant
                        ),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoAwesome,
                                    contentDescription = "Pharmexis AI",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = if (isHindi) "क्या आपकी दवा यहाँ नहीं है?" else "Need info for this medicine?",
                                fontWeight = FontWeight.Black,
                                fontSize = 18.sp,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = if (isHindi)
                                    "लाइव Pharmexis AI से सीधे पूछें और तुरंत क्लिनिकल और फार्माकोलॉजी रिपोर्ट प्राप्त करें।"
                                    else "Ask Pharmexis AI directly to generate real-time pharmacology dosages, interactions, and clinical guidelines.",
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 12.dp),
                                lineHeight = 18.sp
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            Button(
                                onClick = {
                                    focusManager.clearFocus()
                                    if (viewModel.getEffectiveApiKey().isBlank()) {
                                        viewModel.pendingAiQuery = viewModel.searchQuery
                                        viewModel.showApiKeyDialog = true
                                    } else {
                                        viewModel.askGeminiLive(viewModel.searchQuery) { parsedData ->
                                            viewModel.selectedMedicineForDetail = parsedData
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(percent = 50),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("ask_ai_button")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Bolt,
                                        contentDescription = "Ask AI",
                                        tint = Color.White
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (isHindi) "Pharmexis AI से लाइव पूछें" else "Ask Pharmexis AI Live",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 6. Glowing AI Loading Overlay
        if (viewModel.isLoadingAI) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.75f))
                    .clickable(enabled = false) {}
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier
                        .width(300.dp)
                        .padding(16.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary,
                            strokeWidth = 4.dp,
                            modifier = Modifier.size(56.dp)
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = if (isHindi) "आपकी दवा खोजी जा रही है" else "Your medicine is being searched",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.testTag("ai_loading_status_text")
                        )
                    }
                }
            }
        }

        // 7. Inline API Error Dialog Box with interactive action (Set Key or Retry)
        if (viewModel.aiErrorMessage != null) {
            val isKeyIssue = viewModel.getEffectiveApiKey().isBlank() ||
                    viewModel.aiErrorMessage?.contains("API Key", ignoreCase = true) == true ||
                    viewModel.aiErrorMessage?.contains("400") == true ||
                    viewModel.aiErrorMessage?.contains("401") == true ||
                    viewModel.aiErrorMessage?.contains("403") == true

            AlertDialog(
                onDismissRequest = { viewModel.clearAiError() },
                confirmButton = {
                    if (isKeyIssue) {
                        Button(
                            onClick = {
                                viewModel.clearAiError()
                                viewModel.showApiKeyDialog = true
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag("ai_error_set_key_button")
                        ) {
                            Icon(Icons.Default.Key, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = if (isHindi) "API Key सेट करें" else "Set API Key")
                        }
                    } else if (viewModel.lastAiQuery.isNotBlank()) {
                        Button(
                            onClick = {
                                viewModel.clearAiError()
                                viewModel.retryLastAiQuery { parsedData ->
                                    viewModel.selectedMedicineForDetail = parsedData
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.testTag("ai_error_retry_button")
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = if (isHindi) "पुनः प्रयास करें" else "Retry")
                        }
                    } else {
                        TextButton(onClick = { viewModel.clearAiError() }) {
                            Text(text = if (isHindi) "ठीक है" else "Dismiss")
                        }
                    }
                },
                dismissButton = if (isKeyIssue || viewModel.lastAiQuery.isNotBlank()) {
                    {
                        TextButton(onClick = { viewModel.clearAiError() }) {
                            Text(text = if (isHindi) "रद्द करें" else "Dismiss")
                        }
                    }
                } else null,
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isKeyIssue) Icons.Default.Key else Icons.Default.WarningAmber,
                            contentDescription = null,
                            tint = if (isKeyIssue) Color(0xFFD97706) else MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isKeyIssue) {
                                if (isHindi) "Pharmexis AI सेवा सूचना" else "Pharmexis AI Key Required"
                            } else {
                                if (isHindi) "कनेक्शन विफलता" else "AI Connection Issue"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                text = {
                    Text(
                        text = viewModel.aiErrorMessage ?: if (isHindi) {
                            "AI सेवा से कनेक्ट नहीं हो सका। कृपया पुनः प्रयास करें।"
                        } else {
                            "Unable to connect to AI server. Please try again."
                        }
                    )
                },
                shape = RoundedCornerShape(20.dp)
            )
        }

        // 8. Interactive Gemini API Key Setup Dialog
        if (viewModel.showApiKeyDialog) {
            ApiKeyDialog(
                viewModel = viewModel,
                onDismiss = { viewModel.showApiKeyDialog = false }
            )
        }
    }
}
