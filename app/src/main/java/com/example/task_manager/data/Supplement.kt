package com.example.task_manager.data // 你的包名

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 代表一个补剂服用计划 (用于健康管理模块)
 *
 * @property id 唯一ID
 * @property name 补剂名称, e.g., "维生素C"
 * @property dosage 剂量, e.g., "500mg"
 * @property timeSlot 服用时间段, e.g., "08:00" or "早餐后"
 * @property displayOrder 用于在列表中按时间排序
 * @property routineType 补剂类型: "ALL" (每日), "A" (A日), "B" (B日)
 * @property logs 存储服用记录, Key: "YYYY-MM-DD", Value: (Boolean)isTaken
 * Room 会使用我们之前创建的 Converters.kt 来存取这个字段
 */
@Entity(tableName = "supplements")
data class Supplement(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    var name: String,
    var dosage: String,
    var timeSlot: String,
    var displayOrder: Int = 0,
    var routineType: String = "ALL", // <-- 新增字段, 默认为 "ALL"
    var logs: Map<String, Boolean>
)