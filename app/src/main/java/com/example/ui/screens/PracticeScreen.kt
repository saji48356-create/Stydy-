package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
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
import com.example.data.academic.PracticeDataProvider
import com.example.data.local.BookmarkEntity
import com.example.data.model.PracticeQuestion
import com.example.data.model.QuestionType
import com.example.ui.components.CircularProgressIndicatorWithText
import com.example.ui.viewmodel.MainViewModel
import com.example.util.BengaliUtils

@Composable
fun PracticeScreen(
    viewModel: MainViewModel,
    practiceSubjectId: String?,
    practiceType: QuestionType,
    bookmarks: List<BookmarkEntity>,
    quizSelectedAnswers: Map<String, Int>,
    isQuizSubmitted: Boolean,
    isTimedQuizActive: Boolean,
    modifier: Modifier = Modifier
) {
    var showOnlyBookmarked by remember { mutableStateOf(false) }

    val allQuestions = PracticeDataProvider.questions
    val filteredQuestions = allQuestions.filter { q ->
        (practiceSubjectId == null || q.subjectId == practiceSubjectId) &&
        (showOnlyBookmarked && bookmarks.any { it.questionId == q.id } || (!showOnlyBookmarked && q.type == practiceType))
    }

    val totalAttempted = quizSelectedAnswers.size
    val correctCount = quizSelectedAnswers.count { (qId, ansIdx) ->
        val q = allQuestions.find { it.id == qId }
        q?.correctOptionIndex == ansIdx
    }
    val accuracyPercent = if (totalAttempted > 0) (correctCount * 100) / totalAttempted else 0

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top Header
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            Text(
                text = "📝 HSC প্র্যাকটিস ও টেস্ট ব্যাংক",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "বোর্ড স্ট্যান্ডার্ড MCQ, জ্ঞান-অনুধাবন ও সৃজনশীল CQ",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Question Type Tabs
        ScrollableTabRow(
            selectedTabIndex = if (showOnlyBookmarked) 3 else practiceType.ordinal,
            containerColor = MaterialTheme.colorScheme.surface,
            edgePadding = 16.dp,
            contentColor = MaterialTheme.colorScheme.primary
        ) {
            QuestionType.entries.forEach { type ->
                Tab(
                    selected = !showOnlyBookmarked && practiceType == type,
                    onClick = {
                        showOnlyBookmarked = false
                        viewModel.setPracticeType(type)
                    },
                    text = {
                        Text(
                            text = type.titleBn,
                            fontWeight = if (!showOnlyBookmarked && practiceType == type) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 13.sp
                        )
                    }
                )
            }
            Tab(
                selected = showOnlyBookmarked,
                onClick = { showOnlyBookmarked = true },
                text = {
                    Text(
                        text = "⭐ বুকমার্ক (${BengaliUtils.toBn(bookmarks.size)})",
                        fontWeight = if (showOnlyBookmarked) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 13.sp
                    )
                }
            )
        }

        // Subject Filter Pill Row
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    label = "সকল বিষয়",
                    isSelected = practiceSubjectId == null,
                    onClick = { viewModel.setPracticeSubject(null) }
                )
            }
            items(AcademicDataProvider.allSubjects) { sub ->
                FilterChip(
                    label = "${sub.iconEmoji} ${sub.nameBn}",
                    isSelected = practiceSubjectId == sub.id,
                    onClick = { viewModel.setPracticeSubject(sub.id) }
                )
            }
        }

        // MCQ Stats Banner when in MCQ mode
        if (practiceType == QuestionType.MCQ && !showOnlyBookmarked) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
                )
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
                            text = "🎯 প্র্যাকটিস স্কোরকার্ড",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "উত্তর দিয়েছেন: ${BengaliUtils.toBn(totalAttempted)} টি | সঠিক: ${BengaliUtils.toBn(correctCount)} টি",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (!isQuizSubmitted && totalAttempted > 0) {
                                Button(
                                    onClick = { viewModel.submitQuiz() },
                                    shape = RoundedCornerShape(10.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                                ) {
                                    Text("ফলাফল দেখুন", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            if (totalAttempted > 0) {
                                OutlinedButton(
                                    onClick = { viewModel.resetQuiz() },
                                    shape = RoundedCornerShape(10.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text("রিসেট", fontSize = 11.sp)
                                }
                            }
                        }
                    }

                    CircularProgressIndicatorWithText(
                        progressPercent = accuracyPercent,
                        size = 56.dp,
                        strokeWidth = 6.dp,
                        primaryColor = Color(0xFF10B981)
                    )
                }
            }
        }

        // Questions List
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            if (filteredQuestions.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = "🔍 কোনো প্রশ্ন পাওয়া যায়নি", fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "অন্য কোনো বিষয় নির্বাচন করুন অথবা ফিল্টার রিসেট করুন।",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(filteredQuestions, key = { it.id }) { q ->
                    val isBookmarked = bookmarks.any { it.questionId == q.id }
                    val selectedAnswerIndex = quizSelectedAnswers[q.id]

                    when (q.type) {
                        QuestionType.MCQ -> {
                            McqQuestionCard(
                                question = q,
                                selectedAnswer = selectedAnswerIndex,
                                isSubmitted = isQuizSubmitted,
                                isBookmarked = isBookmarked,
                                onSelectOption = { optIdx ->
                                    viewModel.selectQuizAnswer(q.id, optIdx)
                                },
                                onToggleBookmark = {
                                    viewModel.toggleBookmark(q.id, q.subjectId, q.chapterId)
                                }
                            )
                        }
                        QuestionType.SHORT_Q -> {
                            ShortQuestionCard(
                                question = q,
                                isBookmarked = isBookmarked,
                                onToggleBookmark = {
                                    viewModel.toggleBookmark(q.id, q.subjectId, q.chapterId)
                                }
                            )
                        }
                        QuestionType.CREATIVE_Q -> {
                            CreativeQuestionCard(
                                question = q,
                                isBookmarked = isBookmarked,
                                onToggleBookmark = {
                                    viewModel.toggleBookmark(q.id, q.subjectId, q.chapterId)
                                }
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(96.dp))
            }
        }
    }
}

