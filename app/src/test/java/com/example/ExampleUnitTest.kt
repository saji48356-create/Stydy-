package com.example

import com.example.util.BengaliUtils
import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }

  @Test
  fun bengaliUtils_digitConversion() {
    assertEquals("১২৩৪৫", BengaliUtils.toBn("12345"))
    assertEquals("০", BengaliUtils.toBn(0))
    assertEquals("২৫", BengaliUtils.toBn(25))
  }

  @Test
  fun bengaliUtils_formatMinutes() {
    assertEquals("২৫ মিনিট", BengaliUtils.formatMinutesBn(25))
    assertEquals("১ ঘণ্টা", BengaliUtils.formatMinutesBn(60))
    assertEquals("১ ঘণ্টা ৩০ মিনিট", BengaliUtils.formatMinutesBn(90))
  }
}

