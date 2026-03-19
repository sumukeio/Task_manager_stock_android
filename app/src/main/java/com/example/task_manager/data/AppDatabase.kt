package com.example.task_manager.data // 你的包名

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

// 1. 在 entities 数组中添加 Supplement::class
// 2. 数据库版本 'version' 必须增加, (从 1 变为 2)
@Database(entities = [Task::class, Habit::class, Supplement::class], version = 2)
@TypeConverters(Converters::class) // 转换器已存在, 可以复用
abstract class AppDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
    abstract fun habitDao(): HabitDao
    abstract fun supplementDao(): SupplementDao // 3. 添加新的 DAO 接口

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                    // 4. 重要!
                    //    因为我们修改了数据库结构 (增加了 'supplements' 表),
                    //    所以我们必须告诉 Room 如何处理版本升级。
                    //    在开发阶段, 最简单的方法是销毁旧数据并重建数据库。
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}