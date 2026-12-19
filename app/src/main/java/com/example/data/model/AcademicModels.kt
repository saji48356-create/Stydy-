package com.example.data.model

enum class StreamType(val titleBn: String, val titleEn: String) {
    SCIENCE("বিজ্ঞান", "Science"),
    COMMERCE("ব্যবসায় শিক্ষা", "Business Studies"),
    HUMANITIES("মানবিক", "Humanities")
}

enum class PaperType(val labelBn: String) {
    FIRST_PAPER("১ম পত্র"),
    SECOND_PAPER("২য় পত্র"),
    SINGLE_PAPER("একক পত্র")
}

enum class TopicStatus(val titleBn: String, val colorHex: Long) {
    NOT_STARTED("শুরু হয়নি", 0xFF64748B),
    STUDYING("চলমান", 0xFF0284C7),
    COMPLETED("সম্পন্ন", 0xFF10B981),
    REVISION_DUE("রিভিশন বাকি", 0xFFF59E0B)
}

enum class SessionType(val titleBn: String, val iconEmoji: String) {
    READING("থিওরি পড়া", "📖"),
    PROBLEM_SOLVING("গণিত/অনুশীলনী", "✏️"),
    REVISION("স্মার্ট রিভিশন", "🔄"),
    MCQ_PRACTICE("MCQ টেস্ট", "📝")
}

data class Subject(
    val id: String,
    val stream: StreamType?, // null means common compulsory (Bangla, English, ICT)
    val nameBn: String,
    val nameEn: String,
    val paperType: PaperType,
    val code: String,
    val iconEmoji: String,
    val themeColorHex: Long
)

data class Chapter(
    val id: String,
    val subjectId: String,
    val chapterNumber: Int,
    val nameBn: String,
    val nameEn: String,
    val isHighYield: Boolean = true,
    val estimatedHours: Int = 8
)

data class Topic(
    val id: String,
    val chapterId: String,
    val topicNumber: Int,
    val titleBn: String,
    val subtopics: List<String> = emptyList(),
    val isHighPriority: Boolean = false,
    val estimatedMinutes: Int = 45
)

enum class QuestionType(val titleBn: String) {
    MCQ("বহুনির্বাচনি (MCQ)"),
    SHORT_Q("জ্ঞান ও অনুধাবন (ক ও খ)"),
    CREATIVE_Q("সৃজনশীল প্রশ্ন (CQ)")
}

data class CreativeSubQ(
    val partLabel: String, // 'ক', 'খ', 'গ', 'ঘ'
    val questionBn: String,
    val answerBn: String,
    val marks: Int
)

data class PracticeQuestion(
    val id: String,
    val subjectId: String,
    val chapterId: String,
    val type: QuestionType,
    val questionTextBn: String,
    val stimulusBn: String? = null,
    val options: List<String>? = null,
    val correctOptionIndex: Int? = null,
    val explanationBn: String? = null,
    val shortAnswerBn: String? = null,
    val creativeParts: List<CreativeSubQ>? = null,
    val boardTagBn: String = "বোর্ড স্ট্যান্ডার্ড"
)
