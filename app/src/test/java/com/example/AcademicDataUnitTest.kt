package com.example

import com.example.data.academic.AcademicDataProvider
import com.example.data.academic.PracticeDataProvider
import com.example.data.model.StreamType
import com.example.util.BengaliUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AcademicDataUnitTest {

    @Test
    fun testBengaliNumberConversion() {
        assertEquals("১২৩৪৫", BengaliUtils.toBn("12345"))
        assertEquals("০", BengaliUtils.toBn(0))
        assertEquals("১০০", BengaliUtils.toBn(100))
    }

    @Test
    fun testMinutesFormattingBn() {
        assertEquals("৪৫ মিনিট", BengaliUtils.formatMinutesBn(45))
        assertEquals("১ ঘণ্টা", BengaliUtils.formatMinutesBn(60))
        assertEquals("১ ঘণ্টা ৩০ মিনিট", BengaliUtils.formatMinutesBn(90))
    }

    @Test
    fun testScienceSubjectsAvailable() {
        val scienceSubjects = AcademicDataProvider.getSubjectsForStream(StreamType.SCIENCE)
        assertTrue(scienceSubjects.any { it.id == "physics_1" })
        assertTrue(scienceSubjects.any { it.id == "chemistry_1" })
        assertTrue(scienceSubjects.any { it.id == "higher_math_1" })
        assertTrue(scienceSubjects.any { it.id == "ict" })
    }

    @Test
    fun testCommerceSubjectsAvailable() {
        val commerceSubjects = AcademicDataProvider.getSubjectsForStream(StreamType.COMMERCE)
        assertTrue(commerceSubjects.any { it.id == "accounting_1" })
        assertTrue(commerceSubjects.any { it.id == "business_org_1" })
        assertTrue(commerceSubjects.any { it.id == "ict" })
    }

    @Test
    fun testHumanitiesSubjectsAvailable() {
        val humanitiesSubjects = AcademicDataProvider.getSubjectsForStream(StreamType.HUMANITIES)
        assertTrue(humanitiesSubjects.any { it.id == "civics_1" })
        assertTrue(humanitiesSubjects.any { it.id == "ict" })
    }

    @Test
    fun testPracticeQuestionsAvailable() {
        val mcqList = PracticeDataProvider.getQuestions(type = com.example.data.model.QuestionType.MCQ)
        assertTrue(mcqList.isNotEmpty())
        val firstMcq = mcqList[0]
        assertNotNull(firstMcq.options)
        assertNotNull(firstMcq.correctOptionIndex)
    }
}
