package com.example.data

/**
 * Rich, medically accurate bilingual clinical templates by pharmacological class.
 * Each medicine pairs these class-level mechanisms, side-effects, warnings, and interactions
 * with drug-specific name, generic composition, dosage forms, clinical uses, and dosing timing.
 */
enum class ClinicalClass(
    val categoryEn: String,
    val categoryHi: String,
    val mechanismEn: String,
    val mechanismHi: String,
    val sideEffectsEn: String,
    val sideEffectsHi: String,
    val warningsEn: String,
    val warningsHi: String,
    val foodEn: String,
    val foodHi: String
) {
    ANTIBIOTIC_BETA_LACTAM(
        categoryEn = "Anti-Infective Agents -> Beta-Lactam Antibiotics",
        categoryHi = "संक्रमण रोधी दवाएं -> बीटा-लैक्टम एंटीबायोटिक",
        mechanismEn = "Binds penicillin-binding proteins (PBPs) to inhibit bacterial peptidoglycan cell wall cross-linking, causing osmotic bacteriolysis.",
        mechanismHi = "यह बैक्टीरिया की कोशिका भित्ति (Cell Wall) बनने की प्रक्रिया को रोककर संक्रमण फैलाने वाले कीटाणुओं को जड़ से नष्ट करता है।",
        sideEffectsEn = "Diarrhea, nausea, mild abdominal discomfort, skin rash, or oral/vaginal candidiasis.",
        sideEffectsHi = "हल्के दस्त, मतली, पेट में मरोड़, त्वचा पर चकत्ते या एलर्जी रिएक्शन।",
        warningsEn = "Contraindicated in severe penicillin/cephalosporin anaphylaxis. Complete the entire prescribed course to prevent antibiotic resistance.",
        warningsHi = "पेनिसिलिन या सेफलोस्पोरिन से गंभीर एलर्जी वाले मरीज न लें। संक्रमण दोबारा न लौटे इसके लिए पूरा कोर्स समय पर पूरा करें।",
        foodEn = "Take with a full glass of water; administer with meals if mild stomach upset occurs. Maintain hydration.",
        foodHi = "भरपूर पानी के साथ लें; पेट में जलन से बचने के लिए हल्के भोजन के बाद लेना बेहतर रहता है।"
    ),
    ANTIBIOTIC_MACROLIDE_FLUORO(
        categoryEn = "Anti-Infective Agents -> Broad-Spectrum Antibiotics",
        categoryHi = "संक्रमण रोधी दवाएं -> ब्रॉड-स्पेक्ट्रम एंटीबायोटिक",
        mechanismEn = "Inhibits essential bacterial protein synthesis (50S ribosome) or DNA replication (DNA gyrase), halting pathogen proliferation.",
        mechanismHi = "यह बैक्टीरिया के प्रोटीन निर्माण या डीएनए विभाजन को रोककर शरीर में संक्रमण को फैलने से तुरंत रोकता है।",
        sideEffectsEn = "Nausea, loose stools, metallic taste, mild headache, dizziness, or QT interval sensitivity.",
        sideEffectsHi = "जी मिचलाना, दस्त, मुंह का स्वाद कड़वा होना, हल्का सिरदर्द या चक्कर।",
        warningsEn = "Use caution in known QT prolongation, myasthenia gravis, or severe liver impairment. Do not skip doses.",
        warningsHi = "दिल की धड़कन अनियमित होने (QT prolongation) या लिवर की गंभीर बीमारी में डॉक्टर की निगरानी में लें।",
        foodEn = "Separate doses by 2 hours from calcium, iron, milk, or antacids to preserve full intestinal absorption.",
        foodHi = "दूध, दही, कैल्शियम या आयरन की गोली के साथ तुरंत न लें; दवा से कम से कम 2 घंटे का अंतर रखें।"
    ),
    ANTIBIOTIC_NITROIMIDAZOLE_OTHER(
        categoryEn = "Anti-Infective Agents -> Anaerobic & Antiprotozoal",
        categoryHi = "संक्रमण रोधी दवाएं -> पेट व परजीवी संक्रमण",
        mechanismEn = "Enters anaerobic bacteria and protozoa where reduced nitro intermediates disrupt microbial DNA strands, causing rapid cell death.",
        mechanismHi = "यह पेट और आंतों के एनारोबिक बैक्टीरिया व अमीबा परजीवी के डीएनए को तोड़कर संक्रमण ठीक करता है।",
        sideEffectsEn = "Metallic taste, nausea, dark-colored urine (harmless), dry mouth, mild abdominal cramps.",
        sideEffectsHi = "मुंह में धातु जैसा स्वाद, मतली, पेशाब का रंग गहरा होना, मुंह सूखना।",
        warningsEn = "Avoid prolonged high-dose courses without supervision due to peripheral neuropathy risk. Report numbness promptly.",
        warningsHi = "बिना डॉक्टर की सलाह के लंबे समय तक न लें। हाथ-पैरों में झुनझुनी होने पर डॉक्टर को बताएं।",
        foodEn = "Strictly avoid all alcohol during treatment and for 48-72 hours afterward to prevent severe disulfiram-like reactions.",
        foodHi = "इलाज के दौरान और दवा बंद करने के 3 दिन बाद तक शराब का सेवन पूरी तरह वर्जित है।"
    ),
    ANTIVIRAL(
        categoryEn = "Anti-Infective Agents -> Antivirals",
        categoryHi = "संक्रमण रोधी दवाएं -> एंटीवायरल",
        mechanismEn = "Inhibits viral DNA/RNA polymerase or protease enzymes, blocking viral genome replication and shedding.",
        mechanismHi = "यह वायरस के गुणन (Replication) को रोककर शरीर में वायरल संक्रमण की तीव्रता और अवधि कम करता है।",
        sideEffectsEn = "Headache, fatigue, nausea, mild abdominal pain, transient elevation of liver or renal markers.",
        sideEffectsHi = "सिरदर्द, थकान, जी मिचलाना, पेट में हल्का दर्द या सुस्ती।",
        warningsEn = "Maintain high fluid intake to protect renal tubules. Adjust dose in chronic kidney disease.",
        warningsHi = "किडनी को सुरक्षित रखने के लिए दिन भर खूब पानी पिएं। किडनी के मरीजों में खुराक डॉक्टर तय करेंगे।",
        foodEn = "Take with or without meals; high hydration reduces risk of renal crystal precipitation.",
        foodHi = "भोजन के साथ या बाद में ले सकते हैं; पर्याप्त तरल पदार्थ लेते रहें।"
    ),
    ANTIFUNGAL(
        categoryEn = "Anti-Infective Agents -> Antifungals",
        categoryHi = "संक्रमण रोधी दवाएं -> एंटीफंगल (फंगस रोधी)",
        mechanismEn = "Inhibits fungal cytochrome P450 14-alpha-demethylase or squalene epoxidase, blocking ergosterol synthesis and disrupting fungal cell membranes.",
        mechanismHi = "यह फंगस की कोशिका झिल्ली में एर्गोस्टेरॉल बनने से रोककर फंगल संक्रमण को जड़ से खत्म करता है।",
        sideEffectsEn = "Mild stomach upset, skin irritation (topical), headache, transient liver enzyme rise (oral).",
        sideEffectsHi = "हल्की मतली, लगाने वाली जगह पर हल्की जलन (क्रीम), सिरदर्द या पेट की गड़बड़ी।",
        warningsEn = "Check drug interactions (statins, warfarin) for systemic azoles; monitor liver enzymes during multi-week therapy.",
        warningsHi = "लंबे समय तक खाने वाली फंगस की दवा लेने पर लिवर जांच कराएं। क्रीम को आंखों से दूर रखें।",
        foodEn = "Follow specific meal instructions; avoid alcohol to minimize additive hepatic stress.",
        foodHi = "निर्धारित समय पर लें; लिवर पर दबाव से बचने के लिए शराब से दूर रहें।"
    ),
    ANALGESIC_NSAID(
        categoryEn = "Musculoskeletal & Pain -> Analgesics & NSAIDs",
        categoryHi = "दर्द व सूजन की दवाएं -> एनाल्जेसिक एवं NSAID",
        mechanismEn = "Inhibits cyclooxygenase (COX-1 / COX-2) enzymes to suppress prostaglandin synthesis, relieving pain, fever, and tissue inflammation.",
        mechanismHi = "यह शरीर में दर्द, बुखार और सूजन पैदा करने वाले प्रोस्टाग्लैंडीन रसायन को बनने से रोकता है।",
        sideEffectsEn = "Gastric acidity, epigastric discomfort, nausea, fluid retention, mild dizziness.",
        sideEffectsHi = "पेट में एसिडिटी या जलन, मतली, हल्की सूजन या चक्कर आना।",
        warningsEn = "Avoid in active peptic ulcer, severe renal impairment, third trimester of pregnancy, or aspirin-sensitive asthma. Use lowest effective dose.",
        warningsHi = "पेट के अल्सर, गंभीर किडनी रोग या गर्भावस्था के अंतिम महीनों में न लें। हमेशा कम से कम असरदार खुराक लें।",
        foodEn = "Always take after meals or with milk/antacid if needed; avoid alcohol and excess NSAID stacking.",
        foodHi = "हमेशा खाना खाने के बाद पानी के साथ लें ताकि पेट में गैस या छाले न हों। शराब से बचें।"
    ),
    ANALGESIC_OPIOID_NEUROPATHIC(
        categoryEn = "Pain & Neurology -> Central / Neuropathic Analgesics",
        categoryHi = "दर्द एवं नस रोग -> न्यूरोपैथिक व सेंट्रल दर्द निवारक",
        mechanismEn = "Modulates central pain pathways via mu-opioid receptors, alpha-2-delta calcium channels, or descending serotonin-norepinephrine inhibition.",
        mechanismHi = "यह मस्तिष्क और रीढ़ की हड्डी में दर्द के सिग्नलों की संवेदनशीलता को कम कर नसों व तेज दर्द से राहत देता है।",
        sideEffectsEn = "Drowsiness, dizziness, dry mouth, constipation, mild unsteadiness.",
        sideEffectsHi = "नींद या सुस्ती आना, चक्कर, मुंह सूखना, कब्ज या हल्का भारीपन।",
        warningsEn = "Do not drive or operate machinery until response is clear. Do not stop chronic therapy abruptly; taper gradually.",
        warningsHi = "दवा लेने के बाद वाहन या भारी मशीन न चलाएं। लंबे इलाज के बाद अचानक बंद न करें।",
        foodEn = "Strictly avoid alcohol and sedatives, which dangerously amplify CNS and respiratory depression.",
        foodHi = "शराब या नींद की अन्य दवाओं के साथ कभी न लें, यह खतरनाक सुस्ती ला सकती है।"
    ),
    CARDIO_ANTIHYPERTENSIVE(
        categoryEn = "Cardiovascular Drugs -> Antihypertensives",
        categoryHi = "हृदय रोग की दवाएं -> हाई बीपी नियंत्रण",
        mechanismEn = "Lowers systemic vascular resistance via RAAS blockade (ACE/ARB), calcium channel inhibition, or selective beta-adrenergic modulation.",
        mechanismHi = "यह रक्त नलिकाओं को फैलाकर और दिल पर दबाव घटाकर ब्लड प्रेशर को सुरक्षित स्तर पर नियंत्रित रखता है।",
        sideEffectsEn = "Dizziness on standing, mild headache, fatigue, ankle edema (CCBs) or dry cough (ACEi).",
        sideEffectsHi = "खड़े होने पर हल्का चक्कर, थकान, पैरों में हल्की सूजन या सूखी खांसी।",
        warningsEn = "Monitor blood pressure and renal electrolytes regularly. Rise slowly from sitting/lying positions. ACEi/ARBs are contraindicated in pregnancy.",
        warningsHi = "नियमित बीपी जांच कराएं। लेटकर या बैठकर धीरे-धीरे उठें। प्रेग्नेंसी में ACEi/ARB दवाएं वर्जित हैं।",
        foodEn = "Maintain low-sodium diet; avoid excessive potassium salt substitutes (with ACEi/ARBs) and grapefruit juice (with CCBs).",
        foodHi = "कम नमक वाला आहार लें; जरूरत से ज्यादा पोटैशियम युक्त नमक या अंगूर के जूस से बचें।"
    ),
    CARDIO_DIURETIC(
        categoryEn = "Cardiovascular & Renal -> Diuretics",
        categoryHi = "हृदय व किडनी दवाएं -> डाइयूरेटिक्स (पेशाब बढ़ाने वाली)",
        mechanismEn = "Inhibits sodium-chloride reabsorption in the loop of Henle, distal tubule, or collecting duct, promoting diuresis and reducing fluid overload.",
        mechanismHi = "यह किडनी के माध्यम से अतिरिक्त पानी और नमक को बाहर निकालकर सूजन और ब्लड प्रेशर कम करता है।",
        sideEffectsEn = "Increased urination frequency, electrolyte imbalance (potassium/sodium shifts), dizziness, muscle cramps.",
        sideEffectsHi = "बार-बार पेशाब आना, शरीर में सोडियम या पोटैशियम की कमी, कमजोरी, चक्कर।",
        warningsEn = "Monitor serum electrolytes, kidney function, and daily weight. Avoid dehydration.",
        warningsHi = "इलेक्ट्रोलाइट्स और किडनी की जांच कराते रहें; शरीर में पानी की भारी कमी न होने दें।",
        foodEn = "Usually taken in the morning to avoid nighttime urination. Follow doctor guidance on potassium-rich foods.",
        foodHi = "रात में नींद खराब न हो इसके लिए आमतौर पर सुबह की खुराक लें।"
    ),
    CARDIO_LIPID_ANTIPLATELET(
        categoryEn = "Cardiovascular Drugs -> Lipids & Antiplatelets",
        categoryHi = "हृदय रोग की दवाएं -> कोलेस्ट्रॉल व खून पतला करने वाली",
        mechanismEn = "Inhibits hepatic HMG-CoA reductase cholesterol synthesis or blocks platelet aggregation/coagulation cascades to prevent atherothrombosis.",
        mechanismHi = "यह खून में खराब कोलेस्ट्रॉल या प्लेटलेट्स के थक्के बनने को रोककर हार्ट अटैक व स्ट्रोक से बचाता है।",
        sideEffectsEn = "Mild muscle ache (statins), easy bruising/minor bleeding (antiplatelets/anticoagulants), mild dyspepsia.",
        sideEffectsHi = "मांसपेशियों में हल्का दर्द (स्टैटिन्स), हल्की चोट पर नीला निशान या मसूड़ों से खून (खून पतला करने वाली)।",
        warningsEn = "Report unexplained severe muscle pain or unusual dark stools/bleeding immediately. Never stop post-stent antiplatelets without cardiologist advice.",
        warningsHi = "असामान्य रक्तस्राव या तेज मांसपेशी दर्द होने पर तुरंत डॉक्टर को दिखाएं। स्टेंट के बाद बिना पूछे बंद न करें।",
        foodEn = "Maintain heart-healthy low-fat diet; avoid grapefruit juice with simvastatin/atorvastatin and maintain steady Vitamin K with warfarin.",
        foodHi = "कम वसा वाला स्वस्थ आहार लें; अंगूर के जूस और अधिक शराब से परहेज करें।"
    ),
    DIABETES_ENDOCRINE(
        categoryEn = "Endocrine & Metabolic -> Antidiabetics & Hormones",
        categoryHi = "हार्मोन एवं मेटाबॉलिक -> डायबिटीज व हार्मोन दवाएं",
        mechanismEn = "Enhances insulin sensitivity, stimulates glucose-dependent insulin release, slows carbohydrate breakdown, or restores physiological endocrine balance.",
        mechanismHi = "यह शरीर में इंसुलिन की कार्यक्षमता बढ़ाकर या शुगर अवशोषण को नियंत्रित कर ब्लड शुगर व हार्मोन स्तर संतुलित करता है।",
        sideEffectsEn = "Mild GI bloating, hypoglycemia (sweating, trembling if meals delayed), headache, mild weight change.",
        sideEffectsHi = "पेट फूलना, भोजन में देरी होने पर शुगर कम होना (पसीना, कंपकंपी), हल्का सिरदर्द।",
        warningsEn = "Always carry fast-acting sugar/glucose for hypoglycemia emergencies. Monitor HbA1c, fasting glucose, and renal function periodically.",
        warningsHi = "शुगर अचानक कम होने के लक्षण दिखें तो तुरंत मीठा या ग्लूकोज लें। नियमित शुगर जांच कराते रहें।",
        foodEn = "Coordinate strictly with meal timings as prescribed; avoid skipping meals or excessive alcohol.",
        foodHi = "दवा को हमेशा निर्धारित भोजन समय के अनुसार लें; खाली पेट रहने या शराब से बचें।"
    ),
    RESPIRATORY_ALLERGY(
        categoryEn = "Respiratory & Allergy -> Antihistamines & Bronchodilators",
        categoryHi = "श्वसन एवं एलर्जी -> अस्थमा, खांसी व एलर्जी दवाएं",
        mechanismEn = "Blocks H1 histamine receptors, inhibits leukotriene pathways, or relaxes bronchial smooth muscle via beta-2/muscarinic modulation.",
        mechanismHi = "यह एलर्जी के हिस्टामाइन रसायन को रोकता है या फेफड़ों की सिकुड़ी सांस नलियों को खोलकर सांस लेना आसान बनाता है।",
        sideEffectsEn = "Mild drowsiness (1st-gen antihistamines), dry mouth, throat irritation, mild tremor or palpitations (bronchodilators).",
        sideEffectsHi = "हल्की सुस्ती, मुंह सूखना, गले में खराश या इनहेलर के बाद हल्की धड़कन तेज होना।",
        warningsEn = "Rinse mouth after steroid inhalers to prevent oral thrush. Caution while driving with sedating antihistamines.",
        warningsHi = "स्टेरॉयड इनहेलर के बाद सादे पानी से कुल्ला जरूर करें। नींद लाने वाली एलर्जी दवा के बाद गाड़ी न चलाएं।",
        foodEn = "Take tablets with water; avoid alcohol and sedatives which increase drowsiness.",
        foodHi = "सादे पानी के साथ लें; शराब के सेवन से सुस्ती बढ़ सकती है।"
    ),
    GASTRO_ACID_MOTILITY(
        categoryEn = "Gastrointestinal -> Acid Reducers, Antiemetics & GI",
        categoryHi = "पाचन तंत्र -> गैस, एसिडिटी, उल्टी व पेट की दवाएं",
        mechanismEn = "Inhibits gastric H+/K+ ATPase proton pumps, blocks H2/5-HT3/D2 receptors, or improves gut motility and mucosal protection.",
        mechanismHi = "यह पेट में बनने वाले अतिरिक्त तेजाब (Acid) को रोकता है, उल्टी केंद्र को शांत करता है और पाचन गति सुधारता है।",
        sideEffectsEn = "Mild headache, bloating, constipation or loose stools, dry mouth.",
        sideEffectsHi = "हल्का सिरदर्द, पेट में हल्का भारीपन, कब्ज या दस्त, मुंह सूखना।",
        warningsEn = "Long-term daily PPI use may reduce vitamin B12 or magnesium; use lowest effective duration and investigate persistent alarm symptoms.",
        warningsHi = "एसिडिटी की दवा लंबे समय तक लगातार बिना जांच न लें; निगलने में कठिनाई या खून की उल्टी पर तुरंत डॉक्टर से मिलें।",
        foodEn = "PPIs work best 30-45 minutes before breakfast; avoid spicy, fried, carbonated, and late-night heavy meals.",
        foodHi = "गैस के कैप्सूल सुबह खाली पेट नाश्ते से 30 मिनट पहले लें। मिर्च-मसाले व तले भोजन से बचें।"
    ),
    CNS_PSYCH_NEURO(
        categoryEn = "Central Nervous System -> Neurology & Psychiatry",
        categoryHi = "केंद्रीय तंत्रिका तंत्र -> दिमागी, नींद व मिर्गी दवाएं",
        mechanismEn = "Modulates GABAergic, serotonergic, dopaminergic, or voltage-gated sodium/calcium channels to stabilize neuronal firing and mood.",
        mechanismHi = "यह मस्तिष्क के न्यूरोट्रांसमीटर और नसों के विद्युत संकेतों को संतुलित कर चिंता, डिप्रेशन, चक्कर या दौरे रोकता है।",
        sideEffectsEn = "Somnolence, dizziness, dry mouth, mild weight/appetite shifts, fatigue.",
        sideEffectsHi = "नींद आना, चक्कर, मुंह सूखना, वजन या भूख में हल्का बदलाव, सुस्ती।",
        warningsEn = "Never discontinue antiepileptics, SSRIs, or benzodiazepines abruptly; taper under specialist supervision. Avoid driving if sedated.",
        warningsHi = "मिर्गी, चिंता या नींद की दवाओं को अचानक बंद न करें; डॉक्टर की सलाह से धीरे-धीरे कम करें।",
        foodEn = "Strictly avoid alcohol and unprescribed sedatives; maintain regular sleep and hydration.",
        foodHi = "शराब का सेवन सख्त मना है; नियमित समय पर दवा और पूरी नींद लें।"
    ),
    DERMA_OPHTHALMIC(
        categoryEn = "Dermatology, ENT & Ophthalmology -> Topical & Drops",
        categoryHi = "त्वचा, आंख, कान व नाक -> क्रीम, जेल व ड्रॉप्स",
        mechanismEn = "Delivers targeted anti-inflammatory, antimicrobial, decongestant, or intraocular pressure-lowering action directly at affected tissues.",
        mechanismHi = "यह सीधे प्रभावित त्वचा, आंख, नाक या कान पर काम कर संक्रमण, सूजन, लालिमा या दबाव को तुरंत कम करता है।",
        sideEffectsEn = "Transient local stinging, mild redness, dryness, or temporary blurred vision (eye drops/ointments).",
        sideEffectsHi = "लगाने या डालने पर कुछ सेकंड हल्की जलन, लालिमा या आंखों में क्षणिक धुंधलापन।",
        warningsEn = "For external/ophthalmic/nasal use only. Do not touch dropper tip to eye or skin. Do not use steroid drops/creams long-term without evaluation.",
        warningsHi = "केवल बाहरी/निर्धारित अंग के उपयोग के लिए। ड्रॉपर की नोक को आंख या हाथ से न छुएं।",
        foodEn = "Localized topical/ocular/nasal application; no systemic food restrictions apply.",
        foodHi = "बाहरी उपयोग की दवा है; खान-पान का कोई सीधा परहेज नहीं है।"
    ),
    VITAMIN_SUPPLEMENT(
        categoryEn = "Nutrition & Hematology -> Vitamins, Iron & Minerals",
        categoryHi = "पोषण एवं रक्त -> विटामिन, आयरन, कैल्शियम व सप्लीमेंट",
        mechanismEn = "Replenishes essential micronutrients, coenzymes, hemoglobin precursors, and bone minerals required for hematopoiesis, nerve health, and immunity.",
        mechanismHi = "यह शरीर में खून, हड्डियों, नसों और रोग प्रतिरोधक क्षमता के लिए जरूरी विटामिन व खनिजों की कमी पूरी करता है।",
        sideEffectsEn = "Mild metallic taste, dark green/black stools (iron - harmless), mild constipation or nausea.",
        sideEffectsHi = "पेट में हल्का भारीपन, आयरन से काले रंग का मल (सामान्य), हल्की कब्ज।",
        warningsEn = "Do not exceed recommended daily doses of fat-soluble vitamins (A, D, E, K). Keep iron tablets strictly out of reach of children.",
        warningsHi = "निर्धारित खुराक से अधिक न लें। आयरन की गोलियां बच्चों की पहुंच से दूर रखें।",
        foodEn = "Take fat-soluble vitamins/calcium after meals; take iron with Vitamin C (lemon/orange) and separate from tea/coffee/milk by 2 hours.",
        foodHi = "कैल्शियम व विटामिन खाने के बाद लें; आयरन की गोली चाय, कॉफी या दूध से 2 घंटे अलग लें।"
    ),
    UROLOGY_GYNEC(
        categoryEn = "Urology & Gynecology -> Prostate, Bladder & Women's Health",
        categoryHi = "मूत्र एवं स्त्री रोग -> प्रोस्टेट, यूरीन व महिला स्वास्थ्य",
        mechanismEn = "Relaxes prostatic/ureteral smooth muscle (alpha-1 blockers), inhibits 5-alpha reductase, modulates bladder muscarinic tone, or regulates reproductive hormones.",
        mechanismHi = "यह प्रोस्टेट व मूत्राशय की मांसपेशियों को आराम देकर पेशाब आसान बनाता है या स्त्री हार्मोन संतुलित करता है।",
        sideEffectsEn = "Dizziness on standing, mild headache, dry mouth, nausea, or breast tenderness (hormonal).",
        sideEffectsHi = "चक्कर आना, सिरदर्द, मुंह सूखना, हल्की मतली।",
        warningsEn = "Stand up slowly to avoid postural dizziness (alpha blockers). Rule out pregnancy and hormone-sensitive tumors before hormonal regimens.",
        warningsHi = "अल्फा-ब्लॉकर लेने के बाद बिस्तर से धीरे उठें। हार्मोनल दवाएं डॉक्टर की सलाह से ही शुरू करें।",
        foodEn = "Take consistently after the same meal daily for alpha blockers; stay well hydrated for urinary tract health.",
        foodHi = "अल्फा-ब्लॉकर हमेशा रात के खाने के बाद लें और दिन भर पर्याप्त पानी पिएं।"
    )
}

internal fun drug(
    letter: String,
    name: String,
    generic: String,
    cls: ClinicalClass,
    forms: List<String>,
    usesEn: String,
    usesHi: String,
    timingEn: String,
    timingHi: String,
    warnEn: String? = null,
    warnHi: String? = null,
    foodEn: String? = null,
    foodHi: String? = null
): MedicineData = MedicineData(
    name = name,
    generic = generic,
    category_en = cls.categoryEn,
    category_hi = cls.categoryHi,
    letter = letter.uppercase(),
    dosageForms = forms,
    en = MedicineInfo(
        uses = usesEn,
        mechanism = cls.mechanismEn,
        sideEffects = cls.sideEffectsEn,
        timing = timingEn,
        warnings = warnEn ?: cls.warningsEn,
        foodInteraction = foodEn ?: cls.foodEn
    ),
    hi = MedicineInfo(
        uses = usesHi,
        mechanism = cls.mechanismHi,
        sideEffects = cls.sideEffectsHi,
        timing = timingHi,
        warnings = warnHi ?: cls.warningsHi,
        foodInteraction = foodHi ?: cls.foodHi
    )
)
