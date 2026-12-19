package com.example.ui

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.data.*
import com.example.network.Content
import com.example.network.FastAiMedicineDto
import com.example.network.GenerateContentRequest
import com.example.network.GenerateContentResponse
import com.example.network.GenerationConfig
import com.example.network.Part
import com.example.network.RetrofitClient
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException
import java.net.InetAddress
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.atomic.AtomicInteger
import kotlin.math.sqrt

sealed class Screen {
    object Home : Screen()
    object Calculator : Screen()
    object Settings : Screen()
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs: SharedPreferences = application.getSharedPreferences("medico_prefs", Context.MODE_PRIVATE)

    // User-configured Gemini API Key (stored persistently on device)
    var customApiKey by mutableStateOf(prefs.getString("custom_gemini_api_key", "") ?: "")
        private set

    // Control visibility of interactive Gemini API Key setup dialog
    var showApiKeyDialog by mutableStateOf(false)

    // Pending medicine name when user taps "Ask AI" before entering an API key
    var pendingAiQuery by mutableStateOf("")

    fun saveCustomApiKey(key: String) {
        val trimmed = key.trim()
        customApiKey = trimmed
        prefs.edit().putString("custom_gemini_api_key", trimmed).apply()
    }

    fun clearCustomApiKey() {
        customApiKey = ""
        prefs.edit().remove("custom_gemini_api_key").apply()
    }

    /**
     * Resolves the active API key:
     * 1. In-app user configured key from SharedPreferences
     * 2. BuildConfig key injected from AI Studio Secrets
     */
    fun getEffectiveApiKey(): String {
        if (customApiKey.isNotBlank()) return customApiKey.trim()
        val buildKey = BuildConfig.GEMINI_API_KEY
        if (buildKey.isNotBlank() && buildKey != "MY_GEMINI_API_KEY") {
            return buildKey.trim()
        }
        return ""
    }

    // Language setting: true = Hindi, false = English
    var isHindi by mutableStateOf(true)
        private set

    // Theme setting: true = Dark Theme, false = Light Theme
    var isDarkMode by mutableStateOf(false)
        private set

    // Current app screen
    var currentScreen by mutableStateOf<Screen>(Screen.Home)

    // Medicine selected for Detail view
    var selectedMedicineForDetail by mutableStateOf<MedicineData?>(null)

    // Home Screen search state
    var searchQuery by mutableStateOf("")
        private set

    // Alphabet filter state
    var selectedLetter by mutableStateOf("A")
        private set

    // Category filter state
    var selectedCategory by mutableStateOf<String?>(null)

    // Dosage Form filter state (e.g. "Tablet", "Syrup", "Injection", "Capsule")
    var selectedDosageFilter by mutableStateOf<String?>(null)
        private set

    // Scroll-aware top header & Home bar visibility (hide on scroll down, show on scroll up)
    var isHeaderChromeVisible by mutableStateOf(true)

    // Collapsible Dosage Form & Pharmacology Class filter panel on HomeScreen
    var isFiltersExpanded by mutableStateOf(false)

    // ==========================================
    // CLINICAL DOSE CALCULATOR 2.0 (WORLD-CLASS)
    // ==========================================
    // 0: Weight & Liquid Suspension, 1: Quick Presets, 2: IV Drip Rate, 3: BSA & Renal CrCl
    var calculatorActiveTab by mutableStateOf(0)

    // --- Mode 1: Weight & Liquid Suspension ---
    var weightInput by mutableStateOf("")
    var isWeightInLbs by mutableStateOf(false)
    var dosageInput by mutableStateOf("") // mg/kg/dose
    var frequencyInput by mutableStateOf(3) // times per day (e.g. TID = 3)
    var concentrationMgInput by mutableStateOf("250") // e.g. 250 mg
    var concentrationMlInput by mutableStateOf("5") // in 5 mL
    
    // Outputs for Mode 1
    var calculatedSingleDoseMg by mutableStateOf(0.0)
    var calculatedDailyDoseMg by mutableStateOf(0.0)
    var calculatedSingleDoseMl by mutableStateOf(0.0)
    var calculatedDailyDoseMl by mutableStateOf(0.0)
    var calculatedDose by mutableStateOf(0.0) // backward compatibility

