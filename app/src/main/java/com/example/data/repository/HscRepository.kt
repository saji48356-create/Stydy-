package com.example.data.repository

import com.example.data.academic.AcademicDataProvider
import com.example.data.local.AppDatabase
import com.example.data.local.BookmarkEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.StudyPlanEntity
import com.example.data.local.StudySessionLogEntity
import com.example.data.local.TopicProgressEntity
import com.example.data.model.StreamType
import com.example.util.BengaliUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withContext
import java.util.Calendar

class HscRepository(private val db: AppDatabase) {

    private val profileDao = db.studentProfileDao()
    private val progressDao = db.topicProgressDao()
    private val planDao = db.studyPlanDao()
    private val logDao = db.studySessionLogDao()
    private val bookmarkDao = db.bookmarkDao()

    val profileFlow: Flow<StudentProfileEntity?> = profileDao.getProfileFlow()
    val allProgressFlow: Flow<List<TopicProgressEntity>> = progressDao.getAllProgressFlow()
    val bookmarksFlow: Flow<List<BookmarkEntity>> = bookmarkDao.getAllBookmarksFlow()

    suspend fun initDefaultProfileIfNeeded(): StudentProfileEntity = withContext(Dispatchers.IO) {
        val existing = profileDao.getProfile()
        if (existing != null) {
            existing
        } else {
            // Default HSC 2026 exam date (approx mid-2026)
            val cal = Calendar.getInstance().apply {
                set(2026, Calendar.JUNE, 15, 10, 0, 0)
            }
            val defaultProfile = StudentProfileEntity(
                id = 1,
                name = "তানভীর আহমেদ",
                stream = StreamType.SCIENCE.name,
                hscYear = 2026,
                examDateMillis = cal.timeInMillis,
                dailyStudyMinutes = 360,
                collegeStartTime = "08:00 AM",
                collegeEndTime = "01:30 PM",
                weakSubjectsCommaList = "physics_1,chemistry_1,higher_math_1",
                streakDays = 7,
                lastActiveDate = BengaliUtils.getTodayDateString(),
                isDarkMode = false,
                notificationsEnabled = true
            )
            profileDao.insertOrUpdate(defaultProfile)

            // Seed initial sample progress for a few chapters to make it immediately active
            val seedList = listOf(
                TopicProgressEntity("top_phy1_2_1", "physics_1", "ch_phy1_2", "COMPLETED", System.currentTimeMillis() - 86400000L * 2, 1, System.currentTimeMillis() + 86400000L),
                TopicProgressEntity("top_phy1_2_2", "physics_1", "ch_phy1_2", "STUDYING", System.currentTimeMillis(), 0, 0L),
                TopicProgressEntity("top_ict_3_1", "ict", "ch_ict_3", "COMPLETED", System.currentTimeMillis() - 86400000L * 4, 2, System.currentTimeMillis() - 1000L), // Due revision
                TopicProgressEntity("top_chem1_2_1", "chemistry_1", "ch_chem1_2", "STUDYING", System.currentTimeMillis(), 0, 0L)
            )
            progressDao.insertAll(seedList)

            // Seed today's study plan
            generateStudyPlan(BengaliUtils.getTodayDateString(), defaultProfile)
            defaultProfile
        }
    }

    suspend fun updateProfile(profile: StudentProfileEntity) = withContext(Dispatchers.IO) {
        profileDao.insertOrUpdate(profile)
    }

    suspend fun updateTopicStatus(
        topicId: String,
        subjectId: String,
        chapterId: String,
        status: String,
        notes: String = ""
    ) = withContext(Dispatchers.IO) {
        val existing = progressDao.getProgressForTopic(topicId)
        val now = System.currentTimeMillis()
        val oneDayMillis = 24 * 60 * 60 * 1000L

        val (newStage, nextRev) = if (status == "COMPLETED") {
            // Initiate spaced repetition: 1 day -> 3 days -> 7 days -> 14 days
            Pair(1, now + oneDayMillis)
        } else {
            Pair(existing?.revisionStage ?: 0, existing?.nextRevisionTimestamp ?: 0L)
        }

        val updated = TopicProgressEntity(
            topicId = topicId,
            subjectId = subjectId,
            chapterId = chapterId,
            status = status,
            lastStudiedTimestamp = now,
            revisionStage = newStage,
            nextRevisionTimestamp = nextRev,
            notes = if (notes.isNotBlank()) notes else (existing?.notes ?: "")
        )
        progressDao.upsert(updated)
    }

