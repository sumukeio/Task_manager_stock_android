package com.example.task_manager.data // 替换 "com.your.package.name" 为你的包名

import androidx.room.Entity
import androidx.room.PrimaryKey

// @Entity 告诉 Room 这是一个数据库表
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,             // 任务ID
    var content: String,          // 任务内容
    var duration: Int,            // 设定的总时长 (秒)
    var timer: Int,               // 当前剩余时长 (秒)
    var status: String,           // "unstarted", "in_progress", "completed"
    var isParent: Boolean,        // 是否为父任务
    var parentId: Long?,          // 父任务ID, null代表一级任务
    var collapsed: Boolean,       // 是否折叠
    var displayOrder: Int = 0     // 用于排序，替代数组索引
)