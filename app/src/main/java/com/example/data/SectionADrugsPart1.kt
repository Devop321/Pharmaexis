package com.example.data

object SectionADrugsPart1 {
    val drugs = listOf(
        // 1. Amlodipine
        MedicineData(
            name = "Amlodipine (एम्लोडिपाइन)",
            generic = "Calcium Channel Blocker (CCB) - Dihydropyridine",
            category_en = "Cardiovascular Drugs -> Antihypertensives",
            category_hi = "हृदय रोग की दवाएं -> एंटीहाइपरटेंसिव",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Hypertension (high blood pressure) and chronic stable angina pectoris (chest pain).",
                mechanism = "Inhibits transmembrane influx of calcium ions into cardiac muscle and vascular smooth muscle cells, causing peripheral arterial vasodilation.",
                sideEffects = "Peripheral ankle edema (swelling), flushing, dizziness, palpitations, fatigue.",
                timing = "Take once daily, with or without food. Best taken at the same time every morning or evening.",
                warnings = "Contraindicated in severe hypotension and cardiogenic shock. Use caution in hepatic impairment.",
                foodInteraction = "Avoid grapefruit and grapefruit juice as it increases blood levels and risk of low BP."
            ),
            hi = MedicineInfo(
                uses = "उच्च रक्तचाप (High BP) और छाती में दर्द (एंजाइना) के उपचार में प्राथमिक दवा।",
                mechanism = "यह रक्त वाहिकाओं की मांसपेशियों में कैल्शियम के प्रवेश को रोककर धमनियों को फैलाता है जिससे रक्तचाप कम होता है।",
                sideEffects = "टखनों में सूजन (एडिमा), चेहरा लाल पड़ना, चक्कर, धड़कन तेज होना, थकान।",
                timing = "दिन में एक बार, खाने के साथ या बिना लें। प्रतिदिन एक ही निश्चित समय पर लेना उचित है।",
                warnings = "गंभीर निम्न रक्तचाप (लो बीपी) और कार्डियोजेनिक शॉक में इसका सेवन न करें।",
                foodInteraction = "अंगूर या मौसमी का जूस न लें, यह खून में दवा की सांद्रता बढ़ाकर बीपी खतरनाक रूप से घटा सकता है।"
            )
        ),
        // 2. Atenolol
        MedicineData(
            name = "Atenolol (एटेनोलोल)",
            generic = "Cardioselective Beta-1 Adrenergic Receptor Blocker",
            category_en = "Cardiovascular Drugs -> Beta-Blockers",
            category_hi = "हृदय रोग की दवाएं -> बीटा ब्लॉकर्स",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Management of hypertension, long-term angina pectoris, and post-myocardial infarction.",
                mechanism = "Selectively antagonizes Beta-1 adrenergic receptors in cardiac tissue, reducing heart rate, cardiac contractility, and renin secretion.",
                sideEffects = "Bradycardia (slow pulse), fatigue, cold hands and feet, hypotension, insomnia.",
                timing = "Take once daily in the morning with a glass of water, with or without meals.",
                warnings = "Never discontinue abruptly; doing so can cause rebound tachycardia, angina, or acute myocardial infarction.",
                foodInteraction = "Do not take concurrently with high amounts of orange or apple juice as they reduce absorption."
            ),
            hi = MedicineInfo(
                uses = "हाई बीपी, लंबे समय से छाती का दर्द (एंजाइना) और दिल का दौरा पड़ने के बाद बचाव के लिए।",
                mechanism = "यह दिल में मौजूद बीटा-1 रिसेप्टर्स को ब्लॉक कर दिल की गति और भार को कम करता है।",
                sideEffects = "नाड़ी धीमी होना (Bradycardia), अत्यधिक थकान, हाथ-पैर ठंडे रहना, नींद न आना।",
                timing = "सुबह नाश्ते के साथ या बाद में पानी के साथ दिन में एक बार लें।",
                warnings = "इस दवा को अचानक कभी बंद न करें; इससे दिल की धड़कन खतरनाक रूप से बढ़ सकती है।",
                foodInteraction = "संतरे या सेब के जूस के साथ तुरंत न लें, 2 घंटे का अंतर रखें।"
            )
        ),
        // 3. Amoxicillin
        MedicineData(
            name = "Amoxicillin (अमोक्सिसिलिन)",
            generic = "Aminopenicillin -> Beta-Lactam Antibiotic",
            category_en = "Anti-Infective Agents -> Antibiotics",
            category_hi = "संक्रमण रोधी दवाएं -> एंटीबायोटिक्स",
            letter = "A",
            dosageForms = listOf("Capsule", "Tablet", "Syrup"),
            en = MedicineInfo(
                uses = "Bacterial infections of the respiratory tract, ear-nose-throat (ENT), urinary tract, and H. pylori eradication.",
                mechanism = "Binds to bacterial penicillin-binding proteins (PBPs), inhibiting peptidoglycan synthesis in the bacterial cell wall and causing lysis.",
                sideEffects = "Diarrhea, nausea, vomiting, skin rashes, oral fungal thrush.",
                timing = "Take every 8 or 12 hours evenly spaced. Can be taken with meals to minimize gastrointestinal discomfort.",
                warnings = "Contraindicated in patients with known penicillin or beta-lactam hypersensitivity/allergy.",
                foodInteraction = "Can be taken with food. Drink plenty of water throughout the day to avoid crystalluria."
            ),
            hi = MedicineInfo(
                uses = "गले, कान, फेफड़ों, यूरिनरी ट्रैक्ट और त्वचा के जीवाणु संक्रमण (बैक्टीरियल इन्फेक्शन) में उपयोगी।",
                mechanism = "यह बैक्टीरिया की बाहरी रक्षा दीवार को तोड़कर उन्हें पूरी तरह नष्ट कर देता है।",
                sideEffects = "दस्त, पेट में मरोड़, मतली, उल्टी, त्वचा पर लाल दाने।",
                timing = "डॉक्टर की सलाह अनुसार हर 8 या 12 घंटे में बराबर अंतराल पर भोजन के साथ लें।",
                warnings = "यदि आपको पेनिसिलिन से एलर्जी है, तो इस दवा का सेवन भूलकर भी न करें।",
                foodInteraction = "भोजन के साथ ले सकते हैं। दिनभर पर्याप्त मात्रा में पानी पिएं।"
            )
        ),
        // 4. Azithromycin
        MedicineData(
            name = "Azithromycin (एज़िथ्रोमाइसिन)",
            generic = "Macrolide Antibiotic (Azalide)",
            category_en = "Anti-Infective Agents -> Macrolides",
            category_hi = "संक्रमण रोधी दवाएं -> मैक्रोलाइड्स",
            letter = "A",
            dosageForms = listOf("Tablet", "Syrup", "Injection"),
            en = MedicineInfo(
                uses = "Community-acquired pneumonia, acute bacterial sinusitis, tonsillitis, bronchitis, and chlamydia.",
                mechanism = "Binds reversibly to the 50S ribosomal subunit of susceptible microorganisms, inhibiting RNA-dependent protein synthesis.",
                sideEffects = "Abdominal cramping, nausea, loose stools, headache, QT prolongation (rare).",
                timing = "Take once daily. Plain tablets or suspensions are best taken 1 hour before or 2 hours after meals with water.",
                warnings = "Caution in patients with cardiac arrhythmia or known QT prolongation risk.",
                foodInteraction = "Avoid antacids containing aluminum or magnesium at the same time; separate by at least 2 hours."
            ),
            hi = MedicineInfo(
                uses = "गले के टॉन्सिल, ब्रोंकाइटिस, फेफड़ों के इन्फेक्शन और साइनस संक्रमण को तेजी से ठीक करने में।",
                mechanism = "यह बैक्टीरिया में आवश्यक प्रोटीन बनाने की प्रक्रिया को रोककर उनके विकास को खत्म करता है।",
                sideEffects = "पेट में दर्द, दस्त, जी मिचलाना, सिरदर्द।",
                timing = "दिन में एक बार, खाने से 1 घंटा पहले या भोजन के 2 घंटे बाद पानी के साथ लें।",
                warnings = "हृदय के मरीजों और दिल की धड़कन में असंतुलन (QT prolongation) वाले सावधानी बरतें।",
                foodInteraction = "एंटासिड (गैस की दवा) के साथ तुरंत न लें, कम से कम 2 घंटे का अंतर रखें।"
            )
        ),
        // 5. Aspirin (Acetylsalicylic Acid)
        MedicineData(
            name = "Aspirin (एस्पिरिन)",
            generic = "Non-Steroidal Anti-Inflammatory Drug (NSAID) & Antiplatelet",
            category_en = "Analgesics & Antiplatelet Agents",
            category_hi = "दर्द निवारक एवं खून पतला करने वाली दवा",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Cardioprotection (prevention of heart attack, ischemic stroke) and acute pain/fever relief.",
                mechanism = "Irreversibly inhibits cyclooxygenase-1 (COX-1), blocking thromboxane A2 synthesis and suppressing platelet aggregation.",
                sideEffects = "Gastric ulceration, GI bleeding, heartburn, nausea, prolonged bleeding time.",
                timing = "Take low-dose (75-150 mg) daily with a full meal or glass of milk to protect stomach lining.",
                warnings = "Never administer to children or adolescents with viral infections due to risk of fatal Reye's syndrome.",
                foodInteraction = "Avoid alcohol consumption; alcohol combined with aspirin drastically increases stomach bleeding risk."
            ),
            hi = MedicineInfo(
                uses = "खून के थक्के जमने से रोकने, हार्ट अटैक और स्ट्रोक से बचाव तथा हल्के दर्द-बुखार में।",
                mechanism = "यह प्लेटलेट्स को आपस में चिपकने से रोककर रक्त के थक्के नहीं बनने देता है।",
                sideEffects = "पेट में जलन, अल्सर, खून बहने की प्रवृत्ति बढ़ना, पेट दर्द।",
                timing = "हमेशा भोजन के तुरंत बाद या दूध के साथ लें, खाली पेट कभी न लें।",
                warnings = "वायरल बुखार में बच्चों को कभी न दें, इससे जानलेवा रेये सिंड्रोम हो सकता है।",
                foodInteraction = "इसके साथ शराब का सेवन न करें, पेट में गंभीर ब्लीडिंग का खतरा रहता है।"
            )
        ),
        // 6. Atorvastatin
        MedicineData(
            name = "Atorvastatin (एटोरवास्टेटिन)",
            generic = "HMG-CoA Reductase Inhibitor (Statin)",
            category_en = "Lipid-Lowering Drugs -> Statins",
            category_hi = "कोलेस्ट्रॉल कम करने वाली दवाएं -> स्टेटिन्स",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Hypercholesterolemia, lowering LDL and triglycerides, and reducing cardiovascular event risk.",
                mechanism = "Selectively and competitively inhibits HMG-CoA reductase, the rate-limiting enzyme that converts HMG-CoA to mevalonate in cholesterol biosynthesis.",
                sideEffects = "Myalgia (muscle aches), elevated liver transaminases, digestive upset, arthralgia.",
                timing = "Take once daily, preferably at bedtime or evening, with or without food.",
                warnings = "Contraindicated in active liver disease and pregnancy (Category X). Report unexplained muscle pain promptly.",
                foodInteraction = "Avoid large quantities of grapefruit juice (more than 1 liter daily) as it impairs statin metabolism."
            ),
            hi = MedicineInfo(
                uses = "खून में खराब कोलेस्ट्रॉल (LDL) और ट्राइग्लिसराइड्स घटाने तथा नसों को स्वस्थ रखने के लिए।",
                mechanism = "यह लिवर में कोलेस्ट्रॉल बनाने वाले मुख्य एंजाइम को रोककर रक्त में कोलेस्ट्रॉल की मात्रा कम करता है।",
                sideEffects = "मांसपेशियों में दर्द (Myalgia), लिवर एंजाइम बढ़ना, पाचन में परेशानी।",
                timing = "रोजाना रात को सोने से पहले खाने के साथ या बाद में एक निश्चित समय पर लें।",
                warnings = "लिवर की गंभीर बीमारी और गर्भावस्था में इसका सेवन सख्त वर्जित है।",
                foodInteraction = "अंगूर या चकोतरे के रस से बचें, यह मांसपेशियों के नुकसान का खतरा बढ़ा सकता है।"
            )
        ),
        // 7. Alprazolam
        MedicineData(
            name = "Alprazolam (अल्प्राजोलम)",
            generic = "Benzodiazepine (Short-to-Intermediate Acting)",
            category_en = "Central Nervous System -> Anxiolytics",
            category_hi = "केंद्रीय तंत्रिका तंत्र -> चिंता निवारक",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Short-term management of generalized anxiety disorder (GAD) and panic disorders with or without agoraphobia.",
                mechanism = "Potentiates GABAergic neurotransmission by binding to the allosteric benzodiazepine site on GABA-A receptors.",
                sideEffects = "Drowsiness, ataxia, impaired coordination, memory impairment, physical dependence.",
                timing = "Take strictly as prescribed, usually 1 to 3 times daily. Do not chew extended-release formulations.",
                warnings = "High risk of dependence and withdrawal syndrome. Avoid abrupt cessation. Controlled substance.",
                foodInteraction = "Strictly avoid alcohol; combination causes severe respiratory depression and dangerous sedation."
            ),
            hi = MedicineInfo(
                uses = "गंभीर चिंता (Anxiety), घबराहट और पैनिक डिसऑर्डर के अल्पकालिक इलाज के लिए।",
                mechanism = "यह मस्तिष्क में GABA रसायन के असर को बढ़ाकर दिमाग की अति-सक्रिय नसों को शांत करता है।",
                sideEffects = "अत्यधिक नींद आना, सुस्ती, संतुलन बिगड़ना, याददाश्त कमजोर महसूस होना।",
                timing = "डॉक्टर द्वारा निर्धारित मात्रा में ही लें। इसे अपनी मर्जी से घटाएं या बढ़ाएं नहीं।",
                warnings = "इसकी लत लग सकती है। दवा को कभी अचानक बंद न करें, वरना घबराहट बढ़ सकती है।",
                foodInteraction = "शराब का सेवन पूरी तरह वर्जित है; दोनों मिलकर सांस की गंभीर समस्या पैदा कर सकते हैं।"
            )
        ),
        // 8. Amitriptyline
        MedicineData(
            name = "Amitriptyline (एमिट्रिप्टिलाइन)",
            generic = "Tricyclic Antidepressant (TCA)",
            category_en = "Psychiatric Drugs -> Tricyclic Antidepressants",
            category_hi = "मनोचिकित्सा दवाएं -> ट्राईसाइक्लिक एंटीडिप्रेसेंट्स",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Major depressive disorder, neuropathic pain, migraine prophylaxis, and fibromyalgia.",
                mechanism = "Inhibits reuptake of norepinephrine and serotonin into presynaptic terminals, augmenting monoaminergic activity in the CNS.",
                sideEffects = "Dry mouth, blurred vision, constipation, urinary retention, weight gain, orthostatic hypotension.",
                timing = "Take once daily at bedtime due to significant sedative properties.",
                warnings = "Contraindicated during acute recovery phase after myocardial infarction and with MAO inhibitors.",
                foodInteraction = "Avoid alcohol and sedative beverages as they magnify central nervous system depression."
            ),
            hi = MedicineInfo(
                uses = "गंभीर डिप्रेशन, नसों का पुराना दर्द (न्यूरोपैथिक पेन) और माइग्रेन के दौरे रोकने में।",
                mechanism = "यह मस्तिष्क में सेरोटोनिन और नोरेपिनेफ्रिन रसायनों का संतुलन बहाल करके मूड और दर्द को ठीक करता है।",
                sideEffects = "मुंह सूखना, धुंधला दिखना, कब्ज, पेशाब में रुकावट, वजन बढ़ना।",
                timing = "नींद आने के प्रभाव के कारण इसे हमेशा रात को सोने से पहले लेना चाहिए।",
                warnings = "हाल ही में हार्ट अटैक आने पर या MAO इन्हिबिटर दवाओं के साथ न लें।",
                foodInteraction = "शराब या नशीले पदार्थों से बचें क्योंकि इससे गहरा बेहोशी जैसा असर हो सकता है।"
            )
        ),
        // 9. Albendazole
        MedicineData(
            name = "Albendazole (अल्बेंडाजोल)",
            generic = "Broad-Spectrum Benzimidazole Anthelmintic",
            category_en = "Anti-Parasitic Drugs -> Anthelmintics",
            category_hi = "परजीवी रोधी दवाएं -> पेट के कीड़े की दवा",
            letter = "A",
            dosageForms = listOf("Tablet", "Syrup"),
            en = MedicineInfo(
                uses = "Intestinal roundworm, hookworm, whipworm, tapeworm infections, and systemic neurocysticercosis.",
                mechanism = "Causes degenerative alterations in tegument and intestinal cells of the helminth by binding to beta-tubulin, inhibiting microtubule assembly.",
                sideEffects = "Transient abdominal pain, diarrhea, elevated hepatic enzymes, headache.",
                timing = "Chew the tablet completely before swallowing. Take with a fatty meal to maximize systemic absorption for tissue parasites.",
                warnings = "Avoid during the first trimester of pregnancy (teratogenic in animals). Verify pregnancy status before dosing.",
                foodInteraction = "A fatty meal (e.g. milk, butter) dramatically increases bioavailability (up to 5-fold) for tissue infections."
            ),
            hi = MedicineInfo(
                uses = "पेट और आंतों के कीड़े (कृमि), हुकवर्म, राउंडवर्म और न्यूरोसिस्टीसर्कोसिस के इलाज में।",
                mechanism = "यह कीड़ों की कोशिकाओं में ट्यूबुलिन प्रोटीन को ब्लॉक कर उन्हें भोजन सोखने से रोकता है जिससे कीड़े मर जाते हैं।",
                sideEffects = "हल्का पेट दर्द, दस्त, सिरदर्द, कभी-कभी लिवर एंजाइम बढ़ना।",
                timing = "टैबलेट को अच्छी तरह चबाकर खाएं। ऊतकों के कीड़ों के लिए वसायुक्त भोजन (दूध या घी) के साथ लें।",
                warnings = "गर्भावस्था के शुरुआती 3 महीनों में इसका सेवन कदापि न करें।",
                foodInteraction = "घी, मक्खन या मलाईदार दूध के साथ लेने से दवा का अवशोषण 5 गुना तक बेहतर होता है।"
            )
        ),
        // 10. Aceclofenac
        MedicineData(
            name = "Aceclofenac (एसेक्लोफेनाक)",
            generic = "NSAID -> Phenylacetic Acid Derivative",
            category_en = "Musculoskeletal Drugs -> Anti-Inflammatory",
            category_hi = "मांसपेशी और हड्डी रोग -> दर्द निवारक",
            letter = "A",
            dosageForms = listOf("Tablet", "Gel"),
            en = MedicineInfo(
                uses = "Symptomatic relief of pain and inflammation in osteoarthritis, rheumatoid arthritis, and ankylosing spondylitis.",
                mechanism = "Potent inhibitor of cyclooxygenase enzyme (COX-2 preference), suppressing synthesis of pro-inflammatory prostaglandins.",
                sideEffects = "Dyspepsia, epigastric distress, nausea, dizziness, flatulence.",
                timing = "Take orally after meals with plenty of fluid. Do not crush controlled-release tablets.",
                warnings = "Contraindicated in active peptic ulcer, severe renal failure, and third trimester of pregnancy.",
                foodInteraction = "Always take after food. Avoid chronic alcohol consumption to safeguard gastric mucosa."
            ),
            hi = MedicineInfo(
                uses = "गठिया (आर्थराइटिस), जोड़ों की सूजन, कमर दर्द और मांसपेशियों के तीव्र दर्द में।",
                mechanism = "यह शरीर में दर्द और सूजन पैदा करने वाले प्रोस्टाग्लैंडीन रसायन को बनने से रोकता है।",
                sideEffects = "पेट में गैस, एसिडिटी, अपच, मतली, चक्कर आना।",
                timing = "हमेशा खाना खाने के तुरंत बाद भरपूर पानी के साथ लें।",
                warnings = "पेट में अल्सर, किडनी की गंभीर समस्या और गर्भावस्था के अंतिम दिनों में न लें।",
                foodInteraction = "खाली पेट कभी न लें। पेट की परत को सुरक्षित रखने के लिए शराब से बचें।"
            )
        ),
        // 11. Ampicillin
        MedicineData(
            name = "Ampicillin (एम्पीसिलीन)",
            generic = "Aminopenicillin Antibiotic",
            category_en = "Anti-Infective Agents -> Penicillins",
            category_hi = "संक्रमण रोधी दवाएं -> पेनिसिलिन",
            letter = "A",
            dosageForms = listOf("Capsule", "Injection"),
            en = MedicineInfo(
                uses = "Listeria meningitis, typhoid fever, enterococcal endocarditis, and genitourinary infections.",
                mechanism = "Binds to penicillin-binding proteins inside bacterial cell walls, inhibiting transpeptidation and inducing autolysis.",
                sideEffects = "Maculopapular rash, diarrhea, hypersensitivity reactions, nausea.",
                timing = "Oral form must be taken on an empty stomach with a full glass of water, 1 hour before or 2 hours after food.",
                warnings = "Risk of non-allergic ampicillin rash in patients with infectious mononucleosis (Epstein-Barr virus).",
                foodInteraction = "Food drastically reduces absorption; take strictly 1 hour before or 2 hours after meals."
            ),
            hi = MedicineInfo(
                uses = "मेनिनजाइटिस (दिमागी बुखार), टाइफाइड, यूरिन इन्फेक्शन और गंभीर बैक्टीरियल रोगों में।",
                mechanism = "यह बैक्टीरिया की सेल वाल के निर्माण को बाधित कर उन्हें नष्ट करता है।",
                sideEffects = "त्वचा पर लाल चकत्ते, दस्त, एलर्जी, मतली।",
                timing = "खाली पेट लें, यानी भोजन से 1 घंटा पहले या भोजन के 2 घंटे बाद एक गिलास पानी के साथ।",
                warnings = "यदि पेनिसिलिन से एलर्जी हो तो न लें। मोनोन्यूक्लिओसिस वाले मरीजों में चकत्ते पड़ सकते हैं।",
                foodInteraction = "भोजन के साथ लेने पर इसका असर कम हो जाता है, इसलिए हमेशा खाली पेट लें।"
            )
        ),
        // 12. Allopurinol
        MedicineData(
            name = "Allopurinol (एलोप्यूरिनॉल)",
            generic = "Xanthine Oxidase Inhibitor",
            category_en = "Metabolic Drugs -> Antigout Agents",
            category_hi = "मेटाबॉलिक दवाएं -> गठिया एवं यूरिक एसिड रोधी",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Chronic gout, hyperuricemia, and prevention of uric acid nephropathy during tumor chemotherapy.",
                mechanism = "Competitive inhibitor of xanthine oxidase, blocking conversion of hypoxanthine and xanthine to uric acid.",
                sideEffects = "Skin rash, pruritus, GI irritation, elevation of liver enzymes, hypersensitivity syndrome.",
                timing = "Take once daily immediately following a meal with plenty of water (at least 2 liters per day).",
                warnings = "Discontinue immediately at first appearance of skin rash (risk of Stevens-Johnson syndrome). Do not initiate during acute gout flare.",
                foodInteraction = "Maintain high fluid intake (2-3 liters daily) to prevent precipitation of urate stones in urine."
            ),
            hi = MedicineInfo(
                uses = "खून में यूरिक एसिड घटाने, पुराने गाउट (गठिया) और कीमोथेरेपी के दौरान किडनी सुरक्षा के लिए।",
                mechanism = "यह ज़ैंथिन ऑक्सीडेज एंजाइम को रोककर शरीर में यूरिक एसिड का निर्माण कम करता है।",
                sideEffects = "त्वचा पर दाने या खुजली, पेट खराब, लिवर एंजाइम बढ़ना।",
                timing = "भोजन के तुरंत बाद भरपूर पानी के साथ लें। दिनभर में कम से कम 2 से 3 लीटर पानी पिएं।",
                warnings = "यदि त्वचा पर कोई दाना या एलर्जी दिखे तो तुरंत बंद करें। तीव्र गाउट दर्द के दौरान शुरू न करें।",
                foodInteraction = "प्यूरीन युक्त भोजन (जैसे रेड मीट, समुद्री भोजन) और शराब से परहेज करें।"
            )
        ),
        // 13. Acyclovir
        MedicineData(
            name = "Acyclovir (एसाइक्लोविर)",
            generic = "Guanosine Analogue -> Antiviral Agent",
            category_en = "Anti-Infective Agents -> Antivirals",
            category_hi = "संक्रमण रोधी दवाएं -> एंटीवायरल",
            letter = "A",
            dosageForms = listOf("Tablet", "Ointment", "Injection"),
            en = MedicineInfo(
                uses = "Herpes simplex virus (HSV-1, HSV-2), Herpes zoster (shingles), and Varicella zoster (chickenpox).",
                mechanism = "Selectively phosphorylated by viral thymidine kinase into acyclovir triphosphate, which selectively inhibits viral DNA polymerase and terminates chain elongation.",
                sideEffects = "Nausea, vomiting, headache, dizziness, nephrotoxicity (with rapid IV administration).",
                timing = "Take orally 4 to 5 times daily at evenly spaced intervals with plenty of fluids.",
                warnings = "Ensure adequate hydration to prevent crystallization of acyclovir in renal tubules.",
                foodInteraction = "Can be taken with or without food; maintaining hydration with 2 liters of water daily is crucial."
            ),
            hi = MedicineInfo(
                uses = "हर्पीस संक्रमण, दाद (Shingles) और चिकनपॉक्स (चेचक) के वायरस को रोकने में।",
                mechanism = "यह वायरस के डीएनए को बनने से रोककर उसकी संख्या बढ़ने की प्रक्रिया को खत्म करता है।",
                sideEffects = "मतली, उल्टी, सिरदर्द, चक्कर, अधिक मात्रा में किडनी पर प्रभाव।",
                timing = "दिन में 4 से 5 बार डॉक्टर के बताए अनुसार निश्चित अंतराल पर भरपूर पानी के साथ लें।",
                warnings = "किडनी को सुरक्षित रखने के लिए दवा के दौरान पर्याप्त पानी पीना अनिवार्य है।",
                foodInteraction = "खाने के साथ या बिना ले सकते हैं; दिनभर में 2 से 3 लीटर पानी अवश्य पिएं।"
            )
        ),
        // 14. Ambroxol
        MedicineData(
            name = "Ambroxol (एम्ब्रोक्सोल)",
            generic = "Mucolytic & Secretolytic Agent",
            category_en = "Respiratory Drugs -> Mucolytics",
            category_hi = "श्वसन तंत्र की दवाएं -> बलगम निकालने वाली दवा",
            letter = "A",
            dosageForms = listOf("Syrup", "Tablet"),
            en = MedicineInfo(
                uses = "Productive cough in acute and chronic bronchitis, tracheobronchitis, and COPD.",
                mechanism = "Stimulates serous gland secretion, increases surfactant production, and breaks down acid mucopolysaccharide fibers in mucus.",
                sideEffects = "Mild gastrointestinal discomfort, heartburn, nausea, altered taste.",
                timing = "Take after meals with warm water. Drinking warm fluids increases mucolytic effectiveness.",
                warnings = "Caution in patients with gastric ulceration or severe renal dysfunction.",
                foodInteraction = "Drink ample warm water or herbal tea after taking to accelerate mucus clearance."
            ),
            hi = MedicineInfo(
                uses = "गाढ़ा बलगम वाली खांसी, ब्रोंकाइटिस और फेफड़ों में जमा कफ को बाहर निकालने के लिए।",
                mechanism = "यह जमे हुए बलगम को पतला करता है और सांस नलियों की सफाई में मदद करता है।",
                sideEffects = "हल्की एसिडिटी, सीने में जलन, स्वाद में बदलाव, पेट में भारीपन।",
                timing = "भोजन के बाद गुनगुने पानी के साथ लें।",
                warnings = "यदि पेट में अल्सर की समस्या हो तो सावधानी से इस्तेमाल करें।",
                foodInteraction = "इसके बाद गुनगुना पानी या चाय पीने से कफ तेजी से पिघलता है।"
            )
        ),
        // 15. Aprepitant
        MedicineData(
            name = "Aprepitant (एप्रेपिटेंट)",
            generic = "Substance P / Neurokinin-1 (NK1) Receptor Antagonist",
            category_en = "Gastrointestinal Drugs -> Antiemetics",
            category_hi = "पाचन तंत्र की दवाएं -> उल्टी रोधी",
            letter = "A",
            dosageForms = listOf("Capsule"),
            en = MedicineInfo(
                uses = "Prevention of acute and delayed chemotherapy-induced nausea and vomiting (CINV) and postoperative nausea.",
                mechanism = "Selectively crosses the blood-brain barrier and binds to neurokinin 1 (NK1) receptors, blocking the emetic effects of substance P.",
                sideEffects = "Fatigue, hiccups, constipation, anorexia, headache.",
                timing = "Administer on Day 1 (125 mg) 1 hour prior to chemotherapy, followed by 80 mg on Days 2 and 3 in the morning.",
                warnings = "Significant inhibitor and inducer of CYP3A4 enzyme; multiple drug-drug interactions.",
                foodInteraction = "Can be administered with or without food. Avoid St. John's Wort as it decreases aprepitant levels."
            ),
            hi = MedicineInfo(
                uses = "कैंसर कीमोथेरेपी के दौरान और बाद में होने वाली गंभीर उल्टी व मतली को रोकने में।",
                mechanism = "यह मस्तिष्क में सब्सटेंस-पी रसायन को रोककर उल्टी का केंद्र शांत करता है।",
                sideEffects = "थकान, हिचकी आना, कब्ज, भूख कम लगना, सिरदर्द।",
                timing = "कीमोथेरेपी से 1 घंटा पहले पहली खुराक लें, फिर अगले दो दिन सुबह एक-एक कैप्सूल लें।",
                warnings = "यह कई अन्य दवाओं के असर को बदल सकता है, इसलिए चल रही दवाओं की जानकारी डॉक्टर को दें।",
                foodInteraction = "भोजन के साथ या बिना ले सकते हैं। कोई विशेष खाद्य परहेज नहीं है।"
            )
        ),
        // 16. Artemether
        MedicineData(
            name = "Artemether (आर्टेमीथर)",
            generic = "Artemisinin Derivative -> Antimalarial",
            category_en = "Anti-Infective Agents -> Antimalarials",
            category_hi = "संक्रमण रोधी दवाएं -> मलेरिया रोधी",
            letter = "A",
            dosageForms = listOf("Injection", "Tablet"),
            en = MedicineInfo(
                uses = "Severe Plasmodium falciparum malaria and multidrug-resistant malaria (usually co-formulated with lumefantrine).",
                mechanism = "Endoperoxide bridge reacts with heme within the malaria parasite, generating reactive free radicals that damage parasite organelles.",
                sideEffects = "Headache, dizziness, anorexia, palpitations, abdominal pain.",
                timing = "Administer intramuscularly or orally strictly with fatty food/milk to ensure high bioavailability.",
                warnings = "Not recommended as monotherapy for uncomplicated malaria to prevent emergence of resistance.",
                foodInteraction = "Must be taken with full-cream milk or food containing fat to guarantee therapeutic absorption."
            ),
            hi = MedicineInfo(
                uses = "गंभीर फाल्सीपेरम मलेरिया और जानलेवा दिमागी मलेरिया के तुरंत इलाज में।",
                mechanism = "यह मलेरिया परजीवी के भीतर फ्री रेडिकल्स बनाकर परजीवी को नष्ट करता है।",
                sideEffects = "सिरदर्द, चक्कर आना, भूख न लगना, धड़कन तेज होना, पेट दर्द।",
                timing = "दूध या वसायुक्त भोजन के साथ लें, ताकि दवा खून में पूरी तरह सोखी जा सके।",
                warnings = "मलेरिया प्रतिरोध से बचने के लिए इसे हमेशा डॉक्टर की देखरेख में पूरा कोर्स करें।",
                foodInteraction = "क्रीम वाले दूध या घी-मक्खन वाले खाने के साथ लेने से इसका असर दोगुना होता है।"
            )
        ),
        // 17. Artesunate
        MedicineData(
            name = "Artesunate (आर्टेसुनेट)",
            generic = "Water-Soluble Hemisuccinate Artemisinin Derivative",
            category_en = "Anti-Infective Agents -> Antimalarials",
            category_hi = "संक्रमण रोधी दवाएं -> मलेरिया रोधी",
            letter = "A",
            dosageForms = listOf("Injection", "Tablet"),
            en = MedicineInfo(
                uses = "Gold standard treatment for severe and complicated Plasmodium falciparum malaria in adults and children.",
                mechanism = "Rapidly hydrolyzes to dihydroartemisinin (DHA); cleaves endoperoxide bridge via parasite heme to produce cytotoxic carbon-centered radicals.",
                sideEffects = "Post-treatment delayed hemolytic anemia, fever, nausea, leukopenia.",
                timing = "Administered intravenously (IV) or intramuscularly (IM) at 0, 12, and 24 hours, then once daily.",
                warnings = "Monitor hemoglobin and reticulocytes for delayed hemolytic anemia up to 4 weeks post-treatment.",
                foodInteraction = "For oral follow-on dosing, administer with food to reduce gastric irritation."
            ),
            hi = MedicineInfo(
                uses = "गंभीर और जटिल मलेरिया (सेरेब्रल मलेरिया) का सबसे असरदार जीवन रक्षक इंजेक्शन।",
                mechanism = "खून में तेजी से घुलकर मलेरिया परजीवी की कोशिकाओं को पूरी तरह नष्ट कर देता है।",
                sideEffects = "इलाज के बाद खून की कमी (एनीमिया), हल्का बुखार, मतली, श्वेत रक्त कणिकाओं में कमी।",
                timing = "अस्पताल में नस में (IV) 0, 12 और 24 घंटे पर दिया जाता है।",
                warnings = "इलाज के बाद 4 हफ्ते तक खून की जांच कराते रहें ताकि एनीमिया का पता चल सके।",
                foodInteraction = "इंजेक्शन के बाद जब मरीज सामान्य खाना शुरू करे तो पौष्टिक भोजन दें।"
            )
        ),
        // 18. Aminophylline
        MedicineData(
            name = "Aminophylline (एमिनोफिलाइन)",
            generic = "Theophylline-Ethylenediamine Complex -> Methylxanthine",
            category_en = "Respiratory Drugs -> Bronchodilators",
            category_hi = "श्वसन तंत्र की दवाएं -> ब्रोंकोडायलेटर्स",
            letter = "A",
            dosageForms = listOf("Injection", "Tablet"),
            en = MedicineInfo(
                uses = "Reversible airway obstruction in acute bronchial asthma exacerbations and status asthmaticus.",
                mechanism = "Non-selective phosphodiesterase (PDE) inhibitor increasing intracellular cAMP, causing smooth muscle relaxation and adenosine antagonism.",
                sideEffects = "Nausea, vomiting, tachycardia, cardiac arrhythmias, insomnia, tremors.",
                timing = "Take oral doses with food to minimize gastric irritation. IV infusions must be given slowly.",
                warnings = "Narrow therapeutic window (10-20 mcg/mL); toxic levels trigger cardiac arrest or seizures.",
                foodInteraction = "Avoid high dietary caffeine intake (coffee, energy drinks); caffeine potentiates toxicity."
            ),
            hi = MedicineInfo(
                uses = "दमा (अस्थमा) के तीव्र दौरे, सांस की नली सिकुड़ने और सांस फूलने की समस्या में।",
                mechanism = "यह फेफड़ों की श्वास नलियों की मांसपेशियों को फैलाकर सांस लेना आसान बनाता है।",
                sideEffects = "मतली, उल्टी, दिल की धड़कन तेज होना (Arrhythmia), घबराहट, हाथ कांपना।",
                timing = "टैबलेट को खाने के बाद लें। इंजेक्शन हमेशा धीरे-धीरे ड्रिप में दिया जाता है।",
                warnings = "इसकी थोड़ी सी ज्यादा मात्रा भी खतरनाक हो सकती है, इसलिए सटीक डोज जरूरी है।",
                foodInteraction = "कॉफी, चाय या कोला का अधिक सेवन न करें, यह धड़कन और घबराहट बढ़ा सकता है।"
            )
        ),
        // 19. Anastrozole
        MedicineData(
            name = "Anastrozole (एनास्ट्रोज़ोल)",
            generic = "Non-Steroidal Third-Generation Aromatase Inhibitor",
            category_en = "Antineoplastic Drugs -> Hormonal Agents",
            category_hi = "कैंसर रोधी दवाएं -> हार्मोनल एजेंट",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Adjuvant treatment of postmenopausal hormone receptor-positive early and advanced breast cancer.",
                mechanism = "Potently and selectively inhibits the aromatase enzyme, preventing peripheral conversion of androstenedione to estrone and estradiol.",
                sideEffects = "Hot flashes, joint stiffness (arthralgia), bone demineralization, osteoporosis, fatigue.",
                timing = "Take 1 mg tablet once daily at the same time each day, with or without food.",
                warnings = "Contraindicated in premenopausal women and during pregnancy. Monitor bone mineral density (DEXA scan).",
                foodInteraction = "Can be taken with meals; ensure adequate calcium and Vitamin D intake for bone protection."
            ),
            hi = MedicineInfo(
                uses = "रजोनिवृत्ति (मेनोपॉज) के बाद महिलाओं में ब्रेस्ट कैंसर के इलाज और रोकथाम में।",
                mechanism = "यह शरीर में एस्ट्रोजन हार्मोन के निर्माण को रोककर कैंसर कोशिकाओं की वृद्धि समाप्त करता है।",
                sideEffects = "अचानक गर्मी लगना (Hot flashes), जोड़ों में दर्द, हड्डियों का कमजोर होना, थकान।",
                timing = "प्रतिदिन एक ही निश्चित समय पर 1 गोली भोजन के साथ या बिना लें।",
                warnings = "मेनोपॉज से पहले की महिलाओं और गर्भवती महिलाओं में यह वर्जित है।",
                foodInteraction = "हड्डियों को मजबूत रखने के लिए कैल्शियम और विटामिन डी युक्त आहार लें।"
            )
        ),
        // 20. Acarbose
        MedicineData(
            name = "Acarbose (अकार्बोज़)",
            generic = "Alpha-Glucosidase Inhibitor",
            category_en = "Endocrine Drugs -> Oral Antidiabetics",
            category_hi = "मधुमेह की दवाएं -> ओरल एंटीडायबिटिक",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Type 2 diabetes mellitus to smooth out and reduce postprandial hyperglycemia.",
                mechanism = "Competitively inhibits pancreatic alpha-amylase and membrane-bound intestinal alpha-glucoside hydrolases, delaying carbohydrate digestion.",
                sideEffects = "Flatulence, abdominal bloating, borborygmi, diarrhea.",
                timing = "Must be chewed with the very first bite of each main meal for clinical efficacy.",
                warnings = "Contraindicated in inflammatory bowel disease (IBD), colonic ulceration, or intestinal obstruction.",
                foodInteraction = "In hypoglycemia, treat only with pure glucose (dextrose), not sucrose/cane sugar, because sucrose digestion is blocked."
            ),
            hi = MedicineInfo(
                uses = "टाइप-2 डायबिटीज में भोजन के तुरंत बाद अचानक बढ़ने वाली शुगर को नियंत्रित करने में।",
                mechanism = "यह आंतों में कार्बोहाइड्रेट और स्टार्च के पचने की गति को धीमा करता है।",
                sideEffects = "पेट में अत्यधिक गैस बनना, पेट फूलना, पेट में गुड़गुड़ाहट, दस्त।",
                timing = "हमेशा भोजन के बिल्कुल पहले निवाले के साथ चबाकर खाएं।",
                warnings = "यदि आंतों में सूजन, अल्सर या आंतों में रुकावट हो तो इसका उपयोग न करें।",
                foodInteraction = "यदि शुगर लो हो जाए तो सामान्य चीनी काम नहीं करेगी, केवल ग्लूकोज पाउडर का ही उपयोग करें।"
            )
        ),
        // 21. Alendronate
        MedicineData(
            name = "Alendronate (अलेंड्रोनेट)",
            generic = "Nitrogen-Containing Bisphosphonate",
            category_en = "Musculoskeletal Drugs -> Bone Resorption Inhibitors",
            category_hi = "हड्डी रोग की दवाएं -> ऑस्टियोपोरोसिस रोधी",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Treatment and prevention of osteoporosis in postmenopausal women and Paget's disease.",
                mechanism = "Incorporates into bone matrix, selectively taken up by osteoclasts to inhibit farnesyl pyrophosphate synthase and cause osteoclast apoptosis.",
                sideEffects = "Esophageal ulceration, dyspepsia, musculoskeletal pain, osteonecrosis of the jaw (rare).",
                timing = "Take first thing in the morning with a full glass of plain water on an empty stomach. Remain upright for 30 minutes.",
                warnings = "Do not lie down for at least 30 minutes after taking to avoid severe chemical esophagitis.",
                foodInteraction = "Take strictly with plain tap water only; coffee, juice, milk, and calcium completely abolish absorption."
            ),
            hi = MedicineInfo(
                uses = "हड्डियों की कमजोरी (ऑस्टियोपोरोसिस), बार-बार फ्रैक्चर होने के जोखिम और पेजेट रोग में।",
                mechanism = "यह हड्डियों को घोलने वाली कोशिकाओं को रोककर हड्डियों का घनत्व और मजबूती बढ़ाता है।",
                sideEffects = "भोजन नली में छाले या जलन, अपच, जोड़ों में दर्द, जबड़े की हड्डी में समस्या।",
                timing = "सुबह उठते ही खाली पेट 1 गिलास सादे पानी से लें और 30 मिनट तक सीधे बैठे या खड़े रहें।",
                warnings = "गोली लेने के बाद कम से कम 30 मिनट तक लेटें नहीं, वरना भोजन नली में अल्सर हो सकता है।",
                foodInteraction = "सिर्फ सादे पानी से लें; चाय, दूध, जूस या मिनरल वाटर से इसका अवशोषण शून्य हो जाता है।"
            )
        ),
        // 22. Aliskiren
        MedicineData(
            name = "Aliskiren (एलिसकिरेन)",
            generic = "Direct Renin Inhibitor (DRI)",
            category_en = "Cardiovascular Drugs -> Antihypertensives",
            category_hi = "हृदय रोग की दवाएं -> एंटीहाइपरटेंसिव",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Essential hypertension alone or in combination with other antihypertensive agents.",
                mechanism = "Directly binds to the catalytic site of renin, preventing cleavage of angiotensinogen to angiotensin I.",
                sideEffects = "Diarrhea, hyperkalemia, cough, dizziness, elevated serum creatinine.",
                timing = "Take once daily. Maintain consistency regarding meal timing (preferably with a low-fat meal).",
                warnings = "Contraindicated in combination with ACE inhibitors or ARBs in diabetic patients due to hyperkalemia and renal impairment.",
                foodInteraction = "High-fat meals substantially decrease drug absorption; keep meal fat composition consistent."
            ),
            hi = MedicineInfo(
                uses = "हाई ब्लड प्रेशर को जड़ से नियंत्रित करने के लिए।",
                mechanism = "यह रेनिन एंजाइम को सीधे ब्लॉक करके रक्त वाहिकाओं को सिकुड़ने से रोकता है।",
                sideEffects = "दस्त, खून में पोटैशियम बढ़ना (Hyperkalemia), चक्कर, सीरम क्रिएटिनिन बढ़ना।",
                timing = "दिन में एक बार लें। इसे रोज हल्के भोजन के साथ या तय समय पर लें।",
                warnings = "डायबिटीज के मरीज इसे ACE इन्हिबिटर या ARB दवाओं के साथ कभी न लें।",
                foodInteraction = "अधिक वसायुक्त (तले-भुने) भोजन के साथ लेने से दवा का अवशोषण घट जाता है।"
            )
        ),
        // 23. Amikacin
        MedicineData(
            name = "Amikacin (एमिकासिन)",
            generic = "Semisynthetic Aminoglycoside Antibiotic",
            category_en = "Anti-Infective Agents -> Aminoglycosides",
            category_hi = "संक्रमण रोधी दवाएं -> एमिनोग्लाइकोसाइड्स",
            letter = "A",
            dosageForms = listOf("Injection"),
            en = MedicineInfo(
                uses = "Severe Gram-negative multidrug-resistant bacteremia, septicemia, complicated UTIs, and mycobacterial infections.",
                mechanism = "Irreversibly binds to bacterial 30S ribosomal subunit, causing misreading of mRNA, truncated proteins, and cell membrane death.",
                sideEffects = "Nephrotoxicity (renal tubular damage), ototoxicity (hearing loss and vestibular damage), neurotoxicity.",
                timing = "Administered via deep intramuscular injection or slow intravenous infusion over 30-60 minutes.",
                warnings = "Monitor serum peak/trough levels, serum creatinine, and audiometric testing during therapy.",
                foodInteraction = "Ensure patient is aggressively hydrated with intravenous fluids to prevent renal tubular damage."
            ),
            hi = MedicineInfo(
                uses = "गंभीर सेप्सिस, खून का संक्रमण, बिगड़े हुए यूरिन इन्फेक्शन और जटिल टीबी के इलाज में।",
                mechanism = "यह बैक्टीरिया के राइबोसोम पर हमला कर उन्हें आवश्यक प्रोटीन बनाने से रोकता है।",
                sideEffects = "किडनी को नुकसान (Nephrotoxicity), कानों में सीटी बजना या बहरापन (Ototoxicity)।",
                timing = "अस्पताल में नस में (IV) ड्रिप द्वारा या कूल्हे पर गहरे इंजेक्शन (IM) के रूप में।",
                warnings = "इलाज के दौरान किडनी फंक्शन टेस्ट (KFT) और कानों की सुनने की क्षमता की जांच आवश्यक है।",
                foodInteraction = "किडनी को बचाने के लिए मरीज को पर्याप्त पानी और तरल पदार्थ पिलाएं।"
            )
        ),
        // 24. Amiodarone
        MedicineData(
            name = "Amiodarone (एमियोडारोन)",
            generic = "Class III Antiarrhythmic Agent (Potassium Channel Blocker)",
            category_en = "Cardiovascular Drugs -> Antiarrhythmics",
            category_hi = "हृदय रोग की दवाएं -> एंटीएरिथमिक",
            letter = "A",
            dosageForms = listOf("Tablet", "Injection"),
            en = MedicineInfo(
                uses = "Ventricular fibrillation, ventricular tachycardia, and refractory atrial fibrillation.",
                mechanism = "Prolongs cardiac action potential duration and effective refractory period by blocking myocardial potassium channels; also possesses Class I, II, and IV actions.",
                sideEffects = "Pulmonary toxicity (fibrosis), thyroid dysfunction (hyper/hypothyroidism), corneal microdeposits, blue-gray skin discoloration.",
                timing = "Take with meals to minimize GI upset. Maintain consistency regarding meal intake.",
                warnings = "Extremely long half-life (up to 60 days). Regular chest X-rays, liver enzymes, and thyroid panels are mandatory.",
                foodInteraction = "Avoid grapefruit juice, which increases serum concentrations to toxic levels."
            ),
            hi = MedicineInfo(
                uses = "दिल की अनियमित और खतरनाक धड़कन (Ventricular Arrhythmia, Atrial Fibrillation) को नियंत्रित करने में।",
                mechanism = "यह दिल की मांसपेशियों में पोटैशियम चैनलों को धीमा कर धड़कन की लय को सामान्य बनाता है।",
                sideEffects = "फेफड़ों में सूजन (फाइब्रोसिस), थायरॉइड में असंतुलन, आंखों में धुंधलापन, त्वचा का नीला पड़ना।",
                timing = "भोजन के साथ लें ताकि पेट में खराश न हो।",
                warnings = "इसका असर शरीर में 2 महीने तक रहता है। फेफड़े, लिवर और थायरॉइड की नियमित जांच जरूरी है।",
                foodInteraction = "अंगूर या चकोतरे के जूस से पूरी तरह बचें, यह दवा के स्तर को जहरीला बना सकता है।"
            )
        ),
        // 25. Amantadine
        MedicineData(
            name = "Amantadine (अमांटाडाइन)",
            generic = "NMDA Receptor Antagonist & Dopaminergic Agent",
            category_en = "Neurological Drugs -> Antiparkinsonian",
            category_hi = "न्यूरोलॉजिकल दवाएं -> पार्किंसंस रोधी",
            letter = "A",
            dosageForms = listOf("Capsule", "Tablet"),
            en = MedicineInfo(
                uses = "Idiopathic Parkinson's disease, levodopa-induced dyskinesia, and historical prophylaxis of Influenza A.",
                mechanism = "Increases dopamine release from presynaptic terminals, blocks dopamine reuptake, and acts as a non-competitive NMDA receptor antagonist.",
                sideEffects = "Livedo reticularis (reddish mottled skin pattern), peripheral edema, orthostatic hypotension, insomnia, hallucinations.",
                timing = "Take in the morning and early afternoon with meals. Avoid taking late at night to prevent insomnia.",
                warnings = "Do not discontinue abruptly; sudden withdrawal can precipitate neuroleptic malignant-like syndrome or acute delirium.",
                foodInteraction = "Avoid alcohol, which exacerbates orthostatic dizziness, confusion, and ataxia."
            ),
            hi = MedicineInfo(
                uses = "पार्किंसंस रोग में हाथ कांपने, अंगों के अकड़ने और दवाओं से होने वाले अनियंत्रित खिंचाव में।",
                mechanism = "यह मस्तिष्क में डोपामाइन रसायन का स्राव बढ़ाता है जिससे मांसपेशियों की चाल सुधरती है।",
                sideEffects = "पैरों पर लाल-नीले धब्बे (Livedo reticularis), पैरों में सूजन, अनिद्रा, भ्रम।",
                timing = "सुबह और दोपहर के भोजन के साथ लें। अनिद्रा से बचने के लिए रात को देर से न लें।",
                warnings = "दवा को अचानक कभी बंद न करें, इससे गंभीर मानसिक भ्रम या बुखार हो सकता है।",
                foodInteraction = "शराब का सेवन न करें, यह चक्कर और मानसिक संतुलन बिगाड़ सकता है।"
            )
        )
    )
}
