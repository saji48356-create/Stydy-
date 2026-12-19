package com.example.data.academic

import com.example.data.model.Chapter
import com.example.data.model.PaperType
import com.example.data.model.StreamType
import com.example.data.model.Subject
import com.example.data.model.Topic

object AcademicDataProvider {

    val allSubjects: List<Subject> = listOf(
        // Compulsory Common
        Subject("bangla_1", null, "বাংলা ১ম পত্র", "Bangla 1st Paper", PaperType.FIRST_PAPER, "101", "📖", 0xFF0D9488),
        Subject("bangla_2", null, "বাংলা ২য় পত্র", "Bangla 2nd Paper", PaperType.SECOND_PAPER, "102", "✍️", 0xFF059669),
        Subject("english_1", null, "English 1st Paper", "English 1st Paper", PaperType.FIRST_PAPER, "107", "🇬🇧", 0xFF2563EB),
        Subject("english_2", null, "English 2nd Paper", "English 2nd Paper", PaperType.SECOND_PAPER, "108", "📝", 0xFF3B82F6),
        Subject("ict", null, "তথ্য ও যোগাযোগ প্রযুক্তি", "ICT", PaperType.SINGLE_PAPER, "275", "💻", 0xFF7C3AED),

        // Science
        Subject("physics_1", StreamType.SCIENCE, "পদার্থবিজ্ঞান ১ম পত্র", "Physics 1st Paper", PaperType.FIRST_PAPER, "174", "⚡", 0xFF4F46E5),
        Subject("physics_2", StreamType.SCIENCE, "পদার্থবিজ্ঞান ২য় পত্র", "Physics 2nd Paper", PaperType.SECOND_PAPER, "175", "⚛️", 0xFF6366F1),
        Subject("chemistry_1", StreamType.SCIENCE, "রসায়ন ১ম পত্র", "Chemistry 1st Paper", PaperType.FIRST_PAPER, "176", "🧪", 0xFF059669),
        Subject("chemistry_2", StreamType.SCIENCE, "রসায়ন ২য় পত্র", "Chemistry 2nd Paper", PaperType.SECOND_PAPER, "177", "⚗️", 0xFF10B981),
        Subject("higher_math_1", StreamType.SCIENCE, "উচ্চতর গণিত ১ম পত্র", "Higher Math 1st Paper", PaperType.FIRST_PAPER, "265", "📐", 0xFFEA580C),
        Subject("higher_math_2", StreamType.SCIENCE, "উচ্চতর গণিত ২য় পত্র", "Higher Math 2nd Paper", PaperType.SECOND_PAPER, "266", "📊", 0xFFF97316),
        Subject("biology_1", StreamType.SCIENCE, "জীববিজ্ঞান ১ম পত্র (উদ্ভিদ)", "Biology 1st (Botany)", PaperType.FIRST_PAPER, "178", "🌿", 0xFF16A34A),
        Subject("biology_2", StreamType.SCIENCE, "জীববিজ্ঞান ২য় পত্র (প্রাণি)", "Biology 2nd (Zoology)", PaperType.SECOND_PAPER, "179", "🧬", 0xFF15803D),

        // Business Studies / Commerce
        Subject("accounting_1", StreamType.COMMERCE, "হিসাববিজ্ঞান ১ম পত্র", "Accounting 1st Paper", PaperType.FIRST_PAPER, "253", "🪙", 0xFFD97706),
        Subject("accounting_2", StreamType.COMMERCE, "হিসাববিজ্ঞান ২য় পত্র", "Accounting 2nd Paper", PaperType.SECOND_PAPER, "254", "💳", 0xFFB45309),
        Subject("business_org_1", StreamType.COMMERCE, "ব্যবসায় সংগঠন ১ম পত্র", "Business Org 1st Paper", PaperType.FIRST_PAPER, "277", "🏢", 0xFF0284C7),
        Subject("business_org_2", StreamType.COMMERCE, "ব্যবসায় ব্যবস্থাপনা ২য় পত্র", "Management 2nd Paper", PaperType.SECOND_PAPER, "278", "👔", 0xFF0369A1),
        Subject("finance_1", StreamType.COMMERCE, "ফিন্যান্স ও ব্যাংকিং ১ম পত্র", "Finance & Banking 1st", PaperType.FIRST_PAPER, "292", "🏦", 0xFF0D9488),

        // Humanities
        Subject("civics_1", StreamType.HUMANITIES, "পৌরনীতি ও সুশাসন ১ম পত্র", "Civics 1st Paper", PaperType.FIRST_PAPER, "269", "🏛️", 0xFF9333EA),
        Subject("civics_2", StreamType.HUMANITIES, "পৌরনীতি ও সুশাসন ২য় পত্র", "Civics 2nd Paper", PaperType.SECOND_PAPER, "270", "⚖️", 0xFF7E22CE),
        Subject("history_1", StreamType.HUMANITIES, "ইতিহাস ১ম পত্র", "History 1st Paper", PaperType.FIRST_PAPER, "304", "📜", 0xFFB45309),
        Subject("islamic_history_1", StreamType.HUMANITIES, "ইসলামের ইতিহাস ১ম পত্র", "Islamic History 1st", PaperType.FIRST_PAPER, "267", "🕌", 0xFF047857),
        Subject("economics_1", StreamType.HUMANITIES, "অর্থনীতি ১ম পত্র", "Economics 1st Paper", PaperType.FIRST_PAPER, "109", "📈", 0xFF0284C7)
    )

