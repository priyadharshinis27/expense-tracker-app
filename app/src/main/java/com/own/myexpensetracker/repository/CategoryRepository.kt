package com.own.myexpensetracker.repository

import com.own.myexpensetracker.dao.CategoryDao
import com.own.myexpensetracker.model.Category
import kotlinx.coroutines.flow.Flow

class CategoryRepository (private val categoryDao: CategoryDao)
{
    fun getAllCategories(): Flow<List<Category>> {
        return categoryDao.getAllCategories()
    }

    suspend fun saveCategory(category: Category) {
        categoryDao.saveCategory(category)
    }
    
    suspend fun deleteCategory(category: Category) {
        categoryDao.deleteCategory(category)
    }
}