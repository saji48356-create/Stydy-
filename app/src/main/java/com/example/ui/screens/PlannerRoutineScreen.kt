package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoMode
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.academic.AcademicDataProvider
import com.example.data.local.StudentProfileEntity
import com.example.data.local.StudyPlanEntity
import com.example.ui.components.SectionHeader
import com.example.ui.viewmodel.MainViewModel
import com.example.util.BengaliUtils

@Composable
fun PlannerRoutineScreen(
    viewModel: MainViewModel,
    profile: StudentProfileEntity?,
    todayPlan: List<StudyPlanEntity>,
    modifier: Modifier = Modifier
) {
    var selectedViewMode by remember { mutableIntStateOf(0) } // 0: Daily Timetable, 1: Weekly Breakdown
    var showCustomizeDialog by remember { mutableStateOf(false) }

    val daysOfWeek = listOf("শনিবার", "রবিবার", "সোমবার", "মঙ্গলবার", "বুধবার", "বৃহস্পতিবার", "শুক্রবার")
    var selectedDayIndex by remember { mutableIntStateOf(2) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Screen Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "📅 স্মার্ট স্টাডি প্ল্যানার",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "“আজ কী পড়ব?” — সময়ভিত্তিক স্পষ্ট রুটিন",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = { showCustomizeDialog = true }) {
                Icon(
                    imageVector = Icons.Default.EditCalendar,
                    contentDescription = "Customize",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        // View Mode Switcher
        TabRow(
            selectedTabIndex = selectedViewMode,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        ) {
            Tab(
                selected = selectedViewMode == 0,
                onClick = { selectedViewMode = 0 },
                text = { Text("দৈনিক টাইমটেবিল", fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = selectedViewMode == 1,
                onClick = { selectedViewMode = 1 },
                text = { Text("সাপ্তাহিক ও মাসিক ওভারভিউ", fontWeight = FontWeight.Bold) }
            )
        }

        if (selectedViewMode == 0) {
            // Daily View
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                // College / Coaching Banner
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = Color(0xFFDBEAFE),
                                modifier = Modifier.size(40.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.School,
                                        contentDescription = "College",
                                        tint = Color(0xFF2563EB),
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "কলেজ ও কোচিং সময়সূচি",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF1E40AF)
                                )
                                Text(
                                    text = "${profile?.collegeStartTime ?: "০৮:০০ AM"} থেকে ${profile?.collegeEndTime ?: "০১:৩০ PM"}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E3A8A)
                                )
                            }
                            TextButton(onClick = { showCustomizeDialog = true }) {
                                Text("পরিবর্তন", fontSize = 11.sp, color = Color(0xFF2563EB))
                            }
                        }
                    }
                }

                // Auto-Adjust Missed Tasks Action Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0FDF4))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "🔄 মিসড পড়া স্বয়ংক্রিয় সমন্বয়",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF166534)
                                )
                                Text(
                                    text = "কোনো টাস্ক মিস হলে রুটিন না ভেঙে পরবর্তী সময়ে অ্যাডজাস্ট হবে",
                                    fontSize = 11.sp,
                                    color = Color(0xFF15803D)
                                )
                            }

                            Button(
                                onClick = { viewModel.autoAdjustMissedTasks() },
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A))
                            ) {
                                Text("অ্যাডজাস্ট", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                item {
                    SectionHeader(
                        title = "⏰ আজকের সম্পূর্ণ সময়সূচি",
                        actionText = "নতুন করে সাজান",
                        onActionClick = { viewModel.regeneratePlan() }
                    )
                }

                if (todayPlan.isEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(text = "কোনো শিডিউল পাওয়া যায়নি", fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(6.dp))
                                Button(onClick = { viewModel.regeneratePlan() }) {
                                    Text("স্মার্ট রুটিন তৈরি করুন")
                                }
                            }
                        }
                    }
                } else {
                    items(todayPlan, key = { it.id }) { task ->
                        PlannerSlotCard(
                            task = task,
                            onToggleComplete = { viewModel.toggleTaskComplete(task.id, !task.isCompleted) },
                            onStartTimer = { viewModel.toggleTimerDialog(true) },
                            onStartFocus = { viewModel.enterFocusMode(task = task) }
                        )
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(96.dp))
                }
            }
        } else {
            // Weekly Breakdown View
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    Text(
                        text = "সাপ্তাহিক বিষয় বন্টন চক্র",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(daysOfWeek.indices.toList()) { index ->
                            val isSel = selectedDayIndex == index
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { selectedDayIndex = index }
                            ) {
                                Text(
                                    text = daysOfWeek[index],
                                    fontSize = 12.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "${daysOfWeek[selectedDayIndex]}-এর নির্ধারিত ফোকাস:",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            WeeklyDayScheduleItem("🌅 সকাল (০৬:৩০ - ০৮:০০ AM)", "পদার্থবিজ্ঞান ১ম পত্র • ভেক্টর থিওরি ও সূত্র")
                            WeeklyDayScheduleItem("🏫 দুপুর (০৮:৩০ - ০১:৩০ PM)", "কলেজ / ক্লাস / ল্যাব সেশন")
                            WeeklyDayScheduleItem("💻 বিকেল (০৩:৩০ - ০৪:৩০ PM)", "তথ্য ও যোগাযোগ প্রযুক্তি (ICT) • ৩য় অধ্যায়")
                            WeeklyDayScheduleItem("✏️ সন্ধ্যা (০৬:০০ - ০৭:৩০ PM)", "উচ্চতর গণিত ১ম পত্র • ম্যাট্রিক্স ও সরলরেখা সমস্যা")
                            WeeklyDayScheduleItem("🔄 রাত (০৮:১৫ - ০৯:১৫ PM)", "রসায়ন ১ম পত্র • গুণগত রসায়ন স্পেসড রিভিশন")
                            WeeklyDayScheduleItem("📝 শেষ রাত (০৯:৩০ - ১০:৩০ PM)", "টাইমড MCQ প্র্যাকটিস ও বোর্ড মডেল টেস্ট")
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "💡 স্মার্ট প্ল্যানিং পরামর্শ:",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF92400E)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "প্রতিদিন রাতে ঘুমানোর পূর্বে পরবর্তী দিনের ৩টি প্রধান লক্ষ্য চিহ্নিত করুন। কোনো কারণে দিনের কোনো স্লটে পড়তে না পারলে 'মিসড পড়া সমন্বয়' চেপে রুটিন রিফ্রেশ করে নিন।",
                                fontSize = 12.sp,
                                lineHeight = 18.sp,
                                color = Color(0xFF78350F)
                            )
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(96.dp))
                }
            }
        }
    }

    // Routine Customizer Dialog
    if (showCustomizeDialog) {
        RoutineCustomizerDialog(
            currentProfile = profile,
            onDismiss = { showCustomizeDialog = false },
            onSave = { studyHours, collegeStart, collegeEnd ->
                val current = profile ?: return@RoutineCustomizerDialog
                viewModel.updateProfile(
                    name = current.name,
                    stream = current.stream,
                    hscYear = current.hscYear,
                    studyHours = studyHours,
                    collegeStart = collegeStart,
                    collegeEnd = collegeEnd,
                    weakSubjectsComma = current.weakSubjectsCommaList
                )
                showCustomizeDialog = false
            }
        )
    }
}