    fun getSubjectsForStream(stream: StreamType): List<Subject> {
        return allSubjects.filter { it.stream == null || it.stream == stream }
    }

    val chapters: List<Chapter> = listOf(
        // ICT
        Chapter("ch_ict_1", "ict", 1, "তথ্য ও যোগাযোগ প্রযুক্তি: বিশ্ব ও বাংলাদেশ", "World & BD Perspective", true, 6),
        Chapter("ch_ict_2", "ict", 2, "কমিউনিকেশন সিস্টেমস ও নেটওয়ার্কিং", "Communication Systems", true, 8),
        Chapter("ch_ict_3", "ict", 3, "সংখ্যা পদ্ধতি ও ডিজিটাল ডিভাইস", "Number Systems & Digital Logic", true, 12),
        Chapter("ch_ict_4", "ict", 4, "ওয়েব ডিজাইন ও HTML", "Web Design & HTML", true, 8),
        Chapter("ch_ict_5", "ict", 5, "প্রোগ্রামিং ভাষা (C ভাষা)", "Programming in C", true, 14),

        // Physics 1st Paper
        Chapter("ch_phy1_2", "physics_1", 2, "ভেক্টর (Vectors)", "Vectors", true, 10),
        Chapter("ch_phy1_4", "physics_1", 4, "নিউটনিয়ান বলবিদ্যা", "Newtonian Mechanics", true, 12),
        Chapter("ch_phy1_5", "physics_1", 5, "কাজ, শক্তি ও ক্ষমতা", "Work, Energy & Power", true, 8),
        Chapter("ch_phy1_6", "physics_1", 6, "মহাকর্ষ ও অভিকর্ষ", "Gravitation", true, 8),
        Chapter("ch_phy1_7", "physics_1", 7, "পদার্থের গাঠনিক ধর্ম", "Structural Properties of Matter", true, 8),
        Chapter("ch_phy1_8", "physics_1", 8, "পর্যাবৃত্ত গতি", "Periodic Motion", true, 8),
        Chapter("ch_phy1_10", "physics_1", 10, "আদর্শ গ্যাস ও গতিতত্ত্ব", "Ideal Gas & Kinetic Theory", true, 8),

        // Physics 2nd Paper
        Chapter("ch_phy2_1", "physics_2", 1, "তাপগতিবিদ্যা", "Thermodynamics", true, 10),
        Chapter("ch_phy2_2", "physics_2", 2, "স্থির তড়িৎ", "Electrostatics", true, 10),
        Chapter("ch_phy2_3", "physics_2", 3, "চল তড়িৎ", "Current Electricity", true, 12),
        Chapter("ch_phy2_7", "physics_2", 7, "ভৌত আলোকবিজ্ঞান", "Physical Optics", true, 8),
        Chapter("ch_phy2_8", "physics_2", 8, "আধুনিক পদার্থবিজ্ঞানের সূচনা", "Modern Physics", true, 8),
        Chapter("ch_phy2_9", "physics_2", 9, "পরমাণু মডেল ও নিউক্লিয়ার পদার্থবিজ্ঞান", "Atomic Model & Nuclear Physics", true, 8),
        Chapter("ch_phy2_10", "physics_2", 10, "সেমিকন্ডাক্টর ও ইলেকট্রনিক্স", "Semiconductor & Electronics", true, 10),

        // Chemistry 1st Paper
        Chapter("ch_chem1_2", "chemistry_1", 2, "গুণগত রসায়ন", "Qualitative Chemistry", true, 12),
        Chapter("ch_chem1_3", "chemistry_1", 3, "পর্যায়বৃত্ত ধর্ম ও রাসায়নিক বন্ধন", "Periodic Properties & Bonding", true, 12),
        Chapter("ch_chem1_4", "chemistry_1", 4, "রাসায়নিক পরিবর্তন", "Chemical Changes", true, 12),
        Chapter("ch_chem1_5", "chemistry_1", 5, "কর্মমুখী রসায়ন", "Applied Chemistry", false, 6),

        // Chemistry 2nd Paper
        Chapter("ch_chem2_1", "chemistry_2", 1, "পরিবেশ রসায়ন", "Environmental Chemistry", true, 10),
        Chapter("ch_chem2_2", "chemistry_2", 2, "জৈব রসায়ন (Organic)", "Organic Chemistry", true, 18),
        Chapter("ch_chem2_3", "chemistry_2", 3, "পরিমাণগত রসায়ন", "Quantitative Chemistry", true, 12),
        Chapter("ch_chem2_4", "chemistry_2", 4, "তড়িৎ রসায়ন", "Electrochemistry", true, 8),

        // Higher Math 1st Paper
        Chapter("ch_hm1_1", "higher_math_1", 1, "ম্যাট্রিক্স ও নির্ণায়ক", "Matrices & Determinants", true, 8),
        Chapter("ch_hm1_3", "higher_math_1", 3, "সরলরেখা (Straight Lines)", "Straight Lines", true, 12),
        Chapter("ch_hm1_4", "higher_math_1", 4, "বৃত্ত (Circles)", "Circles", true, 8),
        Chapter("ch_hm1_7", "higher_math_1", 7, "সংযুক্ত কোণের ত্রিকোণমিতিক অনুপাত", "Trigonometric Ratios", true, 10),
        Chapter("ch_hm1_9", "higher_math_1", 9, "অন্তরীকরণ (Differentiation)", "Differentiation", true, 14),
        Chapter("ch_hm1_10", "higher_math_1", 10, "যৌগিকজীকরণ (Integration)", "Integration", true, 14),

        // Higher Math 2nd Paper
        Chapter("ch_hm2_3", "higher_math_2", 3, "জটিল সংখ্যা", "Complex Numbers", true, 8),
        Chapter("ch_hm2_4", "higher_math_2", 4, "বহুপদী ও বহুপদী সমীকরণ", "Polynomials", true, 8),
        Chapter("ch_hm2_6", "higher_math_2", 6, "কণিক (Conics)", "Conics", true, 12),
        Chapter("ch_hm2_7", "higher_math_2", 7, "বিপরীত ত্রিকোণমিতিক ফাংশন", "Inverse Trig Functions", true, 8),
        Chapter("ch_hm2_8", "higher_math_2", 8, "স্থিতিবিদ্যা (Statics)", "Statics", true, 10),
        Chapter("ch_hm2_9", "higher_math_2", 9, "সমতলে বস্তুকণার গতি (Dynamics)", "Dynamics", true, 10),

        // Biology 1st Paper (Botany)
        Chapter("ch_bio1_1", "biology_1", 1, "কোষ ও এর গঠন", "Cell & Structure", true, 10),
        Chapter("ch_bio1_2", "biology_1", 2, "কোষ বিভাজন", "Cell Division", true, 8),
        Chapter("ch_bio1_4", "biology_1", 4, "অণুজীব (Microorganisms)", "Microorganisms", true, 8),
        Chapter("ch_bio1_7", "biology_1", 7, "নগ্নবীজী ও আবৃতবীজী উদ্ভিদ", "Gymnosperms & Angiosperms", true, 8),
        Chapter("ch_bio1_8", "biology_1", 8, "টিস্যু ও টিস্যুতন্ত্র", "Tissues & Tissue Systems", true, 8),
        Chapter("ch_bio1_9", "biology_1", 9, "উদ্ভিদ শারীরতত্ত্ব", "Plant Physiology", true, 10),
        Chapter("ch_bio1_11", "biology_1", 11, "জীবপ্রযুক্তি (Biotechnology)", "Biotechnology", true, 8),

        // Biology 2nd Paper (Zoology)
        Chapter("ch_bio2_1", "biology_2", 1, "প্রাণীর বিভিন্নতা ও শ্রেণিবিন্যাস", "Animal Diversity", true, 8),
        Chapter("ch_bio2_2", "biology_2", 2, "প্রাণীর পরিচিতি (হাইড্রা, ঘাসফড়িং, রুই মাছ)", "Animal Types", true, 12),
        Chapter("ch_bio2_3", "biology_2", 3, "পরিপাক ও শোষণ", "Digestion & Absorption", true, 8),
        Chapter("ch_bio2_4", "biology_2", 4, "রক্ত ও সংবহন", "Blood & Circulation", true, 10),
        Chapter("ch_bio2_5", "biology_2", 5, "শ্বাসক্রিয়া ও শ্বসন", "Respiration", true, 8),
        Chapter("ch_bio2_11", "biology_2", 11, "জিনতত্ত্ব ও বিবর্তন", "Genetics & Evolution", true, 10),

        // Bangla 1st Paper
        Chapter("ch_ban1_g1", "bangla_1", 1, "অপরিচিতা (রবীন্দ্রনাথ ঠাকুর)", "Aparichita", true, 6),
        Chapter("ch_ban1_g2", "bangla_1", 2, "বিলাসী (শরৎচন্দ্র চট্টোপাধ্যায়)", "Bilashi", true, 6),
        Chapter("ch_ban1_g3", "bangla_1", 3, "আমার পথ (কাজী নজরুল ইসলাম)", "Amar Poth", true, 6),
        Chapter("ch_ban1_g4", "bangla_1", 4, "মানবকল্যাণ (আবুল ফজল)", "Manob Kalyan", true, 5),
        Chapter("ch_ban1_g5", "bangla_1", 5, "মাসি-পিসি (মানিক বন্দ্যোপাধ্যায়)", "Mashi Pishi", true, 6),
        Chapter("ch_ban1_g6", "bangla_1", 6, "বায়ান্নর দিনগুলো (শেখ মুজিবুর রহমান)", "Bayannor Dingulo", true, 6),
        Chapter("ch_ban1_g7", "bangla_1", 7, "রেইনকোট (আখতারুজ্জামান ইলিয়াস)", "Raincoat", true, 6),
        Chapter("ch_ban1_p1", "bangla_1", 8, "সোনার তরী (কবিতা)", "Sonar Tori", true, 6),
        Chapter("ch_ban1_p2", "bangla_1", 9, "বিদ্রোহী (কাজী নজরুল ইসলাম)", "Bidrohi", true, 6),
        Chapter("ch_ban1_p3", "bangla_1", 10, "তাহারেই পড়ে মনে (সুফিয়া কামাল)", "Taharei Pore Mone", true, 5),
        Chapter("ch_ban1_p4", "bangla_1", 11, "১৮ বছর বয়স (সুকান্ত ভট্টাচার্য)", "Atharo Bochor Boyos", true, 5),
        Chapter("ch_ban1_s1", "bangla_1", 12, "উপন্যাস: লালসালু (সৈয়দ ওয়ালীউল্লাহ)", "Lalsalu Novel", true, 12),
        Chapter("ch_ban1_s2", "bangla_1", 13, "নাটক: সিরাজউদ্দৌলা (সিকান্দার আবু জাফর)", "Sirajuddaula Drama", true, 12),

        // Bangla 2nd Paper
        Chapter("ch_ban2_1", "bangla_2", 1, "বাংলা উচ্চারণের নিয়ম", "Pronunciation Rules", true, 6),
        Chapter("ch_ban2_2", "bangla_2", 2, "বাংলা বানানের নিয়ম (প্রমিত)", "Spelling Rules", true, 6),
        Chapter("ch_ban2_3", "bangla_2", 3, "ব্যাকরণিক শব্দশ্রেণি", "Grammatical Word Classes", true, 8),
        Chapter("ch_ban2_4", "bangla_2", 4, "শব্দ গঠন (উপসর্গ ও সমাস)", "Word Formation & Samas", true, 10),
        Chapter("ch_ban2_5", "bangla_2", 5, "বাক্যতত্ত্ব ও বাক্য রূপান্তর", "Syntax & Transformation", true, 8),
        Chapter("ch_ban2_6", "bangla_2", 6, "বাংলা ভাষার অপপ্রয়োগ ও শুদ্ধ প্রয়োগ", "Common Errors & Corrections", true, 6),

        // English 1st & 2nd
        Chapter("ch_eng1_1", "english_1", 1, "People or Personalities (Nelson Mandela)", "Mandela Unit", true, 6),
        Chapter("ch_eng1_2", "english_1", 2, "Dreams (Poem & Theory)", "Dreams", true, 5),
        Chapter("ch_eng1_3", "english_1", 3, "Traffic Education & Road Safety", "Traffic Rules", true, 6),
        Chapter("ch_eng1_4", "english_1", 4, "Human Rights & Child Labor", "Human Rights", true, 6),
        Chapter("ch_eng2_1", "english_2", 1, "Prepositions & Special Phrases", "Prepositions", true, 8),
        Chapter("ch_eng2_2", "english_2", 2, "Right Form of Verbs", "Right Form of Verbs", true, 10),
        Chapter("ch_eng2_3", "english_2", 3, "Modifiers (Pre & Post Modifiers)", "Modifiers", true, 8),
        Chapter("ch_eng2_4", "english_2", 4, "Sentence Connectors & Linkers", "Connectors", true, 8),
        Chapter("ch_eng2_5", "english_2", 5, "Synonym and Antonym", "Synonyms & Antonyms", true, 8),

        // Accounting 1st Paper
        Chapter("ch_acc1_1", "accounting_1", 1, "হিসাববিজ্ঞান পরিচিতি ও নীতিমালা", "Introduction to Accounting", true, 6),
        Chapter("ch_acc1_2", "accounting_1", 2, "হিসাবের বইসমূহ (জাবেদা, খতিয়ান, নগদান)", "Books of Accounts", true, 14),
        Chapter("ch_acc1_3", "accounting_1", 3, "ব্যাংক সমন্বয় বিবরণী", "Bank Reconciliation", true, 10),
        Chapter("ch_acc1_4", "accounting_1", 4, "রেওয়ামিল ও ভুল সংশোধনী", "Trial Balance", true, 10),
        Chapter("ch_acc1_7", "accounting_1", 7, "কার্যপত্র (Work Sheet)", "Work Sheet", true, 12),
        Chapter("ch_acc1_8", "accounting_1", 8, "দৃশ্যমান ও অদৃশ্যমান সম্পদের হিসাব (অবচয়)", "Depreciation Accounting", true, 10),

        // Business Organization 1st Paper
        Chapter("ch_bus1_1", "business_org_1", 1, "ব্যবসায়ের মৌলিক ধারণা", "Basic Concepts of Business", true, 6),
        Chapter("ch_bus1_2", "business_org_1", 2, "ব্যবসায়ের পরিবেশ", "Business Environment", true, 6),
        Chapter("ch_bus1_3", "business_org_1", 3, "একমালিকানা ব্যবসায়", "Sole Proprietorship", true, 6),
        Chapter("ch_bus1_4", "business_org_1", 4, "অংশীদারি ব্যবসায়", "Partnership Business", true, 10),
        Chapter("ch_bus1_5", "business_org_1", 5, "যৌথ মূলধনী কোম্পানি ব্যবসায়", "Joint Stock Company", true, 12),
        Chapter("ch_bus1_6", "business_org_1", 6, "সমবায় সমিতি", "Cooperative Society", true, 8),

        // Civics 1st Paper
        Chapter("ch_civ1_1", "civics_1", 1, "পৌরনীতি ও সুশাসন পরিচিতি", "Intro to Civics", true, 6),
        Chapter("ch_civ1_3", "civics_1", 3, "মূল্যবোধ, আইন, স্বাধীনতা ও সাম্য", "Values, Law & Liberty", true, 8),
        Chapter("ch_civ1_4", "civics_1", 4, "ই-গভর্ন্যান্স ও সুশাসন", "E-Governance & Good Governance", true, 6),
        Chapter("ch_civ1_7", "civics_1", 7, "সরকার কাঠামো ও অঙ্গসমূহ", "Organs of Government", true, 10)
    )