    // --- Mode 2: Quick Clinical Drug Presets ---
    var selectedPreset by mutableStateOf<ClinicalDrugPreset?>(ClinicalCalculatorData.presets.first())
    var presetWeightInput by mutableStateOf("15")
    var presetIsWeightInLbs by mutableStateOf(false)
    var presetCalculatedSingleMg by mutableStateOf(0.0)
    var presetCalculatedSingleMl by mutableStateOf(0.0)
    var presetExceedsMax by mutableStateOf(false)

    // --- Mode 3: IV Infusion & Drip Rate ---
    var ivVolumeInput by mutableStateOf("500") // mL
    var ivHoursInput by mutableStateOf("4") // hours
    var ivMinutesInput by mutableStateOf("0") // minutes
    var selectedDropFactor by mutableStateOf(20) // gtt/mL (Standard Adult)
    var calculatedFlowRateMlPerHr by mutableStateOf(0.0)
    var calculatedDripRateGttPerMin by mutableStateOf(0.0)
    var calculatedSecondsPerDrop by mutableStateOf(0.0)

    // --- Mode 4: Body Surface Area (BSA) & Renal CrCl ---
    var bsaHeightCmInput by mutableStateOf("165")
    var bsaWeightKgInput by mutableStateOf("60")
    var calculatedBsaM2 by mutableStateOf(0.0)

    var crclAgeInput by mutableStateOf("55")
    var crclIsFemale by mutableStateOf(false)
    var crclWeightKgInput by mutableStateOf("65")
    var crclSerumCreatinineInput by mutableStateOf("1.1") // mg/dL
    var calculatedCrCl by mutableStateOf(0.0)
    var crclStaging by mutableStateOf("")

    // Live AI Loading, retry query, cache, and Error states
    var isLoadingAI by mutableStateOf(false)
        private set
    var aiErrorMessage by mutableStateOf<String?>(null)
        private set
    var lastAiQuery by mutableStateOf("")
        private set
    private val aiResultCache = mutableMapOf<String, MedicineData>()
    private var stickyFastModel: String? = prefs.getString("preferred_gemini_model", null)

    init {
        // Run initial calculations with sensible defaults
        calculateLiquidDose()
        calculatePresetDose()
        calculateIvDripRate()
        calculateBsaAndCrCl()
        // Pre-warm DNS resolution for Gemini endpoint so first AI search connects immediately
        viewModelScope.launch(Dispatchers.IO) {
            try {
                InetAddress.getByName("generativelanguage.googleapis.com")
            } catch (_: Exception) {
            }
        }
    }

    fun toggleLanguage(newValue: Boolean) {
        isHindi = newValue
    }

    fun toggleTheme() {
        isDarkMode = !isDarkMode
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
        if (query.isNotBlank()) {
            isHeaderChromeVisible = true
        }
    }

    fun selectLetter(letter: String) {
        selectedLetter = letter
        selectedCategory = null
        selectedDosageFilter = null
        isHeaderChromeVisible = true
    }

    fun selectCategory(category: String?) {
        selectedCategory = category
    }

    fun selectDosageFilter(filter: String?) {
        selectedDosageFilter = filter
    }

    fun toggleFiltersExpanded() {
        isFiltersExpanded = !isFiltersExpanded
    }

    fun activeFilterCount(): Int {
        return (if (selectedDosageFilter != null) 1 else 0) +
                (if (selectedCategory != null) 1 else 0)
    }

    fun clearAllFilters() {
        selectedDosageFilter = null
        selectedCategory = null
    }

    // --- Mode 1 Calculation: Weight & Liquid ---
    fun calculateDosage() {
        calculateLiquidDose()
    }