    suspend fun markRevisionDone(topicId: String) = withContext(Dispatchers.IO) {
        val item = progressDao.getProgressForTopic(topicId) ?: return@withContext
        val now = System.currentTimeMillis()
        val oneDayMillis = 24 * 60 * 60 * 1000L

        val nextStage = item.revisionStage + 1
        val nextIntervalDays = when (nextStage) {
            2 -> 3
            3 -> 7
            4 -> 14
            5 -> 30
            else -> 60
        }
        val nextTimestamp = if (nextStage > 5) 0L else now + (nextIntervalDays * oneDayMillis)

        val updated = item.copy(
            status = if (nextStage > 5) "COMPLETED" else "COMPLETED",
            revisionStage = nextStage,
            lastStudiedTimestamp = now,
            nextRevisionTimestamp = nextTimestamp
        )
        progressDao.upsert(updated)
    }

    fun getPlanForDate(dateString: String): Flow<List<StudyPlanEntity>> {
        return planDao.getPlanForDateFlow(dateString)
    }

    suspend fun setTaskCompleted(id: Long, completed: Boolean) = withContext(Dispatchers.IO) {
        planDao.setTaskCompleted(id, completed)
    }

    suspend fun generateStudyPlan(
        dateString: String,
        profile: StudentProfileEntity? = null
    ) = withContext(Dispatchers.IO) {
        val currentProfile = profile ?: profileDao.getProfile() ?: return@withContext
        val streamType = try {
            StreamType.valueOf(currentProfile.stream)
        } catch (_: Exception) {
            StreamType.SCIENCE
        }

        val availableSubjects = AcademicDataProvider.getSubjectsForStream(streamType)
        val weakSubjectIds = currentProfile.weakSubjectsCommaList.split(",").map { it.trim() }.filter { it.isNotEmpty() }

        // Pick high priority and weak subjects
        val prioritizedSubjects = availableSubjects.sortedByDescending { weakSubjectIds.contains(it.id) }

        val plans = mutableListOf<StudyPlanEntity>()

        // Generate 4-5 balanced slots based on college hours and available study time
        // Slot 1: Morning Focus (Before College/Coaching)
        val morningSub = prioritizedSubjects.firstOrNull { it.id.contains("phy") || it.id.contains("math") || it.id.contains("acc") } ?: prioritizedSubjects[0]
        val morningChapters = AcademicDataProvider.getChaptersForSubject(morningSub.id)
        val morningTopics = if (morningChapters.isNotEmpty()) AcademicDataProvider.getTopicsForChapter(morningChapters[0].id) else emptyList()
        val morningTopicTitle = morningTopics.firstOrNull()?.titleBn ?: "মৌলিক থিওরি ও সূত্রাবলি"

        plans.add(
            StudyPlanEntity(
                dateString = dateString,
                timeSlotStart = "০৬:৩০ AM",
                timeSlotEnd = "০৮:০০ AM",
                subjectId = morningSub.id,
                chapterNameBn = morningChapters.firstOrNull()?.nameBn ?: morningSub.nameBn,
                topicTitleBn = morningTopicTitle,
                durationMinutes = 90,
                sessionType = "READING",
                isCompleted = false
            )
        )

        // Slot 2: Afternoon Quick Review / ICT
        val afternoonSub = availableSubjects.find { it.id == "ict" } ?: availableSubjects.getOrNull(1) ?: prioritizedSubjects[0]
        val aftChapters = AcademicDataProvider.getChaptersForSubject(afternoonSub.id)
        val aftTopic = if (aftChapters.isNotEmpty()) AcademicDataProvider.getTopicsForChapter(aftChapters[0].id).firstOrNull()?.titleBn ?: "সংখ্যা পদ্ধতি রূপান্তর" else "বোর্ড প্রশ্ন সমাধান"
        plans.add(
            StudyPlanEntity(
                dateString = dateString,
                timeSlotStart = "০৩:৩০ PM",
                timeSlotEnd = "০৪:৩০ PM",
                subjectId = afternoonSub.id,
                chapterNameBn = aftChapters.firstOrNull()?.nameBn ?: afternoonSub.nameBn,
                topicTitleBn = aftTopic,
                durationMinutes = 60,
                sessionType = "PRACTICE",
                isCompleted = false
            )
        )

        // Slot 3: Evening Core Problem Solving / Weak Subject Drill
        val eveningSub = prioritizedSubjects.getOrNull(1) ?: prioritizedSubjects[0]
        val eveChapters = AcademicDataProvider.getChaptersForSubject(eveningSub.id)
        val eveTopic = if (eveChapters.isNotEmpty()) AcademicDataProvider.getTopicsForChapter(eveChapters[0].id).firstOrNull()?.titleBn ?: "গাণিতিক সমস্যাবলি ও অনুধাবন" else "অনুশীলনী সমাধান"
        plans.add(
            StudyPlanEntity(
                dateString = dateString,
                timeSlotStart = "০৬:০০ PM",
                timeSlotEnd = "০৭:৩০ PM",
                subjectId = eveningSub.id,
                chapterNameBn = eveChapters.firstOrNull()?.nameBn ?: eveningSub.nameBn,
                topicTitleBn = eveTopic,
                durationMinutes = 90,
                sessionType = "PROBLEM_SOLVING",
                isCompleted = false
            )
        )

        // Slot 4: Night Spaced Repetition Revision
        val nightSub = prioritizedSubjects.getOrNull(2) ?: prioritizedSubjects[0]
        val nightChapters = AcademicDataProvider.getChaptersForSubject(nightSub.id)
        plans.add(
            StudyPlanEntity(
                dateString = dateString,
                timeSlotStart = "০৮:১৫ PM",
                timeSlotEnd = "০৯:১৫ PM",
                subjectId = nightSub.id,
                chapterNameBn = nightChapters.firstOrNull()?.nameBn ?: nightSub.nameBn,
                topicTitleBn = "স্পেসড রিপিটেশন রিভিশন ও শর্ট নোট",
                durationMinutes = 60,
                sessionType = "REVISION",
                isCompleted = false
            )
        )

        // Slot 5: MCQ & Creative Mock Test
        plans.add(
            StudyPlanEntity(
                dateString = dateString,
                timeSlotStart = "০৯:৩০ PM",
                timeSlotEnd = "১০:৩০ PM",
                subjectId = morningSub.id,
                chapterNameBn = morningChapters.firstOrNull()?.nameBn ?: morningSub.nameBn,
                topicTitleBn = "টাইমড MCQ ও সৃজনশীল খসড়া টেস্ট",
                durationMinutes = 60,
                sessionType = "MCQ_PRACTICE",
                isCompleted = false
            )
        )

        planDao.deletePlanForDate(dateString)
        planDao.insertAll(plans)
    }