    val topics: List<Topic> = listOf(
        // ICT - Chapter 3 (Number System & Digital Device)
        Topic("top_ict_3_1", "ch_ict_3", 1, "সংখ্যা পদ্ধতির প্রকারভেদ ও রূপান্তর (দশমিক, বাইনারি, অক্টাল, হেক্সাডেসিমেল)", listOf("দশমিক থেকে অন্যান্য", "অন্যান্য থেকে দশমিক", "বাইনারি থেকে অক্টাল/হেক্সাডেসিমেল রূপান্তর"), true, 60),
        Topic("top_ict_3_2", "ch_ict_3", 2, "চিহ্নযুক্ত সংখ্যা ও ২-এর পরিপূরক (2's Complement)", listOf("১-এর পরিপূরক গঠন", "২-এর পরিপূরক নিয়মে যোগ ও বিয়োগ", "ওভারফ্লো সমস্যা"), true, 60),
        Topic("top_ict_3_3", "ch_ict_3", 3, "বুলিয়ান অ্যালজেবরা ও ডিমরগ্যানের উপপাদ্য", listOf("মৌলিক উপপাদ্যসমূহ", "ডিমরগ্যানের সূত্র প্রমাণ", "ফাংশন সরলীকরণ"), true, 50),
        Topic("top_ict_3_4", "ch_ict_3", 4, "লজিক গেট (মৌলিক ও সার্বজনীন গেট)", listOf("AND, OR, NOT গেট", "NAND ও NOR সার্বজনীনতা প্রমাণ", "XOR ও XNOR গেট"), true, 60),
        Topic("top_ict_3_5", "ch_ict_3", 5, "এনকোডার, ডিকোডার, অ্যাডার ও ফ্লিপ-ফ্লপ", listOf("হাফ অ্যাডার ও ফুল অ্যাডার বাস্তবায়ন", "৩ টু ৮ ডিকোডার", "৮ টু ৩ এনকোডার"), true, 50),

        // ICT - Chapter 5 (C Programming)
        Topic("top_ict_5_1", "ch_ict_5", 1, "প্রোগ্রামিং ভাষার স্তর ও অনুবাদক প্রোগ্রাম", listOf("মেশিন ভাষা ও অ্যাসেম্বলি ভাষা", "কম্পাইলার, ইন্টারপ্রেটার ও অ্যাসেম্বলার পার্থক্য"), true, 45),
        Topic("top_ict_5_2", "ch_ict_5", 2, "অ্যালগরিদম ও ফ্লোচার্ট অঙ্কন", listOf("মৌলিক প্রতীকসমূহ", "তিনটি সংখ্যার মধ্যে বড় নির্ণয়", "ধারার যোগফল ও লিপ ইয়ার ফ্লোচার্ট"), true, 50),
        Topic("top_ict_5_3", "ch_ict_5", 3, "C ভাষার চলক, ডেটা টাইপ ও ইনপুট-আউটপুট (printf, scanf)", listOf("int, float, char", "ফরমেট স্পেসিফায়ার", "অপারেটর ও এক্সপ্রেশন"), true, 50),
        Topic("top_ict_5_4", "ch_ict_5", 4, "কন্ডিশনাল স্টেটমেন্ট (if, if-else, switch)", listOf("জোড়/বিজোড় নির্ণয়", "ত্রিভুজের ক্ষেত্রফল", "গ্রেড পয়েন্ট নির্ণয়"), true, 60),
        Topic("top_ict_5_5", "ch_ict_5", 5, "লুপ কন্ট্রোল স্টেটমেন্ট (for, while, do-while)", listOf("ধারার যোগফল (১+২+৩...)", "ফ্যাক্টোরিয়াল ও মৌলিক সংখ্যা নির্ণয়"), true, 60),

        // Physics 1st - Chapter 2 (Vector)
        Topic("top_phy1_2_1", "ch_phy1_2", 1, "ভেক্টরের প্রকারভেদ ও অবস্থান ভেক্টর", listOf("একক ভেক্টর ও আয়ত একক ভেক্টর", "নাল ভেক্টর ও বিপরীত ভেক্টর"), false, 40),
        Topic("top_phy1_2_2", "ch_phy1_2", 2, "ভেক্টর যোজন ও সামান্তরিক সূত্র", listOf("লব্ধির মান ও দিক নির্ণয়", "নদী ও নৌকার পারাপার (ন্যূনতম দূরত্ব ও ন্যূনতম সময়)"), true, 70),
        Topic("top_phy1_2_3", "ch_phy1_2", 3, "ভেক্টর বিভাজন ও উপাংশ", listOf("আনুভূমিক ও উল্লম্ব উপাংশ", "লন রোলার টানা ও ঠেলার ব্যাখ্যা"), true, 45),
        Topic("top_phy1_2_4", "ch_phy1_2", 4, "ডট গুণন ও ক্রস গুণন (স্কেলার ও ভেক্টর গুণন)", listOf("উভয় ভেক্টর পরস্পর লম্ব হওয়ার শর্ত", "সমান্তরাল হওয়ার শর্ত", "ত্রিভুজ ও সামান্তরিকের ক্ষেত্রফল নির্ণয়"), true, 60),
        Topic("top_phy1_2_5", "ch_phy1_2", 5, "ভেক্টর ক্যালকুলাস (গ্র্যাডিয়েন্ট, ডাইভারজেন্স ও কার্ল)", listOf("স্কেলার ফিল্ড ও ভেক্টর ফিল্ড", "সোলেনয়ডাল ও অঘূর্ণনশীল শর্ত"), true, 50),

        // Physics 1st - Chapter 4 (Newtonian Mechanics)
        Topic("top_phy1_4_1", "ch_phy1_4", 1, "বলের ধারণা ও নিউটনের গতির সূত্রাবলী", listOf("নিউটনের ২য় সূত্র থেকে F = ma প্রতিপাদন", "বলের ঘাত ও ঘাত বল"), true, 50),
        Topic("top_phy1_4_2", "ch_phy1_4", 2, "রৈখিক ভরবেগের সংরক্ষণ সূত্র ও সংঘর্ষ", listOf("বন্দুকের পশ্চাৎ বেগ নির্ণয়", "স্থিতিস্থাপক ও অস্থিতিস্থাপক সংঘর্ষের গাণিতিক সমস্যা"), true, 60),
        Topic("top_phy1_4_3", "ch_phy1_4", 3, "কৌণিক গতিবিদ্যা ও জড়তার ভ্রামক", listOf("কৌণিক বেগ ও ত্বরণ", "টর্ক (Torque)", "চক্রগতির ব্যাসার্ধ ও সমান্তরাল/লম্ব অক্ষ উপপাদ্য"), true, 60),
        Topic("top_phy1_4_4", "ch_phy1_4", 4, "কেন্দ্রমুখী বল ও রাস্তার ব্যাংকিং (Banking of Roads)", listOf("ব্যাংকিং কোণ নির্ণয় (tan θ = v²/rg)", "গাড়ি ও ট্রেনের নিরাপদ বাঁক নেওয়ার শর্ত"), true, 70),

        // Physics 2nd - Chapter 1 (Thermodynamics)
        Topic("top_phy2_1_1", "ch_phy2_1", 1, "তাপগতিবিদ্যার শূন্যতম সূত্র ও তাপমাত্রা পরিমাপ", listOf("তাপীয় সম্যাবস্থা", "থার্মোমিটারের মূলনীতি ও স্কেল রূপান্তর"), false, 40),
        Topic("top_phy2_1_2", "ch_phy2_1", 2, "তাপগতিবিদ্যার ১ম সূত্র ও বিভিন্ন প্রক্রিয়া", listOf("dQ = dU + dW", "সমোষ্ণ ও রুদ্ধতাপীয় প্রক্রিয়া (P-V লেখচিত্র ও কাজের সমীকরণ)"), true, 60),
        Topic("top_phy2_1_3", "ch_phy2_1", 3, "মোলার আপেক্ষিক তাপ (Cp ও Cv)", listOf("Cp - Cv = R প্রমাণ", "গ্যাসীয় অনুপাত γ (গামা)"), true, 50),
        Topic("top_phy2_1_4", "ch_phy2_1", 4, "কার্নো চক্র ও তাপীয় ইঞ্জিনের দক্ষতা", listOf("চারটি ধাপের কাজের বিশ্লেষণ", "দক্ষতা η = 1 - T2/T1", "রেফ্রিজারেটরের কর্মদক্ষতা গুণাঙ্ক"), true, 65),
        Topic("top_phy2_1_5", "ch_phy2_1", 5, "তাপগতিবিদ্যার ২য় সূত্র ও এন্ট্রপি (Entropy)", listOf("এন্ট্রপির পরিবর্তন নির্ণয় (dS = dQ/T)", "রূদ্ধতাপীয় প্রক্রিয়ায় এন্ট্রপির স্থিরতা"), true, 60),

        // Chemistry 1st - Chapter 2 (Qualitative Chemistry)
        Topic("top_chem1_2_1", "ch_chem1_2", 1, "রাদারফোর্ড ও বোর পরমাণু মডেলের তুলনা", listOf("বোর মডেলের স্বীকার্য", "বোর ব্যাসার্ধ ও শক্তির সমীকরণ", "মডেলের সীমাবদ্ধতা"), true, 50),
        Topic("top_chem1_2_2", "ch_chem1_2", 2, "কোয়ান্টাম সংখ্যা ও অরবিটালে ইলেকট্রন বিন্যাস", listOf("চারটি কোয়ান্টাম সংখ্যার তাত্পর্য", "আউফবাউ নীতি, হুন্ডের নিয়ম ও পাউলির বর্জন নীতি"), true, 60),
        Topic("top_chem1_2_3", "ch_chem1_2", 3, "হাইড্রোজেনের পারমাণবিক বর্ণালী ও রিডবার্গ ধ্রুবক", listOf("লাইম্যান, বামার, প্যাসচেন সিরিজ", "তরঙ্গদৈর্ঘ্য ও ফোটনের শক্তি গণনা"), true, 60),
        Topic("top_chem1_2_4", "ch_chem1_2", 4, "দ্রাব্যতা ও দ্রাব্যতা গুণফল (Ksp & Kip)", listOf("সম-আয়ন প্রভাব", "অধঃক্ষেপ পড়ার গাণিতিক শর্ত (Kip > Ksp)"), true, 70),
        Topic("top_chem1_2_5", "ch_chem1_2", 5, "আয়ন শনাক্তকরণ ও ক্রোমাটোগ্রাফি", listOf("শিখা পরীক্ষা (Flame test)", "ক্যাটায়ন ও অ্যানায়ন পৃথকীকরণ", "কাগজ ক্রোমাটোগ্রাফির Rf মান"), true, 45),

        // Chemistry 2nd - Chapter 2 (Organic Chemistry)
        Topic("top_chem2_2_1", "ch_chem2_2", 1, "জৈব যৌগের নামকরণ (IUPAC পদ্ধতি)", listOf("অ্যালকেন, অ্যালকিন, অ্যালকাইন", "অ্যালকোহল, অ্যালডিহাইড, কিটোন ও কার্বক্সিলিক অ্যাসিডের নাম"), true, 60),
        Topic("top_chem2_2_2", "ch_chem2_2", 2, "জৈব সমাণুতা (গাঠনিক ও স্টেরিও সমাণুতা)", listOf("জ্যামিতিক সমাণুতা (সিস-ট্রান্স)", "আলোক সমাণুতা, কাইরাল কার্বন ও এনানশিওমার"), true, 65),
        Topic("top_chem2_2_3", "ch_chem2_2", 3, "অ্যালকেনের বিক্রিয়া ও মারকনিকভের নীতি", listOf("অসম্পৃক্ততার পরীক্ষা (ব্রোমিন ও বেয়ার পরীক্ষা)", "মারকনিকভ ও বিপরীত মারকনিকভ নিয়ম"), true, 60),
        Topic("top_chem2_2_4", "ch_chem2_2", 4, "বেনজিন ও অ্যারোমেটিক প্রতিস্থাপন বিক্রিয়া", listOf("হেকেল নিয়ম (4n+2)", "নাইট্রেশন, হ্যালোজেনেশন ও ফ্রিডেল-ক্রাফটস বিক্রিয়া", "অর্থো-প্যারা ও মেটা নির্দেশক গ্রুপ"), true, 70),
        Topic("top_chem2_2_5", "ch_chem2_2", 5, "অ্যালকোহল ও কার্বনিল যৌগের শনাক্তকারী পরীক্ষা", listOf("লুকাস বিকারক দিয়ে ১°, ২°, ৩° অ্যালকোহল পার্থক্য", "টলেন বিকারক ও ফেহলিং দ্রবণ পরীক্ষা"), true, 65),

        // Higher Math 1st - Chapter 1 (Matrix & Determinant)
        Topic("top_hm1_1_1", "ch_hm1_1", 1, "ম্যাট্রিক্সের প্রকারভেদ ও যোগ-বিয়োগ", listOf("সমমাত্রিক, প্রতিসম, বিপ্রতিসম ম্যাট্রিক্স", "স্কেলার গুণন ও স্কেলার ম্যাট্রিক্স"), false, 40),
        Topic("top_hm1_1_2", "ch_hm1_1", 2, "ম্যাট্রিক্সের গুণন ও শর্তাবলী", listOf("গুণনের যোগ্যতা শর্ত", "AB ≠ BA যাচাই", "ম্যাট্রিক্সের বহুপদী মান নির্ণয়"), true, 50),
        Topic("top_hm1_1_3", "ch_hm1_1", 3, "নির্ণায়কের মান নির্ণয় ও বিস্তার", listOf("নির্ণায়কের ধর্মাবলী ব্যবহার করে মান শূন্য প্রমাণ", "সাধারণ গুণনীয়ক বের করা"), true, 60),
        Topic("top_hm1_1_4", "ch_hm1_1", 4, "ব্যতিক্রমী ম্যাট্রিক্স, বিপরীত ম্যাট্রিক্স (Inverse Matrix)", listOf("সহগুণক ও অ্যাডজয়েন্ট ম্যাট্রিক্স", "A⁻¹ = adj(A)/|A|"), true, 65),
        Topic("top_hm1_1_5", "ch_hm1_1", 5, "ক্রেমারের নিয়মে একঘাত সমীকরণ জোটের সমাধান", listOf("Dx, Dy, Dz নির্ণয়", "অদ্বিতীয় সমাধান যাচাই"), true, 55),

        // Higher Math 1st - Chapter 9 (Differentiation)
        Topic("top_hm1_9_1", "ch_hm1_9", 1, "ফাংশনের সীমা (Limit)", listOf("0/0 ও অসংজ্ঞায়িত আকার নিরসন", "ত্রিকোণমিতিক লিমিট lim(x->0) sinx/x = 1"), true, 50),
        Topic("top_hm1_9_2", "ch_hm1_9", 2, "মূল নিয়মে অন্তরজ নির্ণয়", listOf("sin x, cos x, e^x, ln x, x^n এর মূল নিয়মে অন্তরজ প্রমাণ"), true, 60),
        Topic("top_hm1_9_3", "ch_hm1_9", 3, "চেইন রুল ও অব্যক্ত ফাংশনের অন্তরীকরণ", listOf("ফাংশনের ফাংশন অন্তরীকরণ", "dy/dx বের করার কৌশল"), true, 60),
        Topic("top_hm1_9_4", "ch_hm1_9", 4, "পর্যায়ক্রমিক অন্তরীকরণ ও লিভনিজের উপপাদ্য", listOf("২য় ও ৩য় অন্তরজ নির্ণয়", "প্রমাণভিত্তিক সমস্যাসমূহ"), true, 65),
        Topic("top_hm1_9_5", "ch_hm1_9", 5, "গুরুমান ও লঘুমান (Maxima & Minima)", listOf("ফাংশনের চরম মান নির্ণয়", "ব্যবহারিক বাস্তব সমস্যা সমাধান"), true, 70),

        // Biology 1st (Botany) - Chapter 1 (Cell & Structure)
        Topic("top_bio1_1_1", "ch_bio1_1", 1, "কোষপ্রাচীর ও প্লাজমামেমব্রেন (ফ্লুইড মোজাইক মডেল)", listOf("সিঙ্গার ও নিকলসন মডেল", "ফসফোলিপিড বাইলেয়ার ও প্রোটিন"), true, 50),
        Topic("top_bio1_1_2", "ch_bio1_1", 2, "মাইটোকন্ড্রিয়া ও ক্লোরোপ্লাস্টের সূক্ষ্ম গঠন", listOf("এটিপি উৎপাদন ও ক্রিস্টি", "গ্রানা, স্ট্রোমা ও থাইলাকয়েড"), true, 55),
        Topic("top_bio1_1_3", "ch_bio1_1", 3, "ডিএনএ (DNA) এর ভৌত গঠন ও ওয়াটসন-ক্রিক মডেল", listOf("ডাবল হেলিক্স মডেল", "নাইট্রোজেনাস বেস ও হাইড্রোজেন বন্ধন"), true, 60),
        Topic("top_bio1_1_4", "ch_bio1_1", 4, "ডিএনএ অনুলিপন (Replication) ও ট্রান্সক্রিপশন", listOf("অর্ধ-সংরক্ষণশীল পদ্ধতি", "এমআরএনএ (mRNA) তৈরি"), true, 60),
        Topic("top_bio1_1_5", "ch_bio1_1", 5, "ট্রান্সলেশন ও জেনেটিক কোড", listOf("প্রোটিন সংশ্লেষণ প্রক্রিয়া", "স্টার্ট কোডন ও স্টপ কোডন"), true, 50),

        // Bangla 1st - Aparichita
        Topic("top_ban1_g1_1", "ch_ban1_g1", 1, "অনুপমের চরিত্র ও আত্মকথন", listOf("উচ্চশিক্ষিত কিন্তু পরনির্ভরশীল ব্যক্তিত্ব", "মামার প্রভাব ও সামাজিক অবস্থান"), true, 45),
        Topic("top_ban1_g1_2", "ch_ban1_g1", 2, "শম্ভুনাথ সেন ও কল্যাণীর ব্যক্তিত্ব", listOf("যৌতুক প্রথার বিরুদ্ধে প্রতিরোধ", "কল্যাণীর আত্মমর্যাদাবোধ ও দেশপ্রেম"), true, 50),
        Topic("top_ban1_g1_3", "ch_ban1_g1", 3, "তৎকালীন বাঙালি সমাজের সংকীর্ণতা ও যৌতুক প্রথা", listOf("সমাজের সংস্কার ও নৈতিক অধঃপতন", "গল্পের মূল বার্তা ও চেতনা"), true, 45),

        // Bangla 1st - Lalsalu
        Topic("top_ban1_s1_1", "ch_ban1_s1", 1, "মজিদের মহব্বতনগর গ্রামে আগমন ও মোদাসসের পীরের মাজার", listOf("ধর্মকে পুঁজি করে অস্তিত্ব রক্ষার চক্রান্ত", "মানুষের ধর্মান্ধতা ও সরল বিশ্বাসের সুযোগ গ্রহণ"), true, 55),
        Topic("top_ban1_s1_2", "ch_ban1_s1", 2, "খালেকের ভূমিকা, রহিমা ও জমিলা চরিত্র বিশ্লেষণ", listOf("রহিমার নিঃশর্ত আনুগত্য", "জমিলার অবাধ্যতা ও মজিদের ভীতি"), true, 60),
        Topic("top_ban1_s1_3", "ch_ban1_s1", 3, "উপন্যাসের সামাজিক ও মানসিক দ্বন্দ্ব", listOf("কুসংস্কার বনাম মানবিক চেতনা", "লালসালু কাপড়ের প্রতীকী তাৎপর্য"), true, 50),

        // Accounting 1st - Chapter 2 (Books of Accounts)
        Topic("top_acc1_2_1", "ch_acc1_2", 1, "লেনদেন শনাক্তকরণ ও হিসাব সমীকরণ (A = L + OE)", listOf("লেনদেনের দ্বৈত সত্তা", "সম্পদ, দায় ও মালিকানা স্বত্বে প্রভাব"), true, 50),
        Topic("top_acc1_2_2", "ch_acc1_2", 2, "জাবেদা ও বিশেষ জাবেদা (ক্রয়, বিক্রয় জাবেদা)", listOf("ডেবিট-ক্রেডিট নির্ণয়ের স্বর্ণসূত্র ও আধুনিক নিয়ম", "বাট্টার হিসাবভুক্তি"), true, 60),
        Topic("top_acc1_2_3", "ch_acc1_2", 3, "খতিয়ান ও টি-ছক / চলমান জের ছক", listOf("খতিয়ানভুক্তকরণ ও জের টানা", "হিসাবের উদ্বৃত্ত যাচাই"), true, 55),
        Topic("top_acc1_2_4", "ch_acc1_2", 4, "তিন ঘরা নগদান বই ও নগদ বাট্টা", listOf("কন্ট্রা এন্ট্রি (Contra entry)", "ব্যাংক জমাতিরিক্ত ও বাট্টা"), true, 65)
    )

    fun getChaptersForSubject(subjectId: String): List<Chapter> {
        return chapters.filter { it.subjectId == subjectId }
    }

    fun getTopicsForChapter(chapterId: String): List<Topic> {
        return topics.filter { it.chapterId == chapterId }
    }

    fun getAllTopics(): List<Topic> = topics
}
