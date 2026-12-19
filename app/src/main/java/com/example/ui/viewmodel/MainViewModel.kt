package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.academic.AcademicDataProvider
import com.example.data.academic.PracticeDataProvider
import com.example.data.local.AppDatabase
import com.example.data.local.BookmarkEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.StudyPlanEntity
import com.example.data.local.TopicProgressEntity
import com.example.data.model.PracticeQuestion
import com.example.data.model.QuestionType
import com.example.data.model.StreamType
import com.example.data.model.Subject
import com.example.data.repository.HscRepository
import com.example.notification.StudyNotificationHelper
import com.example.util.BengaliUtils
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class MainTab(val titleBn: String, val iconEmoji: String) {
    HOME("হোম", "🏠"),
    SUBJECTS("বিষয়সমূহ", "📚"),
    PRACTICE("প্র্যাকটিস", "📝"),
    PLANNER("প্ল্যানার", "📅"),
    PROFILE("প্রোফাইল", "👤")
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = HscRepository(AppDatabase.getDatabase(application))
    private val notificationHelper = StudyNotificationHelper(application)

    val profileFlow: StateFlow<StudentProfileEntity?> = repository.profileFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val progressFlow: StateFlow<List<TopicProgressEntity>> = repository.allProgressFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarksFlow: StateFlow<List<BookmarkEntity>> = repository.bookmarksFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _todayDate = MutableStateFlow(BengaliUtils.getTodayDateString())
    val todayDate: StateFlow<String> = _todayDate.asStateFlow()

    private val _currentTab = MutableStateFlow(MainTab.HOME)
    val currentTab: StateFlow<MainTab> = _currentTab.asStateFlow()

    // Sub-screen navigation states
    private val _selectedSubject = MutableStateFlow<Subject?>(null)
    val selectedSubject: StateFlow<Subject?> = _selectedSubject.asStateFlow()

    private val _selectedChapterId = MutableStateFlow<String?>(null)
    val selectedChapterId: StateFlow<String?> = _selectedChapterId.asStateFlow()

    // Today's Study Plan Flow
    val todayPlanFlow: StateFlow<List<StudyPlanEntity>> = repository.getPlanForDate(BengaliUtils.getTodayDateString())
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val todayStudyMinutesFlow: StateFlow<Int?> = repository.getTotalMinutesTodayFlow(BengaliUtils.getTodayDateString())
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // Practice / Quiz State
    private val _practiceSubjectId = MutableStateFlow<String?>(null)
    val practiceSubjectId: StateFlow<String?> = _practiceSubjectId.asStateFlow()

    private val _practiceType = MutableStateFlow(QuestionType.MCQ)
    val practiceType: StateFlow<QuestionType> = _practiceType.asStateFlow()

    private val _isTimedQuizActive = MutableStateFlow(false)
    val isTimedQuizActive: StateFlow<Boolean> = _isTimedQuizActive.asStateFlow()

    private val _quizSelectedAnswers = MutableStateFlow<Map<String, Int>>(emptyMap())
    val quizSelectedAnswers: StateFlow<Map<String, Int>> = _quizSelectedAnswers.asStateFlow()

    private val _isQuizSubmitted = MutableStateFlow(false)
    val isQuizSubmitted: StateFlow<Boolean> = _isQuizSubmitted.asStateFlow()

    // Timer Sheet State
    private val _showTimerDialog = MutableStateFlow(false)
    val showTimerDialog: StateFlow<Boolean> = _showTimerDialog.asStateFlow()

    // Status Message / Snackbar
    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    // Focus Mode State (Minimalist Distraction-Free Study Session)
    private val _isFocusModeActive = MutableStateFlow(false)
    val isFocusModeActive: StateFlow<Boolean> = _isFocusModeActive.asStateFlow()

    private val _focusTaskTitle = MutableStateFlow("ভেক্টর লব্ধি ও সামান্তরিক সূত্র সমাধান")
    val focusTaskTitle: StateFlow<String> = _focusTaskTitle.asStateFlow()

    private val _focusSubjectName = MutableStateFlow("পদার্থবিজ্ঞান ১ম পত্র")
    val focusSubjectName: StateFlow<String> = _focusSubjectName.asStateFlow()

    private val _focusChapterName = MutableStateFlow("অধ্যায় ২: ভেক্টর")
    val focusChapterName: StateFlow<String> = _focusChapterName.asStateFlow()

    private val _focusSubjectId = MutableStateFlow("physics_1")
    val focusSubjectId: StateFlow<String> = _focusSubjectId.asStateFlow()

    private val _focusTotalMinutes = MutableStateFlow(25)
    val focusTotalMinutes: StateFlow<Int> = _focusTotalMinutes.asStateFlow()

    private val _focusSecondsRemaining = MutableStateFlow(25 * 60)
    val focusSecondsRemaining: StateFlow<Int> = _focusSecondsRemaining.asStateFlow()

    private val _isFocusTimerRunning = MutableStateFlow(false)
    val isFocusTimerRunning: StateFlow<Boolean> = _isFocusTimerRunning.asStateFlow()

    private var _focusTaskId: Long? = null
    private var focusTimerJob: Job? = null

    init {
        viewModelScope.launch {
            repository.initDefaultProfileIfNeeded()
        }
    }

    fun setTab(tab: MainTab) {
        _currentTab.value = tab
        if (tab != MainTab.SUBJECTS) {
            _selectedSubject.value = null
            _selectedChapterId.value = null
        }
    }

    fun selectSubject(subject: Subject?) {
        _selectedSubject.value = subject
        _selectedChapterId.value = null
    }

    fun selectChapter(chapterId: String?) {
        _selectedChapterId.value = chapterId
    }

    fun toggleTaskComplete(id: Long, isCompleted: Boolean) {
        viewModelScope.launch {
            repository.setTaskCompleted(id, isCompleted)
            if (isCompleted) {
                _statusMessage.value = "পড়া সম্পন্ন হয়েছে! দারুণ অগ্রগতি! 🎯"
            }
        }
    }

    fun updateTopicStatus(topicId: String, subjectId: String, chapterId: String, status: String, notes: String = "") {
        viewModelScope.launch {
            repository.updateTopicStatus(topicId, subjectId, chapterId, status, notes)
            _statusMessage.value = "টপিক স্ট্যাটাস আপডেট হয়েছে!"
        }
    }

    fun markRevisionDone(topicId: String) {
        viewModelScope.launch {
            repository.markRevisionDone(topicId)
            _statusMessage.value = "স্মার্ট রিভিশন সম্পন্ন! পরবর্তী রিভিশন শিডিউল করা হয়েছে। 🔄"
        }
    }

    fun autoAdjustMissedTasks() {
        viewModelScope.launch {
            val count = repository.autoAdjustMissedTasks(_todayDate.value)
            _statusMessage.value = if (count > 0) {
                "$count টি মিসড পড়া আজকের রুটিনে সমন্বয় করা হয়েছে! 🔄"
            } else {
                "কোনো মিসড পড়া নেই! আপনার রুটিন একদম আপ-টু-ডেট। ✨"
            }
        }
    }

    fun regeneratePlan() {
        viewModelScope.launch {
            repository.generateStudyPlan(_todayDate.value, profileFlow.value)
            _statusMessage.value = "নতুন রুটিন প্রস্তুত করা হয়েছে! 📋"
        }
    }

    fun logTimerSession(minutes: Int, subjectId: String = "physics_1") {
        viewModelScope.launch {
            repository.logStudySession(subjectId, minutes)
            _statusMessage.value = "${BengaliUtils.formatMinutesBn(minutes)} পড়া স্টাডি লগে যুক্ত হয়েছে! 🔥"
        }
    }

    fun toggleTimerDialog(show: Boolean) {
        _showTimerDialog.value = show
    }

    fun toggleBookmark(questionId: String, subjectId: String, chapterId: String) {
        viewModelScope.launch {
            repository.toggleBookmark(questionId, subjectId, chapterId)
        }
    }

    fun setPracticeSubject(subjectId: String?) {
        _practiceSubjectId.value = subjectId
        resetQuiz()
    }

    fun setPracticeType(type: QuestionType) {
        _practiceType.value = type
        resetQuiz()
    }

    fun selectQuizAnswer(questionId: String, optionIndex: Int) {
        val map = _quizSelectedAnswers.value.toMutableMap()
        map[questionId] = optionIndex
        _quizSelectedAnswers.value = map
    }

    fun startTimedQuiz() {
        _isTimedQuizActive.value = true
        _isQuizSubmitted.value = false
        _quizSelectedAnswers.value = emptyMap()
    }

    fun submitQuiz() {
        _isQuizSubmitted.value = true
    }

    fun resetQuiz() {
        _isTimedQuizActive.value = false
        _isQuizSubmitted.value = false
        _quizSelectedAnswers.value = emptyMap()
    }

    fun updateProfile(
        name: String,
        stream: String,
        hscYear: Int,
        studyHours: Int,
        collegeStart: String,
        collegeEnd: String,
        weakSubjectsComma: String
    ) {
        viewModelScope.launch {
            val current = profileFlow.value ?: return@launch
            val updated = current.copy(
                name = name,
                stream = stream,
                hscYear = hscYear,
                dailyStudyMinutes = studyHours * 60,
                collegeStartTime = collegeStart,
                collegeEndTime = collegeEnd,
                weakSubjectsCommaList = weakSubjectsComma
            )
            repository.updateProfile(updated)
            repository.generateStudyPlan(_todayDate.value, updated)
            _statusMessage.value = "প্রোফাইল ও রুটিন সফলভাবে আপডেট করা হয়েছে!"
        }
    }

    fun toggleDarkMode(isDark: Boolean) {
        viewModelScope.launch {
            val current = profileFlow.value ?: return@launch
            repository.updateProfile(current.copy(isDarkMode = isDark))
        }
    }

    fun sendTestReminder() {
        notificationHelper.sendStudyAlarm(
            "📚 HSC পড়ার সময় হয়েছে!",
            "আজকের প্ল্যান অনুযায়ী পদার্থবিজ্ঞান ১ম পত্রের 'ভেক্টর লব্ধি ও সামান্তরিক সূত্র' পড়ার সময় হয়েছে।"
        )
        _statusMessage.value = "রিমাইন্ডার নোটিফিকেশন পাঠানো হয়েছে!"
    }

    fun enterFocusMode(
        task: StudyPlanEntity? = null,
        customSubject: String = "পদার্থবিজ্ঞান ১ম পত্র",
        customChapter: String = "অধ্যায় ২: ভেক্টর",
        customTask: String = "নিবিড় একাগ্রতায় অধ্যায়ন ও সূত্রাবলী সমাধান",
        subjectId: String = "physics_1",
        minutes: Int = 25
    ) {
        _isFocusModeActive.value = true
        _focusTaskId = task?.id
        _focusSubjectId.value = task?.subjectId ?: subjectId
        _focusTaskTitle.value = task?.topicTitleBn ?: customTask
        _focusChapterName.value = task?.chapterNameBn ?: customChapter
        val sub = AcademicDataProvider.allSubjects.find { it.id == (task?.subjectId ?: subjectId) }
        _focusSubjectName.value = sub?.nameBn ?: customSubject
        val initialMins = if (task != null && task.durationMinutes > 0) task.durationMinutes else minutes
        _focusTotalMinutes.value = initialMins
        _focusSecondsRemaining.value = initialMins * 60
        _isFocusTimerRunning.value = true
        startFocusTimerTicker()
    }

    fun setFocusMinutes(minutes: Int) {
        _focusTotalMinutes.value = minutes
        _focusSecondsRemaining.value = minutes * 60
        _isFocusTimerRunning.value = false
        focusTimerJob?.cancel()
    }

    fun toggleFocusTimer() {
        if (_isFocusTimerRunning.value) {
            _isFocusTimerRunning.value = false
            focusTimerJob?.cancel()
        } else {
            _isFocusTimerRunning.value = true
            startFocusTimerTicker()
        }
    }

    fun resetFocusTimer() {
        _isFocusTimerRunning.value = false
        focusTimerJob?.cancel()
        _focusSecondsRemaining.value = _focusTotalMinutes.value * 60
    }

    private fun startFocusTimerTicker() {
        focusTimerJob?.cancel()
        focusTimerJob = viewModelScope.launch {
            while (_isFocusTimerRunning.value && _focusSecondsRemaining.value > 0) {
                delay(1000L)
                _focusSecondsRemaining.value -= 1
            }
            if (_focusSecondsRemaining.value <= 0) {
                _isFocusTimerRunning.value = false
                completeFocusSession()
            }
        }
    }

    fun completeFocusSession() {
        val totalSecs = _focusTotalMinutes.value * 60
        val elapsedSecs = totalSecs - _focusSecondsRemaining.value
        val loggedMinutes = (elapsedSecs / 60).coerceAtLeast(1)

        viewModelScope.launch {
            repository.logStudySession(_focusSubjectId.value, loggedMinutes)
            _focusTaskId?.let { taskId ->
                repository.setTaskCompleted(taskId, true)
            }
            notificationHelper.sendStudyAlarm(
                "🎉 ফোকাস সেশন সফলভাবে সম্পন্ন!",
                "${BengaliUtils.formatMinutesBn(loggedMinutes)} গভীর মনোযোগে পড়াশোনা স্টাডি লগে যুক্ত হয়েছে।"
            )
            _statusMessage.value = "দারুণ! ${BengaliUtils.formatMinutesBn(loggedMinutes)} পড়া সম্পন্ন হয়েছে! 🎯"
            exitFocusMode()
        }
    }

    fun exitFocusMode() {
        _isFocusTimerRunning.value = false
        focusTimerJob?.cancel()
        _isFocusModeActive.value = false
        _focusTaskId = null
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }
}
