package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_profile")
data class StudentProfileEntity(
    @PrimaryKey val id: Int = 1,
    val name: String = "HSC পরীক্ষার্থী",
    val stream: String = "SCIENCE", // SCIENCE, COMMERCE, HUMANITIES
    val hscYear: Int = 2026,
    val examDateMillis: Long = 1780272000000L, // approximate future HSC date
    val dailyStudyMinutes: Int = 360, // 6 hours default
    val collegeStartTime: String = "08:30 AM",
    val collegeEndTime: String = "01:30 PM",
    val weakSubjectsCommaList: String = "physics_1,chemistry_1",
    val streakDays: Int = 5,
    val lastActiveDate: String = "",
    val isDarkMode: Boolean = false,
    val notificationsEnabled: Boolean = true
)

@Entity(tableName = "topic_progress")
data class TopicProgressEntity(
    @PrimaryKey val topicId: String,
    val subjectId: String,
    val chapterId: String,
    val status: String = "NOT_STARTED", // NOT_STARTED, STUDYING, COMPLETED, REVISION_DUE
    val lastStudiedTimestamp: Long = 0L,
    val revisionStage: Int = 0, // 0: None, 1: 1 Day, 2: 3 Days, 3: 7 Days, 4: 14 Days, 5: Mastered
    val nextRevisionTimestamp: Long = 0L,
    val notes: String = ""
)

@Entity(tableName = "study_plan")
data class StudyPlanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val dateString: String, // YYYY-MM-DD
    val timeSlotStart: String,
    val timeSlotEnd: String,
    val subjectId: String,
    val chapterNameBn: String,
    val topicTitleBn: String,
    val durationMinutes: Int,
    val sessionType: String = "READING", // READING, PROBLEM_SOLVING, REVISION, MCQ_PRACTICE
    val isCompleted: Boolean = false,
    val isMissed: Boolean = false
)

@Entity(tableName = "study_session_log")
data class StudySessionLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val dateString: String,
    val subjectId: String,
    val durationMinutes: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarked_questions")
data class BookmarkEntity(
    @PrimaryKey val questionId: String,
    val subjectId: String,
    val chapterId: String,
    val timestamp: Long = System.currentTimeMillis()
)
