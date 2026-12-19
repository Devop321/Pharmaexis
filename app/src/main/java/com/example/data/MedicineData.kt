package com.example.data

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class MedicineInfo(
    val uses: String,
    val mechanism: String,
    val sideEffects: String,
    val timing: String,
    val warnings: String,
    val foodInteraction: String
)

@JsonClass(generateAdapter = true)
data class MedicineData(
    val name: String,
    val generic: String,
    val category_en: String,
    val category_hi: String,
    val letter: String,
    val dosageForms: List<String> = listOf("Tablet"),
    val en: MedicineInfo,
    val hi: MedicineInfo
)
