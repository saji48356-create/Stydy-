package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        StudentProfileEntity::class,
        TopicProgressEntity::class,
        StudyPlanEntity::class,
        StudySessionLogEntity::class,
        BookmarkEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentProfileDao(): StudentProfileDao
    abstract fun topicProgressDao(): TopicProgressDao
    abstract fun studyPlanDao(): StudyPlanDao
    abstract fun studySessionLogDao(): StudySessionLogDao
    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "hsc_study_database.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
