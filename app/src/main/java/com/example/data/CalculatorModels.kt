package com.example.data

data class ClinicalDrugPreset(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val standardDosePerKg: Double, // mg/kg/dose
    val frequencyPerDay: Int, // e.g., 3 for TID
    val frequencyLabelEn: String,
    val frequencyLabelHi: String,
    val maxSingleDoseMg: Double,
    val maxDailyDoseMg: Double,
    val standardSuspensionMg: Double, // e.g. 250
    val standardSuspensionMl: Double, // e.g. 5
    val clinicalNotesEn: String,
    val clinicalNotesHi: String
)

data class DripSetOption(
    val nameEn: String,
    val nameHi: String,
    val dropFactor: Int // drops per mL (gtt/mL)
)

object ClinicalCalculatorData {
    val presets = listOf(
        ClinicalDrugPreset(
            id = "paracetamol",
            nameEn = "Paracetamol (Acetaminophen)",
            nameHi = "पैरासिटामोल (Paracetamol)",
            standardDosePerKg = 15.0,
            frequencyPerDay = 4,
            frequencyLabelEn = "Every 4 to 6 hours (Max 4 times/day)",
            frequencyLabelHi = "हर 4 से 6 घंटे में (दिन में अधिकतम 4 बार)",
            maxSingleDoseMg = 1000.0,
            maxDailyDoseMg = 4000.0,
            standardSuspensionMg = 250.0,
            standardSuspensionMl = 5.0,
            clinicalNotesEn = "First-line antipyretic & analgesic. Max 60 mg/kg/day or 4000 mg/day total.",
            clinicalNotesHi = "बुखार और दर्द की पहली पसंद। 24 घंटे में अधिकतम 60 mg/kg या 4000 mg से अधिक न दें।"
        ),
        ClinicalDrugPreset(
            id = "amoxicillin",
            nameEn = "Amoxicillin",
            nameHi = "अमोक्सिसिलिन (Amoxicillin)",
            standardDosePerKg = 25.0,
            frequencyPerDay = 2,
            frequencyLabelEn = "Every 12 hours (Twice daily / BD)",
            frequencyLabelHi = "हर 12 घंटे में (दिन में 2 बार / BD)",
            maxSingleDoseMg = 1000.0,
            maxDailyDoseMg = 2000.0,
            standardSuspensionMg = 250.0,
            standardSuspensionMl = 5.0,
            clinicalNotesEn = "High-dose otitis/respiratory infection protocol (40-90 mg/kg/day). Take with meals.",
            clinicalNotesHi = "कान, गले और छाती के इन्फेक्शन के लिए। भोजन के बाद लें।"
        ),
        ClinicalDrugPreset(
            id = "ibuprofen",
            nameEn = "Ibuprofen",
            nameHi = "आइबूप्रोफेन (Ibuprofen)",
            standardDosePerKg = 10.0,
            frequencyPerDay = 3,
            frequencyLabelEn = "Every 6 to 8 hours (Three times / TID)",
            frequencyLabelHi = "हर 6 से 8 घंटे में (दिन में 3 बार / TID)",
            maxSingleDoseMg = 400.0,
            maxDailyDoseMg = 1200.0,
            standardSuspensionMg = 100.0,
            standardSuspensionMl = 5.0,
            clinicalNotesEn = "Only for children > 6 months. Always administer with food or milk to protect stomach.",
            clinicalNotesHi = "6 महीने से बड़े बच्चों के लिए। पेट की सुरक्षा के लिए हमेशा भोजन या दूध के साथ दें।"
        ),
        ClinicalDrugPreset(
            id = "azithromycin",
            nameEn = "Azithromycin",
            nameHi = "एज़िथ्रोमाइसिन (Azithromycin)",
            standardDosePerKg = 10.0,
            frequencyPerDay = 1,
            frequencyLabelEn = "Once daily for 3 consecutive days (OD)",
            frequencyLabelHi = "दिन में एक बार, लगातार 3 दिन तक (OD)",
            maxSingleDoseMg = 500.0,
            maxDailyDoseMg = 500.0,
            standardSuspensionMg = 200.0,
            standardSuspensionMl = 5.0,
            clinicalNotesEn = "Take 1 hour before or 2 hours after meals with water. Complete 3-day course.",
            clinicalNotesHi = "भोजन से 1 घंटा पहले या 2 घंटे बाद लें। 3 दिन का कोर्स पूरा करें।"
        ),
        ClinicalDrugPreset(
            id = "ceftriaxone",
            nameEn = "Ceftriaxone (IV/IM)",
            nameHi = "सेफ्ट्रियाक्सोन (Ceftriaxone)",
            standardDosePerKg = 50.0,
            frequencyPerDay = 1,
            frequencyLabelEn = "Once daily (or divided q12h for severe sepsis)",
            frequencyLabelHi = "दिन में एक बार (गंभीर संक्रमण में 12-12 घंटे पर)",
            maxSingleDoseMg = 2000.0,
            maxDailyDoseMg = 4000.0,
            standardSuspensionMg = 1000.0,
            standardSuspensionMl = 10.0,
            clinicalNotesEn = "Parenteral cephalosporin for bacteremia, pneumonia, and meningitis. Dilute appropriately.",
            clinicalNotesHi = "नस में (IV) या कूल्हे पर (IM) गंभीर बैक्टीरियल इन्फेक्शन और सेप्सिस के लिए।"
        ),
        ClinicalDrugPreset(
            id = "ondansetron",
            nameEn = "Ondansetron",
            nameHi = "ओन्डैनसेट्रॉन (Ondansetron)",
            standardDosePerKg = 0.15,
            frequencyPerDay = 3,
            frequencyLabelEn = "Every 8 hours as needed for vomiting",
            frequencyLabelHi = "उल्टी होने पर हर 8 घंटे में आवश्यकतानुसार",
            maxSingleDoseMg = 8.0,
            maxDailyDoseMg = 24.0,
            standardSuspensionMg = 2.0,
            standardSuspensionMl = 5.0,
            clinicalNotesEn = "Indicated for acute gastroenteritis and chemotherapy-induced emesis. Fast acting.",
            clinicalNotesHi = "उल्टी, मतली और पेट के संक्रमण में उल्टी रोकने के लिए तेज असरदार।"
        ),
        ClinicalDrugPreset(
            id = "cetirizine",
            nameEn = "Cetirizine Syrup",
            nameHi = "सिटिरिज़िन सिरप (Cetirizine)",
            standardDosePerKg = 0.25,
            frequencyPerDay = 1,
            frequencyLabelEn = "Once daily at bedtime",
            frequencyLabelHi = "रोजाना रात को सोने से पहले",
            maxSingleDoseMg = 10.0,
            maxDailyDoseMg = 10.0,
            standardSuspensionMg = 5.0,
            standardSuspensionMl = 5.0,
            clinicalNotesEn = "Pediatric antiallergic for hives, rhinitis, and itching. May cause mild drowsiness.",
            clinicalNotesHi = "एलर्जी, छींकें, पित्ती और खुजली के लिए। हल्की नींद आ सकती है।"
        ),
        ClinicalDrugPreset(
            id = "zinc",
            nameEn = "Zinc Sulfate",
            nameHi = "जिंक सल्फेट (Zinc Sulfate)",
            standardDosePerKg = 1.0,
            frequencyPerDay = 1,
            frequencyLabelEn = "Once daily for 14 continuous days",
            frequencyLabelHi = "दिन में एक बार, लगातार 14 दिनों तक",
            maxSingleDoseMg = 20.0,
            maxDailyDoseMg = 20.0,
            standardSuspensionMg = 20.0,
            standardSuspensionMl = 5.0,
            clinicalNotesEn = "WHO guideline for acute pediatric diarrhea: 10 mg/day if <6 months, 20 mg/day if ≥6 months.",
            clinicalNotesHi = "डब्ल्यूएचओ बाल दस्त प्रोटोकॉल: 6 माह से छोटे को 10 mg, 6 माह से बड़े को 20 mg रोज 14 दिन दें।"
        )
    )

    val dripSets = listOf(
        DripSetOption("Standard Adult Set (20 gtt/mL)", "मानक वयस्क सेट (20 gtt/mL)", 20),
        DripSetOption("Microdrip Pediatric Set (60 gtt/mL)", "माइक्रोड्रिप बाल सेट (60 gtt/mL)", 60),
        DripSetOption("Blood Transfusion Set (15 gtt/mL)", "ब्लड ट्रांसफ्यूजन सेट (15 gtt/mL)", 15),
        DripSetOption("Macro Infusion Set (10 gtt/mL)", "मैक्रो इन्फ्यूजन सेट (10 gtt/mL)", 10)
    )
}