    suspend fun autoAdjustMissedTasks(todayDate: String): Int = withContext(Dispatchers.IO) {
        val missed = planDao.getMissedTasksBefore(todayDate)
        if (missed.isEmpty()) return@withContext 0

        // Reschedule missed tasks into today's schedule as catch-up items without breaking existing tasks
        val newCatchUpItems = missed.take(2).mapIndexed { index, oldTask ->
            StudyPlanEntity(
                dateString = todayDate,
                timeSlotStart = if (index == 0) "০৪:৪৫ PM" else "১০:৩৫ PM",
                timeSlotEnd = if (index == 0) "০৫:৩০ PM" else "১১:১৫ PM",
                subjectId = oldTask.subjectId,
                chapterNameBn = oldTask.chapterNameBn,
                topicTitleBn = "🔄 সমন্বিত পড়া: ${oldTask.topicTitleBn}",
                durationMinutes = 45,
                sessionType = oldTask.sessionType,
                isCompleted = false,
                isMissed = false
            )
        }
        planDao.insertAll(newCatchUpItems)
        newCatchUpItems.size
    }

    suspend fun logStudySession(subjectId: String, minutes: Int) = withContext(Dispatchers.IO) {
        val today = BengaliUtils.getTodayDateString()
        logDao.insert(
            StudySessionLogEntity(
                dateString = today,
                subjectId = subjectId,
                durationMinutes = minutes
            )
        )

        // Update streak
        val profile = profileDao.getProfile()
        if (profile != null) {
            val lastDate = profile.lastActiveDate
            val newStreak = if (lastDate == today) {
                profile.streakDays
            } else {
                profile.streakDays + 1
            }
            profileDao.insertOrUpdate(
                profile.copy(
                    streakDays = newStreak,
                    lastActiveDate = today
                )
            )
        }
    }

    fun getTotalMinutesTodayFlow(todayDate: String): Flow<Int?> = logDao.getTotalMinutesForDateFlow(todayDate)

    suspend fun toggleBookmark(questionId: String, subjectId: String, chapterId: String) = withContext(Dispatchers.IO) {
        val currentBookmarks = bookmarkDao.getAllBookmarksFlow().firstOrNull() ?: emptyList()
        val exists = currentBookmarks.any { it.questionId == questionId }
        if (exists) {
            bookmarkDao.removeBookmark(questionId)
        } else {
            bookmarkDao.insertBookmark(
                BookmarkEntity(questionId = questionId, subjectId = subjectId, chapterId = chapterId)
            )
        }
    }
}
