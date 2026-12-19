package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentProfileDao {
    @Query("SELECT * FROM student_profile WHERE id = 1 LIMIT 1")
    fun getProfileFlow(): Flow<StudentProfileEntity?>

    @Query("SELECT * FROM student_profile WHERE id = 1 LIMIT 1")
    suspend fun getProfile(): StudentProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(profile: StudentProfileEntity)
}

@Dao
interface TopicProgressDao {
    @Query("SELECT * FROM topic_progress")
    fun getAllProgressFlow(): Flow<List<TopicProgressEntity>>

    @Query("SELECT * FROM topic_progress WHERE subjectId = :subjectId")
    fun getProgressBySubjectFlow(subjectId: String): Flow<List<TopicProgressEntity>>

    @Query("SELECT * FROM topic_progress WHERE topicId = :topicId LIMIT 1")
    suspend fun getProgressForTopic(topicId: String): TopicProgressEntity?

    @Query("SELECT * FROM topic_progress WHERE status = 'REVISION_DUE' OR nextRevisionTimestamp > 0")
    fun getRevisionQueueFlow(): Flow<List<TopicProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: TopicProgressEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(list: List<TopicProgressEntity>)
}

@Dao
interface StudyPlanDao {
    @Query("SELECT * FROM study_plan WHERE dateString = :dateString ORDER BY id ASC")
    fun getPlanForDateFlow(dateString: String): Flow<List<StudyPlanEntity>>

    @Query("SELECT * FROM study_plan WHERE isCompleted = 0 AND dateString < :todayDate")
    suspend fun getMissedTasksBefore(todayDate: String): List<StudyPlanEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(plans: List<StudyPlanEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(plan: StudyPlanEntity)

    @Update
    suspend fun update(plan: StudyPlanEntity)

    @Query("UPDATE study_plan SET isCompleted = :completed WHERE id = :id")
    suspend fun setTaskCompleted(id: Long, completed: Boolean)

    @Query("DELETE FROM study_plan WHERE dateString = :dateString")
    suspend fun deletePlanForDate(dateString: String)
}

@Dao
interface StudySessionLogDao {
    @Query("SELECT * FROM study_session_log WHERE dateString = :dateString")
    fun getLogsForDateFlow(dateString: String): Flow<List<StudySessionLogEntity>>

    @Query("SELECT SUM(durationMinutes) FROM study_session_log WHERE dateString = :dateString")
    fun getTotalMinutesForDateFlow(dateString: String): Flow<Int?>

    @Query("SELECT * FROM study_session_log ORDER BY timestamp DESC LIMIT 50")
    fun getRecentLogsFlow(): Flow<List<StudySessionLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: StudySessionLogEntity)
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarked_questions")
    fun getAllBookmarksFlow(): Flow<List<BookmarkEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarked_questions WHERE questionId = :questionId)")
    fun isBookmarkedFlow(questionId: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarked_questions WHERE questionId = :questionId")
    suspend fun removeBookmark(questionId: String)
}
