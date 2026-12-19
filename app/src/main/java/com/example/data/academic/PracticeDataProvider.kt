package com.example.data.academic

import com.example.data.model.CreativeSubQ
import com.example.data.model.PracticeQuestion
import com.example.data.model.QuestionType

object PracticeDataProvider {

    val questions: List<PracticeQuestion> = listOf(
        // ICT - Chapter 3 MCQs
        PracticeQuestion(
            id = "q_ict_mcq_1",
            subjectId = "ict",
            chapterId = "ch_ict_3",
            type = QuestionType.MCQ,
            questionTextBn = "দশমিক সংখ্যা (25)₁₀ এর সমতুল্য বাইনারি মান কত?",
            options = listOf("11001", "11010", "10101", "11100"),
            correctOptionIndex = 0,
            explanationBn = "২৫ কে ২ দিয়ে ক্রমান্বয়ে ভাগ করলে ভাগশেষগুলো নিচ থেকে উপরে নিলে পাই: ২৫ = ১৬ + ৮ + ১ = (11001)₂।",
            boardTagBn = "ঢা. বো. ২০২৪"
        ),
        PracticeQuestion(
            id = "q_ict_mcq_2",
            subjectId = "ict",
            chapterId = "ch_ict_3",
            type = QuestionType.MCQ,
            questionTextBn = "কোন লজিক গেটের সকল ইনপুট ১ হলে আউটপুট ০ হয়?",
            options = listOf("AND", "NAND", "OR", "XOR"),
            correctOptionIndex = 1,
            explanationBn = "NAND গেট হলো AND গেটের বিপরীত। AND গেটে ১ ও ১ এ ১ হয়, তাই NAND গেটে ১ ও ১ এর জন্য আউটপুট ০ হবে।",
            boardTagBn = "রা. বো. ২০২৩"
        ),
        PracticeQuestion(
            id = "q_ict_mcq_3",
            subjectId = "ict",
            chapterId = "ch_ict_3",
            type = QuestionType.MCQ,
            questionTextBn = "২-এর পরিপূরক পদ্ধতিতে ৮ বিট রেজিস্ট্রারে (-৫) এর মান কত?",
            options = listOf("11111011", "10000101", "11111010", "00000101"),
            correctOptionIndex = 0,
            explanationBn = "+৫ এর ৮ বিট বাইনারি = 00000101। এর ১-এর পরিপূরক = 11111010। এর সাথে ১ যোগ করলে ২-এর পরিপূরক = 11111011।",
            boardTagBn = "য. বো. ২০২৪"
        ),

        // ICT - Short Questions (জ্ঞান ও অনুধাবন)
        PracticeQuestion(
            id = "q_ict_sq_1",
            subjectId = "ict",
            chapterId = "ch_ict_3",
            type = QuestionType.SHORT_Q,
            questionTextBn = "ক. ২-এর পরিপূরক কী? খ. ১+১=১০ ব্যাখ্যা করো।",
            shortAnswerBn = "ক. কোনো বাইনারি সংখ্যার ১-এর পরিপূরকের সাথে ১ যোগ করলে যে মান পাওয়া যায় তাকে ২-এর পরিপূরক বলে।\n\nখ. সাধারণ দশমিকে ১+১=২। কিন্তু বাইনারি সংখ্যা পদ্ধতিতে যেহেতু মাত্র দুটি প্রতীক (০ ও ১) ব্যবহৃত হয়, তাই বাইনারিতে ১ এর সাথে ১ যোগ করলে যোগফল ২ এর সমতুল্য বাইনারি মান '১০' হয় (যোগফল ০ এবং ক্যারি ১)।",
            boardTagBn = "বোর্ড স্ট্যান্ডার্ড"
        ),

        // ICT - Creative Question (CQ)
        PracticeQuestion(
            id = "q_ict_cq_1",
            subjectId = "ict",
            chapterId = "ch_ict_3",
            type = QuestionType.CREATIVE_Q,
            stimulusBn = "উদ্দীপক:\nরাকিব ও সাকিব টেস্ট পরীক্ষায় যথাক্রমে (37)₈ এবং (1F)₁₆ নম্বর পেয়েছে। শিক্ষক তাদের নম্বরের পার্থক্য ২-এর পরিপূরক পদ্ধতিতে নির্ণয় করতে বললেন।",
            questionTextBn = "উদ্দীপকের আলোকে নিচের প্রশ্নগুলোর উত্তর দাও:",
            creativeParts = listOf(
                CreativeSubQ("ক", "বেস বা ভিত্তি কাকে বলে?", "কোনো সংখ্যা পদ্ধতিতে ব্যবহৃত মোট মৌলিক চিহ্ন বা প্রতীকের সংখ্যাকে ঐ সংখ্যা পদ্ধতির বেস বা ভিত্তি বলে। যেমন- বাইনারির বেস ২।", 1),
                CreativeSubQ("খ", "NAND গেটকে সার্বজনীন গেট বলা হয় কেন?", "যে গেটের সাহায্যে অন্য যেকোনো মৌলিক গেট (AND, OR, NOT) এবং যেকোনো যৌগিক লজিক সার্কিট তৈরি করা যায় তাকে সার্বজনীন গেট বলে। শুধুমাত্র NAND গেট ব্যবহার করে সব ধরনের লজিক গাণিতিক কাজ সম্পন্ন করা যায় বিধায় একে সার্বজনীন গেট বলা হয়।", 2),
                CreativeSubQ("গ", "উদ্দীপকে রাকিবের নম্বরকে দশমিক সংখ্যায় রূপান্তর করো।", "রাকিবের নম্বর = (37)₈ = 3 × 8¹ + 7 × 8⁰ = 24 + 7 = (31)₁₀। সুতরাং রাকিবের নম্বর দশমিকে ৩১।", 3),
                CreativeSubQ("ঘ", "২-এর পরিপূরক পদ্ধতি ব্যবহার করে রাকিব ও সাকিবের নম্বরের পার্থক্য নির্ণয় করা সম্ভব কি না গাণিতিক বিশ্লেষণ করো।", "রাকিব = (37)₈ = (31)₁₀ = 00011111₂।\nসাকিব = (1F)₁₆ = 1×16 + 15 = (31)₁₀ = 00011111₂।\nযেহেতু দুজনের প্রাপ্ত নম্বর সমান (৩১ ও ৩১), ২-এর পরিপূরকে বিয়োগ করলে: (+৩১) + (-৩১) = 00011111 + 11100001 = 100000000। ৮ বিটের পর অতিরিক্ত ৯ নম্বর ক্যারি বিট বিবেচনা না করায় পার্থক্য দাঁড়ায় ০।", 4)
            ),
            boardTagBn = "ঢা. বো. ২০২৪"
        ),

        // Physics 1st - Vector MCQs
        PracticeQuestion(
            id = "q_phy1_mcq_1",
            subjectId = "physics_1",
            chapterId = "ch_phy1_2",
            type = QuestionType.MCQ,
            questionTextBn = "দুটি সমান মানের ভেক্টর একটি বিন্দুতে পরস্পরের সাথে ১২০° কোণে ক্রিয়াশীল থাকলে তাদের লব্ধির মান কত হবে?",
            options = listOf("যেকোনো একটি ভেক্টরের সমান", "ভেক্টরদ্বয়ের সমষ্টির সমান", "শূন্য", "ভেক্টরের দ্বিগুণের সমান"),
            correctOptionIndex = 0,
            explanationBn = "R² = P² + Q² + 2PQ cos 120° = P² + P² + 2P²(-0.5) = P²। অতএব R = P। অর্থাৎ লব্ধি যেকোনো একটি ভেক্টরের সমান।",
            boardTagBn = "কু. বো. ২০২৪"
        ),
        PracticeQuestion(
            id = "q_phy1_mcq_2",
            subjectId = "physics_1",
            chapterId = "ch_phy1_2",
            type = QuestionType.MCQ,
            questionTextBn = "যদি দুটি ভেক্টর A এবং B পরস্পরের উপর লম্ব হয়, তবে নিচের কোনটি সঠিক?",
            options = listOf("A · B = 0", "A × B = 0", "A + B = 0", "A - B = 0"),
            correctOptionIndex = 0,
            explanationBn = "A · B = |A||B| cos θ। দুটি ভেক্টর পরস্পর লম্ব হলে θ = ৯০° এবং cos ৯০° = ০। তাই ডট গুণন শূন্য হয়।",
            boardTagBn = "সি. বো. ২০২৩"
        ),

        // Physics 1st - Short Questions
        PracticeQuestion(
            id = "q_phy1_sq_1",
            subjectId = "physics_1",
            chapterId = "ch_phy1_2",
            type = QuestionType.SHORT_Q,
            questionTextBn = "ক. নাল ভেক্টর কাকে বলে? খ. লন রোলার ঠেলা অপেক্ষা টানা সহজ কেন?",
            shortAnswerBn = "ক. যে ভেক্টরের মান শূন্য এবং যার কোনো নির্দিষ্ট দিক থাকে না তাকে নাল ভেক্টর বা শূন্য ভেক্টর বলে।\n\nখ. লন রোলার টানার সময় প্রযুক্ত বলের একটি উল্লম্ব উপাংশ ঊর্ধ্বমুখী কাজ করে, ফলে রোলারের কার্যকর ওজন কমে যায় (W' = W - F sin θ)। কিন্তু ঠেলার সময় বলের উল্লম্ব উপাংশ নিচের দিকে কাজ করে ওজন বাড়িয়ে দেয় (W' = W + F sin θ)। তাই টানা সহজ।",
            boardTagBn = "বোর্ড স্ট্যান্ডার্ড"
        ),

        // Physics 1st - Creative Question (CQ)
        PracticeQuestion(
            id = "q_phy1_cq_1",
            subjectId = "physics_1",
            chapterId = "ch_phy1_2",
            type = QuestionType.CREATIVE_Q,
            stimulusBn = "উদ্দীপক:\nএকটি নদীর প্রস্থ ৫০০ মিটার। নদীতে স্রোতের বেগ 3 km/h। একজন মাঝি 5 km/h বেগে নৌকা চালিয়ে নদীর অপর পাড়ে পৌঁছাতে চায়।",
            questionTextBn = "উদ্দীপকের আলোকে নিচের প্রশ্নগুলোর উত্তর দাও:",
            creativeParts = listOf(
                CreativeSubQ("ক", "একক ভেক্টর কাকে বলে?", "যে ভেক্টরের মান এক একক তাকে একক ভেক্টর বলে। কোনো অশূন্য ভেক্টরকে তার মান দ্বারা ভাগ করলে একক ভেক্টর পাওয়া যায়।", 1),
                CreativeSubQ("খ", "ডাইভারজেন্স শূন্য হলে ভেক্টরটি কী নির্দেশ করে? ব্যাখ্যা করো।", "কোনো ভেক্টর ক্ষেত্রের ডাইভারজেন্স শূন্য (∇ · V = 0) হলে ভেক্টরটি সোলেনয়ডাল (Solenoidal) হয়। এর অর্থ হলো কোনো নির্দিষ্ট আয়তনে যে পরিমাণ ফ্লাক্স প্রবেশ করে ঠিক সমপরিমাণ ফ্লাক্স নির্গত হয়, ঘনত্ব অপরিবর্তিত থাকে।", 2),
                CreativeSubQ("গ", "নদীটি সর্বনিম্ন সময়ে পার হতে মাঝিকে কোন দিকে নৌকা চালাতে হবে এবং কত সময় লাগবে?", "সর্বনিম্ন সময়ে পার হতে মাঝিকে নদীর তীরের সাথে ঠিক ৯০° কোণে নৌকা চালাতে হবে (sin 90° = 1)। সময় t = d / (v sin 90°) = 0.5 km / (5 km/h) = 0.1 hour = 6 মিনিট।", 3),
                CreativeSubQ("ঘ", "মাঝি কি সোজা অপর পাড়ে ঠিক বিপরীত বিন্দুতে পৌঁছাতে পারবে? গাণিতিক বিশ্লেষণ করো।", "সোজা বিপরীত বিন্দুতে পৌঁছাতে হলে cos α = -u/v = -3/5 = -0.6। অতএব α = cos⁻¹(-0.6) = ১২৬.৮৭°। যেহেতু u < v (স্রোতের বেগ নৌকার বেগের চেয়ে কম), মাঝি স্রোতের সাথে ১২৬.৮৭° কোণে নৌকা চালিয়ে ঠিক বিপরীত বিন্দুতে পৌঁছাতে পারবে।", 4)
            ),
            boardTagBn = "ঢা. বো. ২০২৩"
        ),

        // Chemistry 1st - Chapter 2 MCQs
        PracticeQuestion(
            id = "q_chem1_mcq_1",
            subjectId = "chemistry_1",
            chapterId = "ch_chem1_2",
            type = QuestionType.MCQ,
            questionTextBn = "হাইড্রোজেন পরমাণুর বামার সিরিজের জন্য প্রধান কোয়ান্টাম সংখ্যা n₁ এর মান কত?",
            options = listOf("1", "2", "3", "4"),
            correctOptionIndex = 1,
            explanationBn = "লাইম্যান সিরিজের জন্য n₁=১, বামার সিরিজের জন্য n₁=২ (দৃশ্যমান আলো), প্যাসচেন সিরিজের জন্য n₁=৩।",
            boardTagBn = "ব. বো. ২০২৪"
        ),
        PracticeQuestion(
            id = "q_chem1_mcq_2",
            subjectId = "chemistry_1",
            chapterId = "ch_chem1_2",
            type = QuestionType.MCQ,
            questionTextBn = "কোনো দ্রবণে অধঃক্ষেপ পড়ার প্রধান শর্ত কোনটি?",
            options = listOf("Kip < Ksp", "Kip > Ksp", "Kip = Ksp", "Ksp = 0"),
            correctOptionIndex = 1,
            explanationBn = "আয়নিক গুণফল (Kip) যদি দ্রাব্যতা গুণফল (Ksp) অপেক্ষা বেশি হয়, তবে দ্রবণটি অতিতৃক্ত হয় এবং অতিরিক্ত দ্রব কেলাসিত হয়ে নিচে অধঃক্ষিপ্ত হয়।",
            boardTagBn = "ঢা. বো. ২০২৪"
        ),

        // Higher Math 1st - Matrix MCQs
        PracticeQuestion(
            id = "q_hm1_mcq_1",
            subjectId = "higher_math_1",
            chapterId = "ch_hm1_1",
            type = QuestionType.MCQ,
            questionTextBn = "একটি বর্গ ম্যাট্রিক্স A এর বিপরীত ম্যাট্রিক্স A⁻¹ বিদ্যমান থাকার শর্ত কোনটি?",
            options = listOf("|A| = 0", "|A| ≠ 0", "A = Aᵀ", "A = -A"),
            correctOptionIndex = 1,
            explanationBn = "A⁻¹ = adj(A)/|A|। যদি নির্ণায়কের মান |A| = 0 হয় তবে ভগ্নাংশটি অসংজ্ঞায়িত হয়। তাই বিপরীত ম্যাট্রিক্স থাকতে হলে ম্যাট্রিক্সটিকে অবিকতিক্রমী (|A| ≠ 0) হতে হবে।",
            boardTagBn = "দি. বো. ২০২৩"
        ),

        // Bangla 1st - Aparichita MCQs
        PracticeQuestion(
            id = "q_ban1_mcq_1",
            subjectId = "bangla_1",
            chapterId = "ch_ban1_g1",
            type = QuestionType.MCQ,
            questionTextBn = "'অপরিচিতা' গল্পে অনুপমের আসল অভিভাবক কে ছিলেন?",
            options = listOf("তার পিতা", "তার মামা", "হরিশ", "শম্ভুনাথ সেন"),
            correctOptionIndex = 1,
            explanationBn = "অনুপমের পিতা শৈশবেই মারা গিয়েছিলেন এবং গল্পে উল্লেখ রয়েছে অনুপমের মামা সংসারের প্রকৃত কর্তা ও আসল অভিভাবক ছিলেন।",
            boardTagBn = "ঢা. বো. ২০২৪"
        )
    )

    fun getQuestions(subjectId: String? = null, chapterId: String? = null, type: QuestionType? = null): List<PracticeQuestion> {
        return questions.filter {
            (subjectId == null || it.subjectId == subjectId) &&
            (chapterId == null || it.chapterId == chapterId) &&
            (type == null || it.type == type)
        }
    }
}
