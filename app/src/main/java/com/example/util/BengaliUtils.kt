package com.example.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object BengaliUtils {
    private val bnDigits = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')

    fun toBn(number: Int): String {
        return toBn(number.toString())
    }

    fun toBn(number: Long): String {
        return toBn(number.toString())
    }

    fun toBn(text: String): String {
        val sb = StringBuilder()
        for (ch in text) {
            if (ch in '0'..'9') {
                sb.append(bnDigits[ch - '0'])
            } else {
                sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun formatMinutesBn(minutes: Int): String {
        if (minutes < 60) {
            return "${toBn(minutes)} মিনিট"
        }
        val hours = minutes / 60
        val remainingMinutes = minutes % 60
        return if (remainingMinutes == 0) {
            "${toBn(hours)} ঘণ্টা"
        } else {
            "${toBn(hours)} ঘণ্টা ${toBn(remainingMinutes)} মিনিট"
        }
    }

    fun getTodayDateString(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(Date())
    }

    fun formatDateBn(dateString: String): String {
        return try {
            val parts = dateString.split("-")
            if (parts.size == 3) {
                val year = toBn(parts[0])
                val month = when (parts[1]) {
                    "01" -> "জানুয়ারি"
                    "02" -> "ফেব্রুয়ারি"
                    "03" -> "মার্চ"
                    "04" -> "এপ্রিল"
                    "05" -> "মে"
                    "06" -> "জুন"
                    "07" -> "জুলাই"
                    "08" -> "আগস্ট"
                    "09" -> "সেপ্টেম্বর"
                    "10" -> "অক্টোবর"
                    "11" -> "নভেম্বর"
                    "12" -> "ডিসেম্বর"
                    else -> parts[1]
                }
                val day = toBn(parts[2].toIntOrNull() ?: 1)
                "$day $month, $year"
            } else {
                toBn(dateString)
            }
        } catch (e: Exception) {
            toBn(dateString)
        }
    }

    fun calculateDaysRemaining(targetEpochMillis: Long): Long {
        val now = System.currentTimeMillis()
        val diff = targetEpochMillis - now
        return if (diff > 0) diff / (1000 * 60 * 60 * 24) else 0L
    }
}
