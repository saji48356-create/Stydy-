package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.academic.AcademicDataProvider
import com.example.data.local.TopicProgressEntity
import com.example.data.model.Chapter
import com.example.data.model.StreamType
import com.example.data.model.Subject
import com.example.data.model.Topic
import com.example.data.model.TopicStatus
import com.example.ui.components.TopicStatusSelector
import com.example.ui.viewmodel.MainViewModel
import com.example.util.BengaliUtils

@Composable
fun SubjectsScreen(
    viewModel: MainViewModel,
    selectedSubject: Subject?,
    selectedChapterId: String?,
    progressList: List<TopicProgressEntity>,
    modifier: Modifier = Modifier
) {
    var selectedStream by remember { mutableStateOf(StreamType.SCIENCE) }

    // Handle Hardware & System Back Gesture
    BackHandler(enabled = selectedChapterId != null || selectedSubject != null) {
        if (selectedChapterId != null) {
            viewModel.selectChapter(null)
        } else if (selectedSubject != null) {
            viewModel.selectSubject(null)
        }
    }

    if (selectedChapterId != null && selectedSubject != null) {
        val chapter = AcademicDataProvider.chapters.find { it.id == selectedChapterId }
        ChapterDetailView(
            subject = selectedSubject,
            chapter = chapter,
            progressList = progressList,
            onBack = { viewModel.selectChapter(null) },
            onUpdateTopicStatus = { topicId, status, notes ->
                viewModel.updateTopicStatus(
                    topicId = topicId,
                    subjectId = selectedSubject.id,
                    chapterId = selectedChapterId,
                    status = status,
                    notes = notes
                )
            },
            modifier = modifier
        )
    } else if (selectedSubject != null) {
        SubjectChaptersView(
            subject = selectedSubject,
            progressList = progressList,
            onBack = { viewModel.selectSubject(null) },
            onSelectChapter = { viewModel.selectChapter(it.id) },
            modifier = modifier
        )
    } else {
        SubjectListView(
            selectedStream = selectedStream,
            onStreamChange = { selectedStream = it },
            onSelectSubject = { viewModel.selectSubject(it) },
            progressList = progressList,
            modifier = modifier
        )
    }
}

