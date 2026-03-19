package com.example.task_manager.data // 替换 "com.your.package.name" 为你的包名

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Date

class Converters {
    private val gson = Gson()

    // --- 日期转换 ---
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    // --- 习惯打卡Map转换 (转为JSON字符串) ---
    @TypeConverter
    fun fromCheckInMap(checkIns: Map<String, Boolean>?): String? {
        return gson.toJson(checkIns)
    }

    @TypeConverter
    fun toCheckInMap(json: String?): Map<String, Boolean>? {
        if (json == null) {
            return emptyMap()
        }
        val type = object : TypeToken<Map<String, Boolean>>() {}.type
        return gson.fromJson(json, type)
    }
}