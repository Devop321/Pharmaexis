package com.example.data

object SectionADrugsPart2 {
    val drugs = listOf(
        // 26. Amiloride
        MedicineData(
            name = "Amiloride (एमिलोराइड)",
            generic = "Potassium-Sparing Diuretic (ENaC Inhibitor)",
            category_en = "Renal Drugs -> Potassium-Sparing Diuretics",
            category_hi = "गुर्दे की दवाएं -> पोटैशियम-बचाने वाले मूत्रवर्धक",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Hypertension and congestive heart failure, often paired with thiazides to prevent hypokalemia.",
                mechanism = "Blocks epithelial sodium channels (ENaC) in the late distal tubule and collecting duct, decreasing sodium reabsorption and potassium excretion.",
                sideEffects = "Hyperkalemia (high blood potassium), headache, nausea, mild skin rash, weakness.",
                timing = "Take once daily in the morning with food to minimize nocturnal urination and GI distress.",
                warnings = "Contraindicated in severe renal failure and in patients already exhibiting hyperkalemia.",
                foodInteraction = "Avoid potassium supplements and salt substitutes rich in potassium chloride."
            ),
            hi = MedicineInfo(
                uses = "हाई बीपी और हार्ट फेलियर के मरीजों में पेशाब बढ़ाकर पोटैशियम का स्तर बनाए रखने के लिए।",
                mechanism = "यह किडनी की नलियों में सोडियम को बाहर निकालता है और जरूरी पोटैशियम को शरीर में सुरक्षित रखता है।",
                sideEffects = "खून में पोटैशियम बढ़ना (Hyperkalemia), सिरदर्द, पेट में मरोड़, कमजोरी।",
                timing = "सुबह नाश्ते के साथ दिन में एक बार लें ताकि रात में बार-बार पेशाब न जाना पड़े।",
                warnings = "किडनी खराब होने की स्थिति में या यदि पोटैशियम पहले से अधिक हो तो न लें।",
                foodInteraction = "पोटैशियम वाले नमक के विकल्पों और पोटैशियम सप्लीमेंट्स से बचें।"
            )
        ),
        // 27. Apixaban
        MedicineData(
            name = "Apixaban (एपिक्सैबन)",
            generic = "Direct Oral Anticoagulant (DOAC) -> Factor Xa Inhibitor",
            category_en = "Hematological Drugs -> Anticoagulants",
            category_hi = "रक्त संबंधी दवाएं -> खून का थक्का रोधी",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Prevention of stroke and systemic embolism in nonvalvular atrial fibrillation; DVT/PE treatment and prophylaxis.",
                mechanism = "Direct, selective, and reversible inhibitor of free and clot-bound factor Xa, suppressing thrombin generation.",
                sideEffects = "Major hemorrhage, hematoma, epistaxis (nosebleeds), anemia, bruising.",
                timing = "Take twice daily, approximately 12 hours apart, with or without food.",
                warnings = "Premature discontinuation markedly increases risk of ischemic thrombotic events or stroke.",
                foodInteraction = "Can be taken with or without food. Avoid excessive intake of Ginkgo biloba or high-dose garlic supplements."
            ),
            hi = MedicineInfo(
                uses = "खून को पतला करने, नसों में थक्का (DVT) बनने से रोकने और स्ट्रोक के खतरे से बचाव में।",
                mechanism = "यह क्लॉटिंग फैक्टर Xa को सीधे ब्लॉक कर खून का थक्का जमने की प्रक्रिया को रोकता है।",
                sideEffects = "रक्तस्राव (ब्लीडिंग), नाक से खून आना, चोट लगने पर बड़ा नीला निशान, एनीमिया।",
                timing = "दिन में दो बार 12-12 घंटे के अंतर पर भोजन के साथ या बिना लें।",
                warnings = "दवा को बिना डॉक्टर की सलाह के अचानक बंद न करें, स्ट्रोक का खतरा बढ़ सकता है।",
                foodInteraction = "अन्य खून पतला करने वाली जड़ी-बूटियों (जैसे जिन्कगो या लहसुन सप्लीमेंट) से बचें।"
            )
        ),
        // 28. Atomoxetine
        MedicineData(
            name = "Atomoxetine (एटमोक्सेटीन)",
            generic = "Selective Norepinephrine Reuptake Inhibitor (SNRI)",
            category_en = "Neurological Drugs -> ADHD Agents",
            category_hi = "न्यूरोलॉजिकल दवाएं -> एडीएचडी उपचार",
            letter = "A",
            dosageForms = listOf("Capsule"),
            en = MedicineInfo(
                uses = "Attention Deficit Hyperactivity Disorder (ADHD) in children (≥6 years), adolescents, and adults.",
                mechanism = "Selectively inhibits the presynaptic norepinephrine transporter (NET), elevating synaptic norepinephrine and dopamine in the prefrontal cortex.",
                sideEffects = "Decreased appetite, dry mouth, nausea, insomnia, increased blood pressure and heart rate.",
                timing = "Take once daily in the morning, or divided into morning and late afternoon doses with food.",
                warnings = "Black Box Warning for increased risk of suicidal ideation in children and adolescents. Swallow capsule whole.",
                foodInteraction = "Take with a meal or glass of milk to reduce gastrointestinal upset and nausea."
            ),
            hi = MedicineInfo(
                uses = "बच्चों और वयस्कों में एकाग्रता की कमी और अति-सक्रियता (ADHD) के इलाज में।",
                mechanism = "यह दिमाग के प्रीफ्रंटल कॉर्टेक्स में नोरेपिनेफ्रिन को बढ़ाकर ध्यान केंद्रित करने में मदद करता है।",
                sideEffects = "भूख में कमी, मुंह सूखना, उल्टी जैसा लगना, नींद में कमी, नाड़ी तेज होना।",
                timing = "सुबह नाश्ते के साथ कैप्सूल साबुत निगल लें। कैप्सूल को खोलें या चबाएं नहीं।",
                warnings = "बच्चों में बेचैनी या व्यवहार में बदलाव पर तुरंत डॉक्टर से संपर्क करें।",
                foodInteraction = "भोजन या दूध के साथ लेने से पेट में होने वाली मतली और भारीपन कम होता है।"
            )
        ),
        // 29. Aripiprazole
        MedicineData(
            name = "Aripiprazole (अरीपिप्राजोल)",
            generic = "Atypical Antipsychotic (D2/5-HT1A Partial Agonist)",
            category_en = "Psychiatric Drugs -> Antipsychotics",
            category_hi = "मनोचिकित्सा दवाएं -> एंटीसाइकोटिक्स",
            letter = "A",
            dosageForms = listOf("Tablet", "Syrup"),
            en = MedicineInfo(
                uses = "Schizophrenia, Bipolar I disorder manic/mixed episodes, and adjunctive treatment for major depressive disorder.",
                mechanism = "Functions as a partial agonist at dopamine D2 and serotonin 5-HT1A receptors, and an antagonist at serotonin 5-HT2A receptors.",
                sideEffects = "Akathisia (motor restlessness), insomnia, headache, nausea, mild sedation.",
                timing = "Take once daily in the morning or evening without regard to meals at the same time each day.",
                warnings = "Black Box Warning: increased mortality in elderly dementia-related psychosis patients.",
                foodInteraction = "Can be taken with or without food. Avoid alcohol due to additive central nervous system sedation."
            ),
            hi = MedicineInfo(
                uses = "सिजोफ्रेनिया, बाइपोलर डिसऑर्डर, गंभीर डिप्रेशन और मूड स्विंग्स के नियंत्रण में।",
                mechanism = "यह दिमाग में डोपामाइन और सेरोटोनिन को संतुलित कर बेचैनी और भ्रम को शांत करता है।",
                sideEffects = "अंदरूनी बेचैनी (Akathisia), नींद न आना, सिरदर्द, हल्का जी मिचलाना।",
                timing = "प्रतिदिन एक ही निश्चित समय पर भोजन के साथ या बिना लें।",
                warnings = "डिमेंशिया वाले बुजुर्ग मरीजों में इस दवा का उपयोग सावधानीपूर्वक किया जाना चाहिए।",
                foodInteraction = "शराब से पूरी तरह परहेज रखें; दोनों मिलकर गहरी नींद और चक्कर ला सकते हैं।"
            )
        ),
        // 30. Azathioprine
        MedicineData(
            name = "Azathioprine (एज़ैथिओप्रिन)",
            generic = "Purine Antimetabolite Immunosuppressant",
            category_en = "Immunological Drugs -> Immunosuppressants",
            category_hi = "प्रतिरक्षा तंत्र की दवाएं -> इम्यूनोसप्रेसेन्ट",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Kidney transplant rejection prophylaxis, severe rheumatoid arthritis, Crohn's disease, and lupus nephritis.",
                mechanism = "Metabolized to 6-mercaptopurine and 6-thioguanine nucleotides, which incorporate into cellular DNA and block purine de novo synthesis, halting lymphocyte proliferation.",
                sideEffects = "Bone marrow suppression (leukopenia, anemia), elevated transaminases, nausea, pancreatitis.",
                timing = "Take with or immediately after meals to reduce gastric distress in 1 or 2 divided daily doses.",
                warnings = "Patients with TPMT or NUDT15 genetic deficiency have severe, life-threatening myelosuppression. Frequent CBC is required.",
                foodInteraction = "Administer after meals to mitigate nausea. Strict prohibition with allopurinol unless dose is reduced by 75%."
            ),
            hi = MedicineInfo(
                uses = "किडनी ट्रांसप्लांट के बाद अंग की सुरक्षा, गंभीर रूमेटाइड आर्थराइटिस और अल्सरेटिव कोलाइटिस में।",
                mechanism = "यह शरीर की रोग-प्रतिरोधक कोशिकाओं की अनियंत्रित वृद्धि को रोककर शरीर को शांत रखता है।",
                sideEffects = "सफेद रक्त कणिकाओं में कमी (कमजोरी), लिवर पर असर, मतली, उल्टी।",
                timing = "भोजन के तुरंत बाद भरपूर पानी से लें ताकि पेट में जलन न हो।",
                warnings = "नियमित ब्लड टेस्ट (CBC और लिवर फंक्शन) अनिवार्य है। संक्रमण से खुद को बचाएं।",
                foodInteraction = "भोजन के साथ लें। एलोप्यूरिनॉल दवा के साथ इसकी डोज बहुत कम करनी पड़ती है।"
            )
        ),
        // 31. Aztreonam
        MedicineData(
            name = "Aztreonam (एज्ट्रियोनम)",
            generic = "Monobactam Antibiotic",
            category_en = "Anti-Infective Agents -> Monobactams",
            category_hi = "संक्रमण रोधी दवाएं -> मोनोबैक्टम",
            letter = "A",
            dosageForms = listOf("Injection", "Inhaler"),
            en = MedicineInfo(
                uses = "Severe Gram-negative aerobic infections including Pseudomonas aeruginosa in cystic fibrosis, pneumonia, and UTIs.",
                mechanism = "Selectively binds to penicillin-binding protein 3 (PBP3) of Gram-negative bacilli, blocking cell wall peptidoglycan crosslinking and inducing bacterial lysis.",
                sideEffects = "Phlebitis at injection site, rash, diarrhea, transient eosinophilia, bronchospasm (inhalation).",
                timing = "IV/IM administration every 6 to 8 hours; inhalation formulation administered using an eRapid nebulizer.",
                warnings = "Safe alternative for patients with severe IgE-mediated penicillin allergy (except ceftazidime allergy due to identical side chain).",
                foodInteraction = "Administered parentally or via nebulization; maintain optimal systemic hydration."
            ),
            hi = MedicineInfo(
                uses = "फेफड़ों के गंभीर संक्रमण, सिस्टिक फाइब्रोसिस में स्यूडोमोनास इन्फेक्शन और यूरिन इन्फेक्शन में।",
                mechanism = "यह केवल हानिकारक ग्राम-नेगेटिव बैक्टीरिया की बाहरी दीवार को नष्ट करता है।",
                sideEffects = "इंजेक्शन की जगह पर सूजन या दर्द, दाने, दस्त, सांस फूलना।",
                timing = "अस्पताल में नस द्वारा हर 6 से 8 घंटे में या इनहेलर/नेबुलाइजर द्वारा दिया जाता है।",
                warnings = "पेनिसिलिन से गंभीर एलर्जी वाले मरीजों के लिए यह एक सुरक्षित एंटीबायोटिक विकल्प है।",
                foodInteraction = "पर्याप्त पानी और तरल पदार्थ लेते रहें।"
            )
        ),
        // 32. Acetazolamide
        MedicineData(
            name = "Acetazolamide (एसिटाजोलामाइड)",
            generic = "Carbonic Anhydrase Inhibitor",
            category_en = "Ophthalmic & Renal Drugs -> Carbonic Anhydrase Inhibitors",
            category_hi = "आंख एवं गुर्दे की दवाएं -> कार्बोनिक एनहाइड्रेज़ अवरोधक",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Open-angle and secondary glaucoma, acute altitude sickness (AMS) prophylaxis, and idiopathic intracranial hypertension.",
                mechanism = "Reversibly inhibits carbonic anhydrase enzyme in the ciliary process (reducing aqueous humor production) and proximal renal tubule (promoting bicarbonate excretion).",
                sideEffects = "Paresthesias (tingling in fingers and toes), hypokalemia, metabolic acidosis, polyuria, altered taste.",
                timing = "Take in the morning with meals. For altitude sickness, begin 24 hours prior to ascent.",
                warnings = "Sulfa derivative; contraindicated in patients with severe sulfonamide hypersensitivity, hepatic cirrhosis, or severe hyperchloremic acidosis.",
                foodInteraction = "Carbonated beverages (sodas, beer) taste metallic and flat due to salivary carbonic anhydrase inhibition."
            ),
            hi = MedicineInfo(
                uses = "आंखों का प्रेशर कम करने (ग्लूकोमा), ऊंचे पहाड़ों पर सांस फूलने (Altitude Sickness) और सिर के दबाव में।",
                mechanism = "यह आंखों में पानी के दबाव को घटाता है और शरीर में ऑक्सीजन का स्तर बनाए रखता है।",
                sideEffects = "हाथ-पैरों की उंगलियों में झनझनाहट (चींटियां चलना), बार-बार पेशाब, स्वाद बिगड़ना।",
                timing = "सुबह भोजन के साथ लें। पहाड़ों पर चढ़ाई से 1 दिन पहले शुरू किया जाता है।",
                warnings = "सल्फा दवाओं से एलर्जी होने पर या गंभीर लिवर रोग में इसका सेवन न करें।",
                foodInteraction = "कोल्ड ड्रिंक्स या कार्बोनेटेड ड्रिंक्स का स्वाद कड़वा या अजीब लग सकता है।"
            )
        ),
        // 33. Acitretin
        MedicineData(
            name = "Acitretin (एसिट्रिटिन)",
            generic = "Second-Generation Aromatic Retinoid",
            category_en = "Dermatological Drugs -> Retinoids",
            category_hi = "त्वचा रोग की दवाएं -> रेटिनोइड्स",
            letter = "A",
            dosageForms = listOf("Capsule"),
            en = MedicineInfo(
                uses = "Severe, recalcitrant, extensive plaque psoriasis, pustular psoriasis, and severe disorders of keratinization (ichthyosis).",
                mechanism = "Modulates cellular differentiation and proliferation of epidermal keratinocytes via nuclear retinoic acid receptors (RARs).",
                sideEffects = "Cheilitis (cracked lips), xerosis (dry skin), alopecia (hair thinning), hypertriglyceridemia, elevated hepatic enzymes.",
                timing = "Take once daily with the main meal of the day or with milk to enhance absorption.",
                warnings = "Extremely teratogenic! Strict contraception mandatory during treatment and for 3 full years post-cessation. Blood donation prohibited for 3 years.",
                foodInteraction = "Do not consume alcohol during therapy or for 2 months after cessation, as ethanol converts acitretin to etretinate (which has a 120-day elimination half-life)."
            ),
            hi = MedicineInfo(
                uses = "गंभीर सोरायसिस (Psoriasis), त्वचा पर पपड़ी जमने और त्वचा के गंभीर छाल रोगों में।",
                mechanism = "यह त्वचा की कोशिकाओं के अति-निर्माण को रोककर त्वचा को सामान्य बनाता है।",
                sideEffects = "होंठ फटना (Cheilitis), अत्यधिक रूखी त्वचा, बाल झड़ना, ट्राइग्लिसराइड बढ़ना।",
                timing = "दिन के मुख्य भोजन या दूध के साथ 1 कैप्सूल लें।",
                warnings = "गर्भवती महिलाओं के लिए अत्यधिक खतरनाक! दवा बंद करने के 3 साल बाद तक गर्भधारण सख्त मना है।",
                foodInteraction = "शराब बिल्कुल न पिएं, यह दवा को और अधिक लंबे समय तक शरीर में बनाए रखती है।"
            )
        ),
        // 34. Adalimumab
        MedicineData(
            name = "Adalimumab (अडालिमुमाब)",
            generic = "Fully Humanized IgG1 Monoclonal Antibody (anti-TNF)",
            category_en = "Biological Immunomodulators -> TNF Inhibitors",
            category_hi = "बायोलॉजिकल दवाएं -> टीएनएफ अवरोधक",
            letter = "A",
            dosageForms = listOf("Injection"),
            en = MedicineInfo(
                uses = "Rheumatoid arthritis, ankylosing spondylitis, Crohn's disease, ulcerative colitis, and chronic plaque psoriasis.",
                mechanism = "Specifically binds to soluble and transmembrane TNF-alpha, blocking interaction with p55 and p75 cell surface TNF receptors.",
                sideEffects = "Injection site erythema, upper respiratory infections, headache, reactivation of latent tuberculosis.",
                timing = "Subcutaneous injection every 2 weeks (or weekly in specific protocols). Allow pen to reach room temperature for 15-30 mins.",
                warnings = "Black Box Warning: Serious infections (tuberculosis, invasive fungal infections) and malignancies. Rule out latent TB before therapy.",
                foodInteraction = "Store in refrigerator (2°C-8°C). Do not freeze. Protect from direct sunlight."
            ),
            hi = MedicineInfo(
                uses = "गंभीर गठिया (RA), रीढ़ की हड्डी की अकड़न (Ankylosing Spondylitis) और आंतों की पुरानी सूजन (Crohn's) में।",
                mechanism = "यह शरीर में अत्यधिक सूजन पैदा करने वाले TNF प्रोटीन को सीधे निष्क्रिय करता है।",
                sideEffects = "इंजेक्शन की जगह लाल होना, श्वसन संक्रमण, टीबी का पुनः उभरना।",
                timing = "हर 2 हफ्ते में पेट या जांघ की त्वचा के नीचे (Subcutaneous) लगाया जाता है।",
                warnings = "शुरू करने से पहले टीबी (TB) की जांच अनिवार्य है। इन्फेक्शन होने पर तुरंत बताएं।",
                foodInteraction = "इसे फ्रिज में रखें (2°C-8°C)। जमने न दें और धूप से बचाएं।"
            )
        ),
        // 35. Adenosine
        MedicineData(
            name = "Adenosine (एडेनोसिन)",
            generic = "Endogenous Purine Nucleoside -> Antiarrhythmic",
            category_en = "Emergency Cardiovascular Drugs -> Antiarrhythmics",
            category_hi = "आपातकालीन हृदय दवाएं -> एंटीएरिथमिक",
            letter = "A",
            dosageForms = listOf("Injection"),
            en = MedicineInfo(
                uses = "Rapid conversion to sinus rhythm of paroxysmal supraventricular tachycardia (PSVT), including WPW syndrome.",
                mechanism = "Activates A1 purinergic receptors in the AV node, causing hyperpolarization, slowing conduction time, and interrupting reentry pathways.",
                sideEffects = "Transient facial flushing, dyspnea, chest pressure, brief sinus bradycardia or transient asystole.",
                timing = "Administered as an ultrarapid intravenous bolus (over 1-2 seconds) followed immediately by a rapid 20 mL saline flush.",
                warnings = "Ultra-short half-life (<10 seconds). Continuous ECG monitoring is mandatory. Contraindicated in second/third-degree AV block and severe asthma.",
                foodInteraction = "Caffeine and theophylline antagonize adenosine receptors, requiring higher doses."
            ),
            hi = MedicineInfo(
                uses = "दिल की अचानक बहुत तेज चलने वाली धड़कन (PSVT) को तुरंत सामान्य करने वाला इमरजेंसी इंजेक्शन।",
                mechanism = "यह दिल के AV नोड में सिग्नल को एक सेकंड के लिए रोककर धड़कन की गति को रीसेट करता है।",
                sideEffects = "चेहरे पर अचानक गर्मी, सांस अटकना, सीने में भारीपन, 1-2 सेकंड के लिए धड़कन रुकना।",
                timing = "अस्पताल में इमरजेंसी में केवल 1 से 2 सेकंड के अंदर तेजी से नस में दिया जाता है।",
                warnings = "दवा का असर सिर्फ 10 सेकंड रहता है। निरंतर ईसीजी मॉनिटरिंग आवश्यक है।",
                foodInteraction = "कॉफी या चाय में मौजूद कैफीन इसके असर को घटा सकता है।"
            )
        ),
        // 36. Agomelatine
        MedicineData(
            name = "Agomelatine (एगोमेलाटिन)",
            generic = "Melatonergic MT1/MT2 Agonist & 5-HT2C Antagonist",
            category_en = "Psychiatric Drugs -> Antidepressants",
            category_hi = "मनोचिकित्सा दवाएं -> एंटीडिप्रेसेंट्स",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Major depressive episodes in adults; improves sleep architecture and circadian rhythm disruptions.",
                mechanism = "Resynchronizes circadian rhythms via MT1/MT2 agonist activity while elevating dopamine and noradrenaline levels in the frontal cortex via 5-HT2C antagonism.",
                sideEffects = "Headache, dizziness, somnolence, nausea, elevated hepatic transaminases.",
                timing = "Take 25 mg to 50 mg orally once daily strictly at bedtime with a glass of water.",
                warnings = "Strictly contraindicated in hepatic impairment. Perform liver function tests at baseline, 3, 6, 12, and 24 weeks.",
                foodInteraction = "Can be taken with or without food. Avoid alcohol, which blunts sleep regulation and worsens liver load."
            ),
            hi = MedicineInfo(
                uses = "वयस्कों में डिप्रेशन और इसके कारण बिगड़े हुए नींद के चक्र (Circadian Rhythm) को सुधारने में।",
                mechanism = "यह मेलाटोनिन रिसेप्टर्स पर काम कर नींद और मूड दोनों को प्राकृतिक रूप से नियंत्रित करता है।",
                sideEffects = "हल्का सिरदर्द, चक्कर, नींद आना, लिवर एंजाइम में वृद्धि।",
                timing = "रोजाना रात को सोने से पहले पानी के साथ 1 गोली लें।",
                warnings = "लिवर के मरीजों के लिए वर्जित है। लिवर की नियमित जांच (LFT) कराना अनिवार्य है।",
                foodInteraction = "भोजन के साथ या बिना ले सकते हैं। शराब से दूर रहें।"
            )
        ),
        // 37. Alclometasone
        MedicineData(
            name = "Alclometasone (एल्क्लोमेटासोन)",
            generic = "Low-to-Medium Potency Synthetic Corticosteroid",
            category_en = "Dermatological Drugs -> Topical Corticosteroids",
            category_hi = "त्वचा रोग की दवाएं -> स्टेरॉयड क्रीम",
            letter = "A",
            dosageForms = listOf("Ointment"),
            en = MedicineInfo(
                uses = "Relief of inflammatory and pruritic manifestations of corticosteroid-responsive dermatoses, eczema, and dermatitis.",
                mechanism = "Induces lipocortin proteins, which inhibit phospholipase A2, thereby decreasing leukotriene and prostaglandin synthesis in dermal tissue.",
                sideEffects = "Local skin burning, pruritus, erythema, dryness, cutaneous atrophy (with prolonged use).",
                timing = "Apply a thin film to the affected skin areas 2 to 3 times daily; rub gently until absorbed.",
                warnings = "Do not use with occlusive dressings unless instructed. Avoid contact with eyes and mucosal membranes.",
                foodInteraction = "Topical preparation; no direct systemic dietary interaction."
            ),
            hi = MedicineInfo(
                uses = "एक्जिमा, त्वचा की लालिमा, खुजली और एलर्जी जनित त्वचा सूजन के उपचार में।",
                mechanism = "यह त्वचा की कोशिकाओं में सूजन पैदा करने वाले रसायनों को बनने से रोकता है।",
                sideEffects = "लगाने वाली जगह पर हल्की जलन, रूखापन, त्वचा का पतला होना।",
                timing = "प्रभावित त्वचा पर दिन में 2 से 3 बार पतली परत लगाएं और हल्के हाथों से मलें।",
                warnings = "आंखों में न जाने दें और इसे बिना डॉक्टर के कहे पट्टी से न ढकें।",
                foodInteraction = "बाहरी इस्तेमाल के लिए है; खान-पान से सीधा कोई असर नहीं है।"
            )
        ),
        // 38. Allegra (Fexofenadine Brand)
        MedicineData(
            name = "Allegra 120/180 (एलेग्रा - Fexofenadine)",
            generic = "Second-Generation Non-Sedating H1 Antihistamine",
            category_en = "Respiratory & Allergy -> Antihistamines",
            category_hi = "श्वसन एवं एलर्जी -> एंटीहिस्टामिन",
            letter = "A",
            dosageForms = listOf("Tablet", "Syrup"),
            en = MedicineInfo(
                uses = "Seasonal allergic rhinitis, sneezing, watery eyes, runny nose, and chronic idiopathic urticaria (skin hives).",
                mechanism = "Selectively blocks peripheral histamine H1 receptors without crossing the blood-brain barrier, avoiding daytime drowsiness.",
                sideEffects = "Mild headache, occasional nausea, dry throat, rare dizziness.",
                timing = "Take 120 mg or 180 mg once daily with plain water.",
                warnings = "Adjust dosing interval in chronic kidney disease. Safe non-drowsy option for daytime work and driving.",
                foodInteraction = "Strictly take with plain water ONLY; apple, orange, and grapefruit juices block intestinal OATP uptake and sharply reduce efficacy."
            ),
            hi = MedicineInfo(
                uses = "नाक बहना, लगातार छींक आना, आंखों से पानी गिरना और त्वचा पर खुजली वाले चकत्ते (पित्ती) में।",
                mechanism = "यह बिना नींद लाए शरीर में एलर्जी पैदा करने वाले हिस्टामाइन रसायन को तुरंत ब्लॉक करता है।",
                sideEffects = "हल्का सिरदर्द, कभी-कभी मतली या मुंह सूखना।",
                timing = "दिन में एक बार सादे पानी के साथ लें।",
                warnings = "किडनी रोग में खुराक अंतराल डॉक्टर से पूछें। यह दवा नींद नहीं लाती।",
                foodInteraction = "हमेशा सादे पानी से लें; संतरा, सेब या मौसमी के जूस के साथ न लें वरना दवा का असर बहुत कम हो जाता है।"
            )
        ),
        // 39. Alfacalcidol
        MedicineData(
            name = "Alfacalcidol (अल्फाकैल्सीडोल)",
            generic = "1-alpha-Hydroxycholecalciferol -> Vitamin D3 Analogue",
            category_en = "Endocrine & Metabolic Drugs -> Vitamin D Analogues",
            category_hi = "हार्मोन एवं मेटाबॉलिक दवाएं -> विटामिन डी एनालॉग",
            letter = "A",
            dosageForms = listOf("Capsule", "Drops"),
            en = MedicineInfo(
                uses = "Renal osteodystrophy in chronic kidney disease, hypocalcemia, hypoparathyroidism, and refractory rickets.",
                mechanism = "Bypasses renal 1-alpha-hydroxylation (activated solely by liver 25-hydroxylation) into calcitriol, enhancing intestinal calcium and phosphate absorption.",
                sideEffects = "Hypercalcemia (nausea, vomiting, thirst, confusion), hypercalciuria, polyuria, calcification.",
                timing = "Take once daily with water. Maintain adequate and consistent fluid and calcium intake.",
                warnings = "Contraindicated in existing hypercalcemia or metastatic calcification. Frequent monitoring of serum calcium is essential.",
                foodInteraction = "Avoid high-dose calcium supplements without medical supervision; can precipitate severe hypercalcemia."
            ),
            hi = MedicineInfo(
                uses = "किडनी के मरीजों में हड्डियों की कमजोरी (Renal Osteodystrophy) और कैल्शियम की गंभीर कमी में।",
                mechanism = "यह सीधे एक्टिव विटामिन डी में बदलकर आंतों से कैल्शियम सोखने की क्षमता बढ़ाता है।",
                sideEffects = "खून में कैल्शियम बढ़ना (Hypercalcemia), प्यास लगना, उल्टी, कमजोरी।",
                timing = "प्रतिदिन पानी के साथ 1 कैप्सूल लें।",
                warnings = "खून में कैल्शियम और फॉस्फोरस की नियमित जांच कराते रहें।",
                foodInteraction = "बिना डॉक्टर की सलाह के अतिरिक्त कैल्शियम की गोलियां न लें।"
            )
        ),
        // 40. Alfuzosin
        MedicineData(
            name = "Alfuzosin (अल्फुजोसिन)",
            generic = "Uroselective Alpha-1 Adrenoceptor Antagonist",
            category_en = "Urological Drugs -> Alpha-1 Blockers",
            category_hi = "मूत्र रोग की दवाएं -> अल्फा-1 ब्लॉकर्स",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Signs and symptoms of benign prostatic hyperplasia (BPH) to improve urine flow and reduce retention.",
                mechanism = "Selectively blocks postsynaptic Alpha-1 adrenoreceptors in the prostate base, bladder neck, and prostatic urethra, relaxing smooth muscle.",
                sideEffects = "Dizziness, headache, upper respiratory tract infection, orthostatic hypotension, fatigue.",
                timing = "Take 10 mg extended-release tablet once daily immediately following the same meal each day. Swallow whole.",
                warnings = "Contraindicated in moderate-to-severe hepatic impairment and co-administration with strong CYP3A4 inhibitors.",
                foodInteraction = "Must be taken immediately after a meal; absorption is significantly reduced when taken on an empty stomach."
            ),
            hi = MedicineInfo(
                uses = "पुरुषों में प्रोस्टेट ग्रंथि बढ़ने (BPH) के कारण पेशाब रुकने या धार कमजोर होने की समस्या में।",
                mechanism = "यह प्रोस्टेट और मूत्राशय की मांसपेशियों को ढीला कर पेशाब का प्रवाह सुचारू बनाता है।",
                sideEffects = "चक्कर आना, सिरदर्द, खड़े होने पर बीपी कम होना (Orthostatic Hypotension)।",
                timing = "रोजाना रात के भोजन के तुरंत बाद गोली को बिना चबाए पानी से निगल लें।",
                warnings = "लिवर की गंभीर बीमारी में न लें। गोली को कभी तोड़ें या चबाएं नहीं।",
                foodInteraction = "हमेशा खाना खाने के तुरंत बाद लें; खाली पेट लेने पर दवा कम असर करती है।"
            )
        ),
        // 41. Almotriptan
        MedicineData(
            name = "Almotriptan (अल्मोट्रिप्टन)",
            generic = "Selective 5-HT1B/1D Receptor Agonist (Triptan)",
            category_en = "Neurological Drugs -> Antimigraine Agents",
            category_hi = "न्यूरोलॉजिकल दवाएं -> माइग्रेन दर्द निवारक",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Acute treatment of migraine attacks with or without aura in adults and adolescents (≥12 years).",
                mechanism = "Selectively binds to 5-HT1B and 5-HT1D receptors on intracranial blood vessels and sensory trigeminal nerves, causing vasoconstriction and inhibiting neuropeptide release.",
                sideEffects = "Dizziness, somnolence, dry mouth, nausea, chest tightness or paresthesias.",
                timing = "Take a single dose at the first onset of migraine headache. If headache returns, a second dose may be taken after 2 hours (max 25 mg/24h).",
                warnings = "Contraindicated in coronary artery disease (CAD), previous stroke, uncontrolled hypertension, or ischemic bowel disease.",
                foodInteraction = "Can be taken with or without meals. Avoid red wine and aged cheeses, which are known migraine triggers."
            ),
            hi = MedicineInfo(
                uses = "अचानक शुरू होने वाले तेज माइग्रेन (आधे सिर का दर्द) के तुरंत इलाज में।",
                mechanism = "यह सिर की फैली हुई रक्त वाहिकाओं को सिकोड़कर दर्द और उल्टी के सिग्नलों को शांत करता है।",
                sideEffects = "चक्कर आना, नींद, मुंह सूखना, सीने में हल्का भारीपन।",
                timing = "माइग्रेन का दर्द शुरू होते ही 1 गोली लें। जरूरत पड़ने पर 2 घंटे बाद दूसरी गोली ले सकते हैं।",
                warnings = "हार्ट के मरीज, हाई बीपी या पूर्व में स्ट्रोक होने पर इसका इस्तेमाल न करें।",
                foodInteraction = "माइग्रेन बढ़ाने वाले खाद्य पदार्थों (जैसे पुरानी चीज, रेड वाइन, चॉकलेट) से बचें।"
            )
        ),
        // 42. Augmentin 625 Duo
        MedicineData(
            name = "Augmentin 625 Duo (ऑगमेंटिन 625)",
            generic = "Amoxicillin 500 mg + Clavulanic Acid 125 mg",
            category_en = "Anti-Infective Agents -> Penicillin Combinations",
            category_hi = "संक्रमण रोधी दवाएं -> पेनिसिलिन कॉम्बिनेशन",
            letter = "A",
            dosageForms = listOf("Tablet", "Syrup", "Injection"),
            en = MedicineInfo(
                uses = "Respiratory tract infections, sinusitis, otitis media, dental abscesses, skin/soft tissue infections, and UTIs.",
                mechanism = "Amoxicillin inhibits bacterial cell wall synthesis while clavulanic acid inhibits beta-lactamase enzymes that cause antibiotic resistance.",
                sideEffects = "Loose stools, nausea, mild abdominal bloating, mucocutaneous candidiasis.",
                timing = "Take twice or thrice daily at the start of a meal to enhance absorption and minimize GI upset.",
                warnings = "Contraindicated in penicillin allergy or previous Augmentin-associated cholestatic jaundice. Complete the prescribed course.",
                foodInteraction = "Take at the start of a meal with plenty of water; yogurt or probiotics help protect gut flora."
            ),
            hi = MedicineInfo(
                uses = "गले, छाती, साइनस, कान, दांत, त्वचा और पेशाब के बैक्टीरियल इन्फेक्शन के इलाज में।",
                mechanism = "अमोक्सिसिलिन बैक्टीरिया को मारती है और क्लैवुलैनिक एसिड बैक्टीरिया के सुरक्षा कवच को तोड़ता है।",
                sideEffects = "पतले दस्त, हल्की मतली, पेट में गैस या त्वचा पर एलर्जी चकत्ते।",
                timing = "भोजन शुरू करते समय दिन में 2 या 3 बार डॉक्टर द्वारा निर्धारित दिनों तक पूरा कोर्स लें।",
                warnings = "पेनिसिलिन से एलर्जी या पहले दवा से पीलिया हुआ हो तो न लें।",
                foodInteraction = "खाने के साथ लें और दस्त से बचने के लिए दही या प्रोबायोटिक ले सकते हैं।"
            )
        ),
        // 43. Avil 25
        MedicineData(
            name = "Avil 25 (एविल 25 - Pheniramine)",
            generic = "Pheniramine Maleate (First-Generation Antihistamine)",
            category_en = "Respiratory & Allergy -> Antihistamines",
            category_hi = "श्वसन एवं एलर्जी -> एंटीहिस्टामिन",
            letter = "A",
            dosageForms = listOf("Tablet", "Injection"),
            en = MedicineInfo(
                uses = "Acute allergic reactions, itching, hives, insect bites, drug allergies, and motion sickness.",
                mechanism = "Competitively antagonizes central and peripheral histamine H1 receptors, rapidly suppressing vascular permeability and itching.",
                sideEffects = "Marked drowsiness, dry mouth, blurred vision, urinary retention.",
                timing = "Take 25 mg tablet 2-3 times daily after food or IM injection in acute emergencies.",
                warnings = "Causes significant drowsiness; avoid driving, machinery, narrow-angle glaucoma, and prostatic enlargement.",
                foodInteraction = "Strictly avoid alcohol and sleeping pills due to additive CNS sedation."
            ),
            hi = MedicineInfo(
                uses = "तेज एलर्जी, त्वचा पर खुजली, कीड़े के काटने, पित्ती और चक्कर/मोशन सिकनेस में।",
                mechanism = "यह हिस्टामाइन रिसेप्टर्स को तेजी से ब्लॉक कर एलर्जी की खुजली व सूजन को तुरंत रोकता है।",
                sideEffects = "तेज नींद व सुस्ती आना, मुंह सूखना, आंखों से हल्का धुंधला दिखना।",
                timing = "भोजन के बाद पानी के साथ; आपातकालीन एलर्जी में डॉक्टर द्वारा इंजेक्शन दिया जाता है।",
                warnings = "दवा लेने के बाद गाड़ी न चलाएं। ग्लूकोमा और प्रोस्टेट के मरीज सावधानी रखें।",
                foodInteraction = "शराब का सेवन पूरी तरह मना है।"
            )
        ),
        // 44. Alteplase
        MedicineData(
            name = "Alteplase (अल्टेप्लेस)",
            generic = "Recombinant Human Tissue-Type Plasminogen Activator (t-PA)",
            category_en = "Emergency Thrombolytic Agents",
            category_hi = "आपातकालीन थक्का पिघलाने वाली दवा",
            letter = "A",
            dosageForms = listOf("Injection"),
            en = MedicineInfo(
                uses = "Acute ischemic stroke (within 3 to 4.5 hours of onset), acute massive pulmonary embolism, and STEMI.",
                mechanism = "Binds to fibrin in a thrombus and selectively converts trapped plasminogen to active plasmin, degrading the fibrin matrix and dissolving clots.",
                sideEffects = "Intracranial hemorrhage, systemic bleeding, reperfusion arrhythmias, angioedema.",
                timing = "Initiated within 3-4.5 hours of ischemic stroke onset: 10% given as initial IV bolus over 1 min, remaining 90% infused over 60 mins.",
                warnings = "Strict exclusion criteria: Prior intracranial hemorrhage, active internal bleeding, recent head trauma/surgery, or BP > 185/110 mmHg.",
                foodInteraction = "Emergency resuscitation drug; patient must be kept NPO (nothing by mouth) during acute phase."
            ),
            hi = MedicineInfo(
                uses = "अचानक ब्रेन स्ट्रोक (लकवा) या फेफड़ों में बड़ा थक्का जमने पर जीवन बचाने वाला इमरजेंसी थ्रोम्बोलिटिक इंजेक्शन।",
                mechanism = "यह दिमाग की बंद नस में जमे खून के थक्के को मिनटों में पूरी तरह पिघलाकर खून की सप्लाई शुरू करता है।",
                sideEffects = "दिमाग के अंदर रक्तस्राव (Brain hemorrhage), शरीर में कहीं से भी खून बहना।",
                timing = "स्ट्रोक के लक्षण शुरू होने के 3 से 4.5 घंटे के भीतर ही अस्पताल के ICU में नस में दिया जाता है।",
                warnings = "यदि मरीज को पहले से सिर में चोट या ब्लीडिंग की बीमारी हो तो यह पूरी तरह वर्जित है।",
                foodInteraction = "आपातकालीन स्थिति में मरीज को मुंह से कुछ भी न दें।"
            )
        ),
        // 45. Aminocaproic Acid
        MedicineData(
            name = "Aminocaproic Acid (एमिनोकैप्रोइक एसिड)",
            generic = "Synthetic Lysine Analogue -> Antifibrinolytic Agent",
            category_en = "Hematological Drugs -> Hemostatics",
            category_hi = "रक्त संबंधी दवाएं -> खून का बहाव रोकने वाली दवा",
            letter = "A",
            dosageForms = listOf("Tablet", "Syrup", "Injection"),
            en = MedicineInfo(
                uses = "Control of excessive bleeding in surgical procedures, hyperfibrinolysis, dental surgery in hemophiliacs, and cardiac bypass.",
                mechanism = "Competitively binds to lysine-binding sites on plasminogen, blocking its activation to plasmin and preventing fibrin clot degradation.",
                sideEffects = "Thrombosis, myopathy, rhabdomyolysis, hypotension (with rapid IV), dizziness.",
                timing = "Oral or IV: Initial 5 g dose followed by 1 g per hour continuously until bleeding is controlled.",
                warnings = "Contraindicated in active intravascular clotting (DIC without heparin) and hematuria of upper urinary tract origin.",
                foodInteraction = "Oral solutions can be mixed with plain water, fruit juices, or soft drinks for palatable administration."
            ),
            hi = MedicineInfo(
                uses = "सर्जरी के दौरान, दिल के ऑपरेशन में और हीमोफीलिया के मरीजों में अत्यधिक खून बहने से रोकने में।",
                mechanism = "यह खून के थक्के को टूटने से रोककर बहते हुए खून को तुरंत बंद करता है।",
                sideEffects = "खून की नसों में थक्का जमना, मांसपेशियों में दर्द, चक्कर आना, लो बीपी।",
                timing = "डॉक्टर द्वारा निर्धारित खुराक अनुसार ओरल या इंजेक्शन द्वारा दिया जाता है।",
                warnings = "यूरिनरी ट्रैक्ट में ब्लीडिंग के दौरान न लें, यह पेशाब की नली को थक्के से ब्लॉक कर सकता है।",
                foodInteraction = "सिरप को पानी या फलों के जूस में मिलाकर पिया जा सकता है।"
            )
        ),
        // 46. Amisulpride
        MedicineData(
            name = "Amisulpride (अमीसुलप्राइड)",
            generic = "Substituted Benzamide Antipsychotic (Selective D2/D3 Blocker)",
            category_en = "Psychiatric Drugs -> Antipsychotics",
            category_hi = "मनोचिकित्सा दवाएं -> एंटीसाइकोटिक्स",
            letter = "A",
            dosageForms = listOf("Tablet"),
            en = MedicineInfo(
                uses = "Acute and chronic schizophrenia characterized by positive (hallucinations) and negative (blunted affect) symptoms; postoperative nausea.",
                mechanism = "Selectively antagonizes presynaptic and postsynaptic dopamine D2 and D3 receptors in the limbic system, sparing striatal receptors.",
                sideEffects = "Hyperprolactinemia (galactorrhea, amenorrhea), extrapyramidal symptoms at high doses, insomnia, weight gain.",
                timing = "Take once daily for doses ≤ 300 mg; divide into twice daily for higher doses. Take before meals.",
                warnings = "Contraindicated in prolactin-dependent tumors (pituitary prolactinoma, breast cancer) and pheochromocytoma.",
                foodInteraction = "Take before meals with water. Avoid alcohol as it potentiates sedative and hypotensive effects."
            ),
            hi = MedicineInfo(
                uses = "सिजोफ्रेनिया के मरीजों में आवाजें सुनाई देने (Hallucinations), उदासी और मानसिक बिखराव के इलाज में।",
                mechanism = "यह दिमाग के लिम्बिक सिस्टम में डोपामाइन D2/D3 रिसेप्टर्स को संतुलित करता है।",
                sideEffects = "प्रोलैक्टिन हार्मोन बढ़ना (स्तनों से दूध जैसा स्राव), मासिक धर्म में बदलाव, नींद न आना।",
                timing = "भोजन से पहले पानी के साथ दिन में 1 या 2 बार डॉक्टर की सलाह से लें।",
                warnings = "प्रोलैक्टिन ट्यूमर या ब्रेस्ट कैंसर के इतिहास वाले मरीजों में इसका उपयोग न करें।",
                foodInteraction = "खाने से पहले लें। शराब का सेवन भूलकर भी न करें।"
            )
        ),
        // 47. Atarax 25 (Hydroxyzine)
        MedicineData(
            name = "Atarax 25 (एटैरैक्स - Hydroxyzine)",
            generic = "Hydroxyzine Hydrochloride (Anxiolytic Antihistamine)",
            category_en = "Respiratory & Allergy -> Antihistamines",
            category_hi = "श्वसन एवं एलर्जी -> एंटीहिस्टामिन",
            letter = "A",
            dosageForms = listOf("Tablet", "Syrup", "Drops"),
            en = MedicineInfo(
                uses = "Severe skin itching, eczema, chronic urticaria, dermatitis, and short-term anxiety or pre-operative sedation.",
                mechanism = "Potently blocks central and peripheral H1 receptors, suppressing pruritus and producing mild CNS calming.",
                sideEffects = "Drowsiness, dry mouth, dizziness, mild headache.",
                timing = "Take once at bedtime or 2-3 times daily as prescribed, with or without food.",
                warnings = "Avoid in QT interval prolongation, early pregnancy, and elderly patients prone to falls. Do not drive after dosing.",
                foodInteraction = "Avoid alcohol and other sedating drugs; increases daytime sedation."
            ),
            hi = MedicineInfo(
                uses = "त्वचा की गंभीर खुजली, एलर्जी, एक्जिमा, पित्ती और घबराहट व बेचैनी शांत करने में।",
                mechanism = "यह हिस्टामाइन रिसेप्टर्स को ब्लॉक कर तेज खुजली और मानसिक तनाव दोनों को कम करता है।",
                sideEffects = "नींद व सुस्ती आना, मुंह सूखना, चक्कर आना।",
                timing = "आमतौर पर रात को सोने से पहले या डॉक्टर के अनुसार दिन में 2-3 बार लें।",
                warnings = "दवा लेने के बाद वाहन न चलाएं। दिल की धड़कन (QT) की बीमारी में सावधानी बरतें।",
                foodInteraction = "शराब के साथ सेवन सख्त मना है।"
            )
        ),
        // 48. Amphotericin B
        MedicineData(
            name = "Amphotericin B (एम्फोटेरिसिन बी)",
            generic = "Polyene Antifungal (Liposomal / Deoxycholate)",
            category_en = "Anti-Infective Agents -> Antifungals",
            category_hi = "संक्रमण रोधी दवाएं -> फंगल रोधी",
            letter = "A",
            dosageForms = listOf("Injection"),
            en = MedicineInfo(
                uses = "Life-threatening systemic fungal infections: invasive aspergillosis, mucormycosis (black fungus), cryptococcal meningitis, and visceral leishmaniasis.",
                mechanism = "Binds to ergosterol in fungal cell membranes, forming transmembrane pores that cause leakage of intracellular ions (potassium, magnesium) and cell death.",
                sideEffects = "Infusion-related rigors, chills, high fever, severe nephrotoxicity, hypokalemia, hypomagnesemia.",
                timing = "Slow IV infusion over 2-6 hours. Liposomal formulation significantly reduces renal toxicity.",
                warnings = "Black Box Warning: Verify formulation carefully! Overdose of conventional deoxycholate can cause fatal cardiac arrest.",
                foodInteraction = "Pre-hydrate patient with 500-1000 mL normal saline IV before infusion to protect kidneys."
            ),
            hi = MedicineInfo(
                uses = "म्यूकोर्माइकोसिस (ब्लैक फंगस), जानलेवा फंगल मेनिनजाइटिस और शरीर में फैले गंभीर फंगस संक्रमण में।",
                mechanism = "यह फंगस की सुरक्षा दीवार में छेद करके उसे तुरंत नष्ट कर देता है।",
                sideEffects = "ड्रिप के दौरान कंपकंपी, तेज बुखार, किडनी को नुकसान, खून में पोटैशियम घटना।",
                timing = "अस्पताल में 2 से 4 घंटे की धीमी नस की ड्रिप द्वारा विशेष देखरेख में दिया जाता है।",
                warnings = "दवा देने से पहले और बाद में किडनी की सुरक्षा के लिए नॉर्मल सेलाइन ड्रिप चढ़ाना जरूरी है।",
                foodInteraction = "किडनी को सुरक्षित रखने के लिए मरीज को भरपूर पानी और तरल आहार दें।"
            )
        ),
        // 49. Ampicillin-Sulbactam
        MedicineData(
            name = "Ampicillin-Sulbactam (एम्पीसिलीन-सुलबैक्टम)",
            generic = "Aminopenicillin + Beta-Lactamase Inhibitor Combination",
            category_en = "Anti-Infective Agents -> Penicillin Combinations",
            category_hi = "संक्रमण रोधी दवाएं -> पेनिसिलिन कॉम्बिनेशन",
            letter = "A",
            dosageForms = listOf("Injection"),
            en = MedicineInfo(
                uses = "Intra-abdominal infections, gynecological infections, skin/soft tissue infections, and aspiration pneumonia.",
                mechanism = "Ampicillin inhibits bacterial cell wall synthesis; sulbactam irreversibly inactivates beta-lactamase enzymes, restoring ampicillin's spectrum against resistant organisms.",
                sideEffects = "Pain at injection site, diarrhea, elevated transaminases, hypersensitivity reactions.",
                timing = "Administered intravenously (IV) or intramuscularly (IM) every 6 to 8 hours.",
                warnings = "Contraindicated in individuals with a history of penicillin-induced cholestatic jaundice or hepatic impairment.",
                foodInteraction = "Injectable formulation; ensure adequate hydration to avoid crystalluria."
            ),
            hi = MedicineInfo(
                uses = "पेट की गंभीर सर्जरी के बाद इन्फेक्शन, फेफड़ों के इन्फेक्शन और जटिल घावों को सुखाने में।",
                mechanism = "सुलबैक्टम बैक्टीरिया के डिफेंस को तोड़ता है और एम्पीसिलीन बैक्टीरिया को खत्म करती है।",
                sideEffects = "इंजेक्शन की जगह दर्द, दस्त, एलर्जी, लिवर एंजाइम बढ़ना।",
                timing = "अस्पताल में नस में हर 6 से 8 घंटे के अंतराल पर लगाया जाता है।",
                warnings = "यदि कभी पेनिसिलिन से पीलिया या एलर्जी हुई हो तो इसका उपयोग न करें।",
                foodInteraction = "पर्याप्त पानी पिएं ताकि दवा आसानी से शरीर से निकल सके।"
            )
        ),
        // 50. Azithral 500 (Azithromycin Brand)
        MedicineData(
            name = "Azithral 500 (एज़िथ्रल 500)",
            generic = "Azithromycin 500 mg (Macrolide Antibiotic)",
            category_en = "Anti-Infective Agents -> Macrolides",
            category_hi = "संक्रमण रोधी दवाएं -> मैक्रोलाइड एंटीबायोटिक",
            letter = "A",
            dosageForms = listOf("Tablet", "Syrup", "Injection"),
            en = MedicineInfo(
                uses = "Throat infections, tonsillitis, bronchitis, community-acquired pneumonia, sinusitis, and typhoid.",
                mechanism = "Binds to the 50S ribosomal subunit of susceptible bacteria, blocking RNA-dependent protein synthesis.",
                sideEffects = "Mild abdominal cramping, nausea, loose stools, metallic taste.",
                timing = "Take once daily at the same time for 3 to 5 days, 1 hour before or 2 hours after meals.",
                warnings = "Use caution in severe liver disease or patients with QT prolongation arrhythmias.",
                foodInteraction = "Separate by 2 hours from aluminum/magnesium antacids to ensure peak blood concentration."
            ),
            hi = MedicineInfo(
                uses = "गले में दर्द, टॉन्सिल, खांसी/निमोनिया, साइनस और टाइफाइड के इलाज में प्रमुख एंटीबायोटिक।",
                mechanism = "यह बैक्टीरिया में प्रोटीन निर्माण को रोककर संक्रमण को 3 से 5 दिन में ठीक कर देता है।",
                sideEffects = "हल्का पेट दर्द, जी मिचलाना या पतले दस्त।",
                timing = "दिन में एक बार एक ही समय पर 3 या 5 दिन का पूरा कोर्स लें।",
                warnings = "लिवर की गंभीर बीमारी या अनियमित हार्टबीट वाले मरीज डॉक्टर की सलाह से लें।",
                foodInteraction = "एंटासिड (गैस के सिरप) के साथ न लें, दोनों में कम से कम 2 घंटे का अंतर रखें।"
            )
        )
    )
}
