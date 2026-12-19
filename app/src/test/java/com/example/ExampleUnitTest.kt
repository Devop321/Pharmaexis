package com.example

import com.example.data.LocalMedicineDatabase
import org.junit.Assert.*
import org.junit.Test

/**
 * Local unit tests verifying core Pharmexis pharmacology catalog integrity.
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun all_alphabet_sections_have_50_real_bilingual_medicines() {
    var total = 0
    for (ch in 'A'..'Z') {
      val letter = ch.toString()
      val list = LocalMedicineDatabase.getMedicinesForLetter(letter)
      assertEquals("Letter $letter must have exactly 50 drugs", 50, list.size)
      assertTrue(
        "All items in section $letter must have matching letter",
        list.all { it.letter == letter }
      )
      assertTrue(
        "No fake generated drug names allowed in section $letter",
        list.none { it.name.contains("xadryl", ignoreCase = true) }
      )
      assertTrue(
        "All drugs in section $letter must have bilingual uses/timing/warnings",
        list.all {
          it.name.isNotBlank() &&
            it.generic.isNotBlank() &&
            it.en.uses.isNotBlank() &&
            it.hi.uses.isNotBlank() &&
            it.dosageForms.isNotEmpty()
        }
      )
      total += list.size
    }
    assertEquals(1300, total)
    assertEquals(1300, LocalMedicineDatabase.localizedMedicineData.size)
  }

  @Test
  fun fast_ai_medicine_dto_parses_cleanly() {
    val json = """
      {"category":"Antibiotic","name":"Azithromycin","generic":"Azithromycin","dosageForms":["Tablet","Syrup"],"uses":"Treats bacterial respiratory infections.","mechanism":"Inhibits 50S bacterial ribosomal subunit.","sideEffects":"Nausea, mild stomach upset.","timing":"Once daily at same time.","warnings":"Use caution in liver disease.","foodInteraction":"Can be taken with or without food."}
    """.trimIndent()
    val dto = com.example.network.RetrofitClient.moshiInstance
      .adapter(com.example.network.FastAiMedicineDto::class.java)
      .fromJson(json)
    assertNotNull(dto)
    assertEquals("Azithromycin", dto?.name)
    assertEquals("Antibiotic", dto?.category)
    assertEquals(listOf("Tablet", "Syrup"), dto?.dosageForms)
  }
}