    fun calculateLiquidDose() {
        val rawWeight = weightInput.toDoubleOrNull() ?: 0.0
        val effectiveWeight = if (isWeightInLbs) rawWeight / 2.20462 else rawWeight
        val dosePerKg = dosageInput.toDoubleOrNull() ?: 0.0
        val freq = if (frequencyInput > 0) frequencyInput else 1
        val concMg = concentrationMgInput.toDoubleOrNull() ?: 0.0
        val concMl = concentrationMlInput.toDoubleOrNull() ?: 0.0

        if (effectiveWeight > 0.0 && dosePerKg > 0.0) {
            calculatedSingleDoseMg = effectiveWeight * dosePerKg
            calculatedDailyDoseMg = calculatedSingleDoseMg * freq
            calculatedDose = calculatedSingleDoseMg

            if (concMg > 0.0 && concMl > 0.0) {
                calculatedSingleDoseMl = (calculatedSingleDoseMg / concMg) * concMl
                calculatedDailyDoseMl = calculatedSingleDoseMl * freq
            } else {
                calculatedSingleDoseMl = 0.0
                calculatedDailyDoseMl = 0.0
            }
        } else {
            calculatedSingleDoseMg = 0.0
            calculatedDailyDoseMg = 0.0
            calculatedSingleDoseMl = 0.0
            calculatedDailyDoseMl = 0.0
            calculatedDose = 0.0
        }
    }

    // --- Mode 2 Calculation: Preset Drugs ---
    fun selectDrugPreset(preset: ClinicalDrugPreset) {
        selectedPreset = preset
        calculatePresetDose()
    }

    fun calculatePresetDose() {
        val preset = selectedPreset ?: return
        val rawWeight = presetWeightInput.toDoubleOrNull() ?: 0.0
        val effectiveWeight = if (presetIsWeightInLbs) rawWeight / 2.20462 else rawWeight

        if (effectiveWeight > 0.0) {
            val unadjustedMg = effectiveWeight * preset.standardDosePerKg
            val cappedMg = if (unadjustedMg > preset.maxSingleDoseMg) preset.maxSingleDoseMg else unadjustedMg
            presetExceedsMax = unadjustedMg > preset.maxSingleDoseMg
            presetCalculatedSingleMg = cappedMg

            if (preset.standardSuspensionMg > 0.0 && preset.standardSuspensionMl > 0.0) {
                presetCalculatedSingleMl = (cappedMg / preset.standardSuspensionMg) * preset.standardSuspensionMl
            } else {
                presetCalculatedSingleMl = 0.0
            }
        } else {
            presetCalculatedSingleMg = 0.0
            presetCalculatedSingleMl = 0.0
            presetExceedsMax = false
        }
    }

    // --- Mode 3 Calculation: IV Drip Rate ---
    fun calculateIvDripRate() {
        val volume = ivVolumeInput.toDoubleOrNull() ?: 0.0
        val hrs = ivHoursInput.toDoubleOrNull() ?: 0.0
        val mins = ivMinutesInput.toDoubleOrNull() ?: 0.0
        val totalMinutes = (hrs * 60.0) + mins
        val dropFactor = selectedDropFactor.toDouble()

        if (volume > 0.0 && totalMinutes > 0.0) {
            val totalHours = totalMinutes / 60.0
            calculatedFlowRateMlPerHr = volume / totalHours
            calculatedDripRateGttPerMin = (volume * dropFactor) / totalMinutes
            calculatedSecondsPerDrop = if (calculatedDripRateGttPerMin > 0.0) 60.0 / calculatedDripRateGttPerMin else 0.0
        } else {
            calculatedFlowRateMlPerHr = 0.0
            calculatedDripRateGttPerMin = 0.0
            calculatedSecondsPerDrop = 0.0
        }
    }

    // --- Mode 4 Calculation: BSA & Renal CrCl ---
    fun calculateBsaAndCrCl() {
        // Mosteller BSA: sqrt((height_cm * weight_kg) / 3600)
        val h = bsaHeightCmInput.toDoubleOrNull() ?: 0.0
        val w = bsaWeightKgInput.toDoubleOrNull() ?: 0.0
        if (h > 0.0 && w > 0.0) {
            calculatedBsaM2 = sqrt((h * w) / 3600.0)
        } else {
            calculatedBsaM2 = 0.0
        }

        // Cockcroft-Gault CrCl
        val age = crclAgeInput.toDoubleOrNull() ?: 0.0
        val weight = crclWeightKgInput.toDoubleOrNull() ?: 0.0
        val scr = crclSerumCreatinineInput.toDoubleOrNull() ?: 0.0

        if (age in 1.0..120.0 && weight > 0.0 && scr > 0.0) {
            var rawCrCl = ((140.0 - age) * weight) / (72.0 * scr)
            if (crclIsFemale) {
                rawCrCl *= 0.85
            }
            calculatedCrCl = rawCrCl

            crclStaging = when {
                rawCrCl >= 90.0 -> if (isHindi) "सामान्य गुर्दा कार्य (Normal ≥90 mL/min)" else "Normal Renal Function (≥90 mL/min)"
                rawCrCl in 60.0..89.9 -> if (isHindi) "हल्की कमी (Mild Impairment 60-89 mL/min)" else "Mild Impairment (60-89 mL/min)"
                rawCrCl in 30.0..59.9 -> if (isHindi) "मध्यम कमी (Moderate Impairment 30-59 mL/min - खुराक कम करें)" else "Moderate Impairment (30-59 mL/min - Dose adjustment advised)"
                rawCrCl in 15.0..29.9 -> if (isHindi) "गंभीर कमी (Severe Impairment 15-29 mL/min - सख्त सावधानी)" else "Severe Impairment (15-29 mL/min - Strict monitoring)"
                else -> if (isHindi) "किडनी फेलियर (Kidney Failure <15 mL/min)" else "Kidney Failure (<15 mL/min)"
            }
        } else {
            calculatedCrCl = 0.0
            crclStaging = ""
        }
    }