@Composable
fun FilterChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .border(
                width = 1.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
fun McqQuestionCard(
    question: PracticeQuestion,
    selectedAnswer: Int?,
    isSubmitted: Boolean,
    isBookmarked: Boolean,
    onSelectOption: (Int) -> Unit,
    onToggleBookmark: () -> Unit
) {
    val options = question.options ?: emptyList()
    val isCorrect = selectedAnswer == question.correctOptionIndex

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Board Tag & Bookmark Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = question.boardTagBn,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }

                IconButton(onClick = onToggleBookmark, modifier = Modifier.size(28.dp)) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark",
                        tint = if (isBookmarked) Color(0xFFD97706) else Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = question.questionTextBn,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Options
            val bnOptionLetters = listOf("ক", "খ", "গ", "ঘ")
            options.forEachIndexed { index, optionText ->
                val isThisSelected = selectedAnswer == index
                val isThisCorrect = question.correctOptionIndex == index

                val (bgColor, borderColor, textColor) = when {
                    isSubmitted && isThisCorrect -> Triple(Color(0xFFDCFCE7), Color(0xFF16A34A), Color(0xFF15803D))
                    isSubmitted && isThisSelected && !isThisCorrect -> Triple(Color(0xFFFEE2E2), Color(0xFFDC2626), Color(0xFFB91C1C))
                    isThisSelected -> Triple(MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimaryContainer)
                    else -> Triple(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), Color.Transparent, MaterialTheme.colorScheme.onSurface)
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(bgColor)
                        .border(1.dp, borderColor, RoundedCornerShape(12.dp))
                        .clickable { onSelectOption(index) }
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = if (isThisSelected || (isSubmitted && isThisCorrect)) borderColor else Color.LightGray.copy(alpha = 0.4f),
                            modifier = Modifier.size(24.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = bnOptionLetters.getOrElse(index) { "${index + 1}" },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isThisSelected || (isSubmitted && isThisCorrect)) Color.White else Color.Black
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = optionText,
                            fontSize = 14.sp,
                            fontWeight = if (isThisSelected) FontWeight.Bold else FontWeight.Normal,
                            color = textColor,
                            modifier = Modifier.weight(1f)
                        )

                        if (isSubmitted && isThisCorrect) {
                            Icon(imageVector = Icons.Default.Check, contentDescription = "Correct", tint = Color(0xFF16A34A))
                        } else if (isSubmitted && isThisSelected && !isThisCorrect) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = "Wrong", tint = Color(0xFFDC2626))
                        }
                    }
                }
            }

            // Explanation Section
            if (isSubmitted && question.explanationBn != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFFF0FDF4),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "💡 সঠিক উত্তরের ব্যাখ্যা:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF15803D)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = question.explanationBn,
                            fontSize = 12.sp,
                            color = Color(0xFF166534)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShortQuestionCard(
    question: PracticeQuestion,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit
) {
    var showAnswer by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFE0E7FF)
                ) {
                    Text(
                        text = "জ্ঞান ও অনুধাবন • ${question.boardTagBn}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4338CA),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }

                IconButton(onClick = onToggleBookmark, modifier = Modifier.size(28.dp)) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark",
                        tint = if (isBookmarked) Color(0xFFD97706) else Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = question.questionTextBn,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { showAnswer = !showAnswer },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (showAnswer) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primaryContainer
                ),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = if (showAnswer) "উত্তর লুকান" else "আদর্শ উত্তর দেখুন",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (showAnswer) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            AnimatedVisibility(visible = showAnswer) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                ) {
                    Text(
                        text = question.shortAnswerBn ?: "",
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CreativeQuestionCard(
    question: PracticeQuestion,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit
) {
    var expandedPart by remember { mutableStateOf<String?>(null) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFFEF3C7)
                ) {
                    Text(
                        text = "সৃজনশীল CQ (১০ নম্বর) • ${question.boardTagBn}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFB45309),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }

                IconButton(onClick = onToggleBookmark, modifier = Modifier.size(28.dp)) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark",
                        tint = if (isBookmarked) Color(0xFFD97706) else Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            if (question.stimulusBn != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = question.stimulusBn,
                        fontSize = 13.sp,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4 Parts ('ক', 'খ', 'গ', 'ঘ')
            question.creativeParts?.forEach { part ->
                val isThisExpanded = expandedPart == part.partLabel

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isThisExpanded) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                    )
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${part.partLabel}. ${part.questionBn}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.surface
                            ) {
                                Text(
                                    text = "${BengaliUtils.toBn(part.marks)} নম্বর",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = if (isThisExpanded) "উত্তর লুকান 🔼" else "সমাধান ও মার্কিং গাইড দেখুন 🔽",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.clickable {
                                expandedPart = if (isThisExpanded) null else part.partLabel
                            }
                        )

                        AnimatedVisibility(visible = isThisExpanded) {
                            Column(modifier = Modifier.padding(top = 8.dp)) {
                                Text(
                                    text = part.answerBn,
                                    fontSize = 13.sp,
                                    lineHeight = 19.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
