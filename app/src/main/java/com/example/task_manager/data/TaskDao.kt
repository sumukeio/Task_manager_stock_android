package com.example.task_manager.data // 替换 "com.your.package.name" 为你的包名

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    // 插入任务
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: Task): Long

    // 更新任务
    @Update
    suspend fun update(task: Task)

    // 删除任务
    @Delete
    suspend fun delete(task: Task)

    // 根据ID获取单个任务
    @Query("SELECT * FROM tasks WHERE id = :taskId")
    fun getTaskById(taskId: Long): Flow<Task?>

    // 获取所有任务，按 displayOrder 排序
    @Query("SELECT * FROM tasks ORDER BY displayOrder ASC")
    fun getAllTasks(): Flow<List<Task>>

    // 获取某个父任务下的所有子任务
    @Query("SELECT * FROM tasks WHERE parentId = :parentId ORDER BY displayOrder ASC")
    fun getSubTasks(parentId: Long): Flow<List<Task>>
}