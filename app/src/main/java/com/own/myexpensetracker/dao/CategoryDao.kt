package com.own.myexpensetracker.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.own.myexpensetracker.model.Category
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    // CREATE
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun saveCategory(category: Category): Long

    // READ
    @Query("SELECT * FROM category")
    fun getAllCategories(): Flow<List<Category>>

    // UPDATE
    @Update
    suspend fun updateCategory(category: Category): Int

    // DELETE
    @Delete
    suspend fun deleteCategory(category: Category): Int
}