    // Total count of medicines in selected section (50 per letter)
    fun getTotalCountForSelectedLetter(): Int {
        return LocalMedicineDatabase.getMedicinesForLetter(selectedLetter).size
    }

    // List of displayed medicines (filtering offline database or showing search results)
    fun getFilteredMedicines(): List<MedicineData> {
        if (searchQuery.isNotBlank()) {
            val query = searchQuery.trim()
            return LocalMedicineDatabase.localizedMedicineData.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.generic.contains(query, ignoreCase = true) ||
                        it.category_en.contains(query, ignoreCase = true) ||
                        it.category_hi.contains(query, ignoreCase = true)
            }
        }

        // Active letter catalog (50 curated real drugs per alphabet)
        val letterMedicines = LocalMedicineDatabase.getMedicinesForLetter(selectedLetter)

        return letterMedicines.filter { med ->
            val categoryKey = if (isHindi) med.category_hi else med.category_en
            val matchesCategory = selectedCategory == null || categoryKey == selectedCategory

            val matchesDosage = if (selectedDosageFilter == null) {
                true
            } else {
                med.dosageForms.any { form ->
                    form.equals(selectedDosageFilter, ignoreCase = true) ||
                            (selectedDosageFilter == "Tablet" && form.contains("Tablet", ignoreCase = true)) ||
                            (selectedDosageFilter == "Syrup" && (form.contains("Syrup", ignoreCase = true) || form.contains("Suspension", ignoreCase = true))) ||
                            (selectedDosageFilter == "Injection" && (form.contains("Injection", ignoreCase = true) || form.contains("Infusion", ignoreCase = true))) ||
                            (selectedDosageFilter == "Capsule" && form.contains("Capsule", ignoreCase = true)) ||
                            (selectedDosageFilter == "Inhaler" && (form.contains("Inhaler", ignoreCase = true) || form.contains("Rotacap", ignoreCase = true) || form.contains("Nebulizer", ignoreCase = true))) ||
                            (selectedDosageFilter == "Ointment/Drops" && (form.contains("Ointment", ignoreCase = true) || form.contains("Drops", ignoreCase = true) || form.contains("Gel", ignoreCase = true) || form.contains("Cream", ignoreCase = true) || form.contains("Spray", ignoreCase = true) || form.contains("Lotion", ignoreCase = true)))
                }
            }

            matchesCategory && matchesDosage
        }
    }

    // Get unique categories for currently selected letter
    fun getCategoriesForSelectedLetter(): List<String> {
        val letterMedicines = LocalMedicineDatabase.getMedicinesForLetter(selectedLetter)
        return letterMedicines
            .map { if (isHindi) it.category_hi else it.category_en }
            .distinct()
    }

    // Prioritize ultra-fast Flash-Lite & non-thinking Flash models for minimum search latency
    private val baseModelPriority = listOf(
        "gemini-3.5-flash-lite",
        "gemini-2.0-flash",
        "gemini-3.1-flash-lite",
        "gemini-2.5-flash-lite",
        "gemini-3.6-flash",
        "gemini-2.5-flash"
    )

    private fun orderedModelsForRace(): List<String> {
        val sticky = stickyFastModel
        return if (!sticky.isNullOrBlank()) {
            (listOf(sticky) + baseModelPriority).distinct()
        } else {
            baseModelPriority
        }
    }

    /**
     * Races candidate Gemini models in parallel pairs so slow/congested/unavailable
     * models never stall the request sequentially. First successful response wins immediately.
     */
    private suspend fun executeGeminiWithRetryAndFallback(
        apiKey: String,
        request: GenerateContentRequest
    ): GenerateContentResponse {
        var lastException: Exception? = null
        val waves = orderedModelsForRace().chunked(2)

        for (wave in waves) {
            try {
                return raceWave(wave, apiKey, request)
            } catch (e: HttpException) {
                if (isKeyAuthenticationFailure(e)) throw e
                lastException = e
            } catch (e: UnknownHostException) {
                throw e
            } catch (e: Exception) {
                lastException = e
            }
        }

        throw lastException ?: IOException("Unable to reach Gemini service")
    }

    private suspend fun raceWave(
        models: List<String>,
        apiKey: String,
        request: GenerateContentRequest
    ): GenerateContentResponse = supervisorScope {
        val winner = CompletableDeferred<Pair<String, GenerateContentResponse>>()
        val remaining = AtomicInteger(models.size)
        var firstAuthError: HttpException? = null
        var firstOfflineError: UnknownHostException? = null
        var latestError: Exception? = null

        val jobs = models.map { model ->
            async(Dispatchers.IO) {
                try {
                    val resp = RetrofitClient.service.generateContent(model, apiKey, request)
                    val hasText = !resp.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text.isNullOrBlank()
                    if (hasText) {
                        winner.complete(model to resp)
                    } else {
                        throw IOException("Empty AI response from $model")
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: HttpException) {
                    if (isKeyAuthenticationFailure(e)) {
                        firstAuthError = e
                        winner.completeExceptionally(e)
                    } else {
                        latestError = e
                    }
                } catch (e: UnknownHostException) {
                    firstOfflineError = e
                    winner.completeExceptionally(e)
                } catch (e: Exception) {
                    latestError = e
                } finally {
                    if (remaining.decrementAndGet() == 0 && !winner.isCompleted) {
                        winner.completeExceptionally(
                            firstAuthError
                                ?: firstOfflineError
                                ?: latestError
                                ?: IOException("All models in wave failed")
                        )
                    }
                }
            }
        }

        try {
            val (winningModel, winningResponse) = winner.await()
            if (stickyFastModel != winningModel) {
                stickyFastModel = winningModel
                prefs.edit().putString("preferred_gemini_model", winningModel).apply()
            }
            jobs.forEach { it.cancel() }
            winningResponse
        } catch (e: Exception) {
            jobs.forEach { it.cancel() }
            throw e
        }
    }

    private fun isKeyAuthenticationFailure(e: Exception): Boolean {
        if (e is HttpException) {
            val code = e.code()
            val body = try {
                e.response()?.errorBody()?.string().orEmpty()
            } catch (_: Exception) {
                ""
            }
            if (code == 401 || code == 403) return true
            if (code == 400 && (body.contains("API_KEY", ignoreCase = true) || body.contains("key", ignoreCase = true))) {
                return true
            }
        }
        val msg = e.localizedMessage.orEmpty()
        return msg.contains("API_KEY_INVALID", ignoreCase = true) ||
            msg.contains("API key not valid", ignoreCase = true)
    }

    private fun formatGeminiError(e: Exception): String {
        if (isKeyAuthenticationFailure(e)) {
            return if (isHindi) {
                "API Key अमान्य (Invalid) या समाप्त हो चुकी है। कृपया अपनी सही Google Gemini API Key दर्ज करें।"
            } else {
                "Gemini API Key is invalid or expired. Please tap 'Set API Key' to enter a valid key."
            }
        }

        if (e is HttpException) {
            return when (e.code()) {
                503, 502, 504, 500 -> if (isHindi) {
                    "Google Gemini सर्वर अभी बहुत व्यस्त है (HTTP ${e.code()})। कृपया कुछ सेकंड बाद पुनः प्रयास करें।"
                } else {
                    "Google Gemini servers are temporarily experiencing high demand (HTTP ${e.code()}). Please try again in a few seconds."
                }
                429 -> if (isHindi) {
                    "API अनुरोध सीमा (Rate Limit 429) पूरी हो गई है। कृपया थोड़ी देर रुककर पुनः प्रयास करें।"
                } else {
                    "API rate limit reached (HTTP 429). Please wait a moment and try again."
                }
                else -> if (isHindi) {
                    "AI सर्वर त्रुटि (HTTP ${e.code()})। कृपया कुछ देर बाद पुनः प्रयास करें।"
                } else {
                    "AI server error (HTTP ${e.code()}). Please try again shortly."
                }
            }
        }

        if (e is UnknownHostException || e is SocketTimeoutException || e is IOException) {
            return if (isHindi) {
                "इंटरनेट कनेक्शन कमजोर है या सर्वर से संपर्क नहीं हो पाया। कृपया नेटवर्क जांचकर पुनः प्रयास करें।"
            } else {
                "Unable to reach AI servers. Please check your internet connection and tap Retry."
            }
        }

        val detail = e.localizedMessage?.trim().orEmpty().ifBlank { "Unexpected error" }
        return if (isHindi) {
            "जवाब ढूँढने में त्रुटि आई: $detail"
        } else {
            "AI connection or parsing failed: $detail"
        }
    }

    // Test user-provided Gemini API key with a ping
    fun testGeminiApiKey(testKey: String, onResult: (Boolean, String) -> Unit) {
        val trimmed = testKey.trim()
        if (trimmed.isBlank()) {
            onResult(false, if (isHindi) "कृपया पहले API Key दर्ज करें" else "Please enter an API Key first")
            return
        }

        viewModelScope.launch {
            try {
                val pingRequest = GenerateContentRequest(
                    contents = listOf(Content(parts = listOf(Part(text = "Return JSON: {\"status\":\"ok\"}")))),
                    generationConfig = GenerationConfig(maxOutputTokens = 32)
                )
                val resp = executeGeminiWithRetryAndFallback(trimmed, pingRequest)
                val rawText = resp.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                if (!rawText.isNullOrBlank()) {
                    onResult(true, if (isHindi) "सफलता! Google Gemini API सक्रिय है और ठीक से काम कर रही है।" else "Success! Google Gemini API connection verified.")
                } else {
                    onResult(false, if (isHindi) "सर्वर से कोई उत्तर नहीं मिला।" else "Received empty response from server.")
                }
            } catch (e: Exception) {
                Log.e("MEDICO_AI", "API Key test failed", e)
                onResult(false, formatGeminiError(e))
            }
        }
    }

    fun retryLastAiQuery(onCompletion: (MedicineData) -> Unit) {
        if (lastAiQuery.isNotBlank()) {
            askGeminiLive(lastAiQuery, onCompletion)
        }
    }

    // Fetch details of an uncatalogged medicine using fast parallel Flash-Lite lookup + disk & memory cache
    fun askGeminiLive(medicineName: String, onCompletion: (MedicineData) -> Unit) {
        val trimmedQuery = medicineName.trim()
        if (trimmedQuery.isBlank()) return
        lastAiQuery = trimmedQuery

        val cacheKey = "${trimmedQuery.lowercase()}_${if (isHindi) "hi" else "en"}"
        aiResultCache[cacheKey]?.let { cached ->
            onCompletion(cached)
            return
        }

        // Check persistent on-device cache before making a network call
        prefs.getString("ai_drug_$cacheKey", null)?.let { cachedJson ->
            try {
                RetrofitClient.moshiInstance.adapter(MedicineData::class.java).fromJson(cachedJson)?.let { savedMed ->
                    aiResultCache[cacheKey] = savedMed
                    onCompletion(savedMed)
                    return
                }
            } catch (_: Exception) {
            }
        }

        val apiKey = getEffectiveApiKey()
        if (apiKey.isBlank()) {
            pendingAiQuery = trimmedQuery
            showApiKeyDialog = true
            return
        }

        viewModelScope.launch {
            isLoadingAI = true
            aiErrorMessage = null

            val targetLang = if (isHindi) "Hindi (Devanagari)" else "English"
            val prompt = "JSON only for drug '$trimmedQuery' in $targetLang (max 10 words per field): " +
                "{\"category\":\"\",\"name\":\"$trimmedQuery\",\"generic\":\"\",\"dosageForms\":[\"Tablet\"],\"uses\":\"\",\"mechanism\":\"\",\"sideEffects\":\"\",\"timing\":\"\",\"warnings\":\"\",\"foodInteraction\":\"\"}"

            val request = GenerateContentRequest(
                contents = listOf(Content(parts = listOf(Part(text = prompt)))),
                generationConfig = GenerationConfig(
                    responseMimeType = "application/json",
                    temperature = 0.1f,
                    maxOutputTokens = 320
                )
            )

            try {
                val response = executeGeminiWithRetryAndFallback(apiKey, request)

                val rawText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
                if (rawText.isNullOrBlank()) {
                    throw IOException("Gemini returned an empty response")
                }

                val cleanJson = sanitizeJson(rawText)

                val parsedData = withContext(Dispatchers.Default) {
                    val fastAdapter = RetrofitClient.moshiInstance.adapter(FastAiMedicineDto::class.java)
                    val dto = fastAdapter.fromJson(cleanJson)
                    if (dto != null && (dto.uses.isNotBlank() || dto.timing.isNotBlank() || dto.mechanism.isNotBlank())) {
                        val info = MedicineInfo(
                            uses = dto.uses.ifBlank { if (isHindi) "चिकित्सक के परामर्श अनुसार उपयोग करें।" else "Use as directed by your physician." },
                            mechanism = dto.mechanism.ifBlank { if (isHindi) "लक्षित चिकित्सीय क्रिया।" else "Targeted pharmacological action." },
                            sideEffects = dto.sideEffects.ifBlank { if (isHindi) "सामान्य लक्षणों पर ध्यान दें।" else "Monitor for common side effects." },
                            timing = dto.timing.ifBlank { if (isHindi) "डॉक्टर द्वारा बताई खुराक व समय अनुसार लें।" else "Take at prescribed dose and schedule." },
                            warnings = dto.warnings.ifBlank { if (isHindi) "गर्भावस्था या एलर्जी में डॉक्टर से पूछें।" else "Consult doctor in pregnancy or allergy." },
                            foodInteraction = dto.foodInteraction.ifBlank { if (isHindi) "शराब से बचें; सादे पानी के साथ लें।" else "Avoid alcohol; take with water." }
                        )
                        MedicineData(
                            name = dto.name.ifBlank { trimmedQuery },
                            generic = dto.generic.ifBlank { "Clinical Pharmacology" },
                            category_en = dto.category.ifBlank { "Medicine" },
                            category_hi = dto.category.ifBlank { "औषधि" },
                            letter = trimmedQuery.firstOrNull()?.uppercase() ?: "A",
                            dosageForms = dto.dosageForms.ifEmpty { listOf("Tablet") },
                            en = info,
                            hi = info
                        )
                    } else {
                        RetrofitClient.moshiInstance.adapter(MedicineData::class.java).fromJson(cleanJson)
                    }
                }

                if (parsedData != null) {
                    aiResultCache[cacheKey] = parsedData
                    try {
                        val serialized = RetrofitClient.moshiInstance.adapter(MedicineData::class.java).toJson(parsedData)
                        prefs.edit().putString("ai_drug_$cacheKey", serialized).apply()
                    } catch (_: Exception) {
                    }
                    onCompletion(parsedData)
                } else {
                    throw IOException("Deserialized JSON is null")
                }

            } catch (e: Exception) {
                Log.e("MEDICO_AI", "Error calling Gemini API", e)
                aiErrorMessage = formatGeminiError(e)
            } finally {
                isLoadingAI = false
            }
        }
    }

    private fun sanitizeJson(raw: String): String {
        var clean = raw.trim()
        if (clean.startsWith("```json", ignoreCase = true)) {
            clean = clean.removePrefix("```json").removePrefix("```JSON")
        } else if (clean.startsWith("```")) {
            clean = clean.removePrefix("```")
        }
        if (clean.endsWith("```")) {
            clean = clean.removeSuffix("```")
        }
        clean = clean.trim()
        val firstBrace = clean.indexOf('{')
        val lastBrace = clean.lastIndexOf('}')
        if (firstBrace >= 0 && lastBrace > firstBrace) {
            clean = clean.substring(firstBrace, lastBrace + 1)
        }
        return clean.trim()
    }

    fun clearAiError() {
        aiErrorMessage = null
    }
}
