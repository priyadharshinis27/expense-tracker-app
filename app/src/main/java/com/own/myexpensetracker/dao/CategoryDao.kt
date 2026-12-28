package com.own.myexpensetracker.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.own.myexpensetracker.model.Category
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    // CREATE
    @Insert
    suspend fun saveCategory(category: Category)

    // READ
    @Query("SELECT * FROM category")
    fun getAllCategories(): Flow<List<Category>>

    // UPDATE
    @Update
    suspend fun updateCategory(category: Category)

    // DELETE
    @Delete
    suspend fun deleteCategory(category: Category)
}