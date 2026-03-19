package com.example.task_manager.data // 替换 "com.your.package.name" 为你的包名

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    var name: String,
    val createdAt: Date,           // 创建日期
    // Map<String, Boolean> 存储打卡记录 ("YYYY-MM-DD" -> true/false)
    // Room 会使用 Converters.kt 来存取这个字段
    var checkIns: Map<String, Boolean>
)