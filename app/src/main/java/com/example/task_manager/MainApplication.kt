package com.example.task_manager

import android.app.Application
import com.example.task_manager.data.AppDatabase
import com.example.task_manager.data.Repository

class MainApplication : Application() {

    // 使用 lazy 确保数据库只在第一次需要时才被初始化
    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }

    // 新增：创建 Repository 单例
    // 它会持有 Application 上下文 (用于 SharedPreferences) 和所有的 DAO
    val repository: Repository by lazy {
        Repository(
            this, // 传入 Application
            database.taskDao(),
            database.habitDao(),
            database.supplementDao()
        )
    }

    override fun onCreate() {
        super.onCreate()
        // 你可以在这里预加载数据库等
    }
}