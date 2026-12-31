package com.own.myexpensetracker.repository

import com.own.myexpensetracker.dao.CategoryDao
import com.own.myexpensetracker.model.Category
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepository
    @Inject
    constructor(
        private val categoryDao: CategoryDao,
    ) {
        fun getAllCategories(): Flow<List<Category>> = categoryDao.getAllCategories()

        suspend fun saveCategory(category: Category): Long = categoryDao.saveCategory(category)

        suspend fun deleteCategory(category: Category): Int = categoryDao.deleteCategory(category)
    }