@Composable
fun SubjectListView(
    selectedStream: StreamType,
    onStreamChange: (StreamType) -> Unit,
    onSelectSubject: (Subject) -> Unit,
    progressList: List<TopicProgressEntity>,
    modifier: Modifier = Modifier
) {
    val subjects = AcademicDataProvider.getSubjectsForStream(selectedStream)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Screen Header
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            Text(
                text = "📚 NCTB একাডেমিক সিলেবাস",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "বোর্ড অনুমোদিত অধ্যায়, টপিক ও চেকলিস্ট",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Stream Selector Tabs
        TabRow(
            selectedTabIndex = selectedStream.ordinal,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            StreamType.entries.forEach { stream ->
                Tab(
                    selected = selectedStream == stream,
                    onClick = { onStreamChange(stream) },
                    text = {
                        Text(
                            text = stream.titleBn,
                            fontWeight = if (selectedStream == stream) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 13.sp
                        )
                    }
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(subjects, key = { it.id }) { subject ->
                val chapters = AcademicDataProvider.getChaptersForSubject(subject.id)
                val allTopics = chapters.flatMap { AcademicDataProvider.getTopicsForChapter(it.id) }
                val completedCount = allTopics.count { top ->
                    progressList.any { it.topicId == top.id && it.status == "COMPLETED" }
                }
                val percent = if (allTopics.isNotEmpty()) (completedCount * 100) / allTopics.size else 0

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onSelectSubject(subject) },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color(subject.themeColorHex).copy(alpha = 0.15f),
                            modifier = Modifier.size(52.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = subject.iconEmoji, fontSize = 24.sp)
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = subject.nameBn,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Text(
                                        text = subject.paperType.labelBn,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "${BengaliUtils.toBn(chapters.size)} টি অধ্যায় • ${BengaliUtils.toBn(allTopics.size)} টি টপিক",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                LinearProgressIndicator(
                                    progress = { percent / 100f },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(3.dp)),
                                    color = Color(subject.themeColorHex),
                                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                                Text(
                                    text = "${BengaliUtils.toBn(percent)}%",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(subject.themeColorHex)
                                )
                            }
                        }

                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = "Open",
                            tint = MaterialTheme.colorScheme.outline
                        )
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun SubjectChaptersView(
    subject: Subject,
    progressList: List<TopicProgressEntity>,
    onBack: () -> Unit,
    onSelectChapter: (Chapter) -> Unit,
    modifier: Modifier = Modifier
) {
    val chapters = AcademicDataProvider.getChaptersForSubject(subject.id)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // App Bar with Back
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            Text(
                text = "${subject.iconEmoji} ${subject.nameBn}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(chapters, key = { it.id }) { chapter ->
                val topics = AcademicDataProvider.getTopicsForChapter(chapter.id)
                val completedTopics = topics.count { top ->
                    progressList.any { it.topicId == top.id && it.status == "COMPLETED" }
                }
                val percent = if (topics.isNotEmpty()) (completedTopics * 100) / topics.size else 0

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onSelectChapter(chapter) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "অধ্যায় ${BengaliUtils.toBn(chapter.chapterNumber)}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            if (chapter.isHighYield) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = Color(0xFFFEF3C7)
                                ) {
                                    Text(
                                        text = "⭐ হাই-ইল্ড অধ্যায়",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFB45309),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = chapter.nameBn,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${BengaliUtils.toBn(topics.size)} টি টপিক • সম্পন্ন: ${BengaliUtils.toBn(completedTopics)} টি",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            LinearProgressIndicator(
                                progress = { percent / 100f },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(6.dp)
                                    .clip(RoundedCornerShape(3.dp)),
                                color = Color(0xFF10B981),
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                            Text(
                                text = "${BengaliUtils.toBn(percent)}%",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF10B981)
                            )
                        }
                    }
                }
            }
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun ChapterDetailView(
    subject: Subject,
    chapter: Chapter?,
    progressList: List<TopicProgressEntity>,
    onBack: () -> Unit,
    onUpdateTopicStatus: (topicId: String, status: String, notes: String) -> Unit,
    modifier: Modifier = Modifier
) {
    if (chapter == null) return
    val topics = AcademicDataProvider.getTopicsForChapter(chapter.id)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // App Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Column {
                Text(
                    text = "${subject.nameBn} - অধ্যায় ${BengaliUtils.toBn(chapter.chapterNumber)}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = chapter.nameBn,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(topics, key = { it.id }) { topic ->
                val progress = progressList.find { it.topicId == topic.id }
                val currentStatus = progress?.status ?: TopicStatus.NOT_STARTED.name

                TopicCard(
                    topic = topic,
                    currentStatus = currentStatus,
                    currentNotes = progress?.notes ?: "",
                    onStatusChange = { newStatus, notes ->
                        onUpdateTopicStatus(topic.id, newStatus, notes)
                    }
                )
            }
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun TopicCard(
    topic: Topic,
    currentStatus: String,
    currentNotes: String,
    onStatusChange: (status: String, notes: String) -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }
    var notesText by remember { mutableStateOf(currentNotes) }
    var isEditingNotes by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = BengaliUtils.toBn(topic.topicNumber),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = topic.titleBn,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                if (topic.isHighPriority) {
                    Text(text = "🔥", fontSize = 14.sp)
                }
            }

            // Subtopics pill list
            if (topic.subtopics.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.padding(start = 32.dp)
                ) {
                    topic.subtopics.forEach { sub ->
                        Text(
                            text = "• $sub",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4-Option Status Selector
            TopicStatusSelector(
                currentStatus = currentStatus,
                onSelectStatus = { newStatus ->
                    onStatusChange(newStatus, notesText)
                }
            )

            // Notes Section
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { isEditingNotes = !isEditingNotes }) {
                    Icon(
                        imageVector = Icons.Default.EditNote,
                        contentDescription = "Notes",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (notesText.isNotBlank()) "নোট দেখুন/বদলান" else "ব্যক্তিগত নোট লিখুন",
                        fontSize = 12.sp
                    )
                }

                if (notesText.isNotBlank() && !isEditingNotes) {
                    Text(
                        text = "📝 নোট সংরক্ষিত",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            AnimatedVisibility(visible = isEditingNotes) {
                Column(modifier = Modifier.padding(top = 4.dp)) {
                    OutlinedTextField(
                        value = notesText,
                        onValueChange = { notesText = it },
                        label = { Text("এই টপিকের গুরুত্বপূর্ণ সূত্র বা শর্ট নোট...") },
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 3
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    TextButton(
                        onClick = {
                            onStatusChange(currentStatus, notesText)
                            isEditingNotes = false
                        },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("নোট সংরক্ষণ করুন")
                    }
                }
            }
        }
    }
}
