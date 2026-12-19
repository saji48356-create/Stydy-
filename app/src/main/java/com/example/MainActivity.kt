package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.StudyTimerDialog
import com.example.ui.screens.FocusModeScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PlannerRoutineScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SubjectsScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.MainTab
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val profile by viewModel.profileFlow.collectAsStateWithLifecycle()
            val isDark = profile?.isDarkMode ?: false

            MyApplicationTheme(darkTheme = isDark) {
                MainAppScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun MainAppScreen(viewModel: MainViewModel) {
    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val profile by viewModel.profileFlow.collectAsStateWithLifecycle()
    val todayPlan by viewModel.todayPlanFlow.collectAsStateWithLifecycle()
    val todayMinutes by viewModel.todayStudyMinutesFlow.collectAsStateWithLifecycle()
    val progressList by viewModel.progressFlow.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarksFlow.collectAsStateWithLifecycle()

    val selectedSubject by viewModel.selectedSubject.collectAsStateWithLifecycle()
    val selectedChapterId by viewModel.selectedChapterId.collectAsStateWithLifecycle()

    val practiceSubjectId by viewModel.practiceSubjectId.collectAsStateWithLifecycle()
    val practiceType by viewModel.practiceType.collectAsStateWithLifecycle()
    val isTimedQuizActive by viewModel.isTimedQuizActive.collectAsStateWithLifecycle()
    val quizSelectedAnswers by viewModel.quizSelectedAnswers.collectAsStateWithLifecycle()
    val isQuizSubmitted by viewModel.isQuizSubmitted.collectAsStateWithLifecycle()

    val showTimerDialog by viewModel.showTimerDialog.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()

    val isFocusModeActive by viewModel.isFocusModeActive.collectAsStateWithLifecycle()
    val focusTaskTitle by viewModel.focusTaskTitle.collectAsStateWithLifecycle()
    val focusSubjectName by viewModel.focusSubjectName.collectAsStateWithLifecycle()
    val focusChapterName by viewModel.focusChapterName.collectAsStateWithLifecycle()
    val focusSecondsRemaining by viewModel.focusSecondsRemaining.collectAsStateWithLifecycle()
    val focusTotalMinutes by viewModel.focusTotalMinutes.collectAsStateWithLifecycle()
    val isFocusTimerRunning by viewModel.isFocusTimerRunning.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(statusMessage) {
        statusMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearStatusMessage()
        }
    }

    if (isFocusModeActive) {
        // Minimalist View: Disables distractions by blocking bottom nav and other UI interactions
        FocusModeScreen(
            viewModel = viewModel,
            taskTitle = focusTaskTitle,
            subjectName = focusSubjectName,
            chapterName = focusChapterName,
            secondsRemaining = focusSecondsRemaining,
            totalMinutes = focusTotalMinutes,
            isTimerRunning = isFocusTimerRunning
        )
    } else {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                AppBottomNavigationBar(
                    currentTab = currentTab,
                    onTabSelect = { viewModel.setTab(it) }
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (currentTab) {
                    MainTab.HOME -> {
                        HomeScreen(
                            viewModel = viewModel,
                            profile = profile,
                            todayPlan = todayPlan,
                            todayMinutes = todayMinutes ?: 0,
                            progressList = progressList
                        )
                    }
                    MainTab.SUBJECTS -> {
                        SubjectsScreen(
                            viewModel = viewModel,
                            selectedSubject = selectedSubject,
                            selectedChapterId = selectedChapterId,
                            progressList = progressList
                        )
                    }
                    MainTab.PRACTICE -> {
                        PracticeScreen(
                            viewModel = viewModel,
                            practiceSubjectId = practiceSubjectId,
                            practiceType = practiceType,
                            bookmarks = bookmarks,
                            quizSelectedAnswers = quizSelectedAnswers,
                            isQuizSubmitted = isQuizSubmitted,
                            isTimedQuizActive = isTimedQuizActive
                        )
                    }
                    MainTab.PLANNER -> {
                        PlannerRoutineScreen(
                            viewModel = viewModel,
                            profile = profile,
                            todayPlan = todayPlan
                        )
                    }
                    MainTab.PROFILE -> {
                        ProfileScreen(
                            viewModel = viewModel,
                            profile = profile,
                            progressList = progressList
                        )
                    }
                }

                if (showTimerDialog) {
                    StudyTimerDialog(
                        onDismiss = { viewModel.toggleTimerDialog(false) },
                        onSaveSession = { minutes ->
                            viewModel.logTimerSession(minutes)
                            viewModel.toggleTimerDialog(false)
                        },
                        onOpenFocusMode = { mins ->
                            viewModel.toggleTimerDialog(false)
                            viewModel.enterFocusMode(minutes = mins)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AppBottomNavigationBar(
    currentTab: MainTab,
    onTabSelect: (MainTab) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 6.dp,
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .testTag("bottom_nav_bar")
    ) {
        MainTab.entries.forEach { tab ->
            val isSelected = currentTab == tab
            val icon = when (tab) {
                MainTab.HOME -> Icons.Default.Home
                MainTab.SUBJECTS -> Icons.Default.Book
                MainTab.PRACTICE -> Icons.Default.Quiz
                MainTab.PLANNER -> Icons.Default.CalendarMonth
                MainTab.PROFILE -> Icons.Default.Person
            }

            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabSelect(tab) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = tab.titleBn,
                        modifier = Modifier.size(22.dp)
                    )
                },
                label = {
                    Text(
                        text = tab.titleBn,
                        fontSize = 11.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}