@Composable
fun WeeklyDayScheduleItem(timeSlot: String, content: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(
            text = timeSlot,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = content,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun PlannerSlotCard(
    task: StudyPlanEntity,
    onToggleComplete: () -> Unit,
    onStartTimer: () -> Unit,
    onStartFocus: (() -> Unit)? = null
) {
    val subject = AcademicDataProvider.allSubjects.find { it.id == task.subjectId }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (task.isCompleted)
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            else
                MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (task.isCompleted) 0.dp else 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Time Badge Column
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.width(76.dp)
            ) {
                Text(
                    text = task.timeSlotStart,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "থেকে",
                    fontSize = 10.sp,
                    color = Color.Gray
                )
                Text(
                    text = task.timeSlotEnd,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Details
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = subject?.nameBn ?: "বিষয়",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(subject?.themeColorHex ?: 0xFF0D9488)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = BengaliUtils.formatMinutesBn(task.durationMinutes),
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = task.chapterNameBn,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                )

                Text(
                    text = task.topicTitleBn,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                )
            }

            // Actions
            IconButton(onClick = onToggleComplete, modifier = Modifier.size(36.dp)) {
                Icon(
                    imageVector = if (task.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = "Toggle Complete",
                    tint = if (task.isCompleted) Color(0xFF10B981) else MaterialTheme.colorScheme.outline
                )
            }

            if (!task.isCompleted) {
                if (onStartFocus != null) {
                    IconButton(onClick = onStartFocus, modifier = Modifier.size(36.dp)) {
                        Icon(
                            imageVector = Icons.Default.SelfImprovement,
                            contentDescription = "Focus Mode",
                            tint = Color(0xFF0D9488)
                        )
                    }
                }
                IconButton(onClick = onStartTimer, modifier = Modifier.size(36.dp)) {
                    Icon(
                        imageVector = Icons.Default.Timer,
                        contentDescription = "Start Timer",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun RoutineCustomizerDialog(
    currentProfile: StudentProfileEntity?,
    onDismiss: () -> Unit,
    onSave: (studyHours: Int, collegeStart: String, collegeEnd: String) -> Unit
) {
    var hours by remember { mutableIntStateOf((currentProfile?.dailyStudyMinutes ?: 360) / 60) }
    var collegeStart by remember { mutableStateOf(currentProfile?.collegeStartTime ?: "০৮:০০ AM") }
    var collegeEnd by remember { mutableStateOf(currentProfile?.collegeEndTime ?: "০১:৩০ PM") }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "⚙️ স্টাডি রুটিন কাস্টমাইজেশন",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "দৈনিক পড়ার টার্গেট: ${BengaliUtils.toBn(hours)} ঘণ্টা",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(4, 5, 6, 7, 8).forEach { h ->
                        val isSel = hours == h
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    if (isSel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
                                )
                                .clickable { hours = h }
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${BengaliUtils.toBn(h)}h",
                                color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "কলেজ/কোচিং সময়",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(text = "শুরু", fontSize = 10.sp, color = Color.Gray)
                            Text(text = collegeStart, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(text = "শেষ", fontSize = 10.sp, color = Color.Gray)
                            Text(text = collegeEnd, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("বাতিল")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = { onSave(hours, collegeStart, collegeEnd) }) {
                        Text("রুটিন আপডেট করুন")
                    }
                }
            }
        }
    }
}
