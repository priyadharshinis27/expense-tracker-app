package com.own.myexpensetracker.repository

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.own.myexpensetracker.dao.CategoryDao
import com.own.myexpensetracker.dao.ExpenseDao
import com.own.myexpensetracker.model.Category
import com.own.myexpensetracker.model.Expense

@Database(
    entities = [Expense::class,  Category::class ],
    version = 1,
    exportSchema = false
)
abstract class ExpenseDatabase : RoomDatabase(){

    abstract fun expenseDao(): ExpenseDao

    abstract fun categoryDao(): CategoryDao

}