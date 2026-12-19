package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.LocalMedicineDatabase
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Pharmexis", appName)
  }

  @Test
  fun `verify section A has exactly 50 real drugs`() {
    val drugsA = LocalMedicineDatabase.getMedicinesForLetter("A")
    assertEquals(50, drugsA.size)
  }

  @Test
  fun `verify all 26 letter catalogs A-Z have 50 real drugs each`() {
    for (ch in 'A'..'Z') {
      val list = LocalMedicineDatabase.getMedicinesForLetter(ch.toString())
      assertEquals("Letter $ch should have 50 drugs", 50, list.size)
      org.junit.Assert.assertTrue(
        "Letter $ch should not contain fake names",
        list.none { it.name.contains("xadryl", ignoreCase = true) }
      )
    }
    assertEquals(1300, LocalMedicineDatabase.localizedMedicineData.size)
  }
}
