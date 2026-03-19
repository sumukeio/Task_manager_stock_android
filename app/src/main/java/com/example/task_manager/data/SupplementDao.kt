package com.example.task_manager.data // 你的包名

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * 补剂表的数据访问对象 (DAO)
 */
@Dao
interface SupplementDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(supplement: Supplement)

    @Update
    suspend fun update(supplement: Supplement)

    @Delete
    suspend fun delete(supplement: Supplement)

    /**
     * 获取所有补剂计划, 按 displayOrder (时间) 排序
     */
    @Query("SELECT * FROM supplements ORDER BY displayOrder ASC")
    fun getAllSupplements(): Flow<List<Supplement>>
}