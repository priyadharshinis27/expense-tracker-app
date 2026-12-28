package com.own.myexpensetracker

import android.app.Application
import androidx.room3.Room
import com.own.myexpensetracker.repository.CategoryRepository
import com.own.myexpensetracker.repository.ExpenseDatabase
import com.own.myexpensetracker.repository.ExpenseRepository
import kotlin.getValue
import kotlin.jvm.java

class MyExpenseTracker : Application() {

    val database by lazy {
        Room.databaseBuilder(
            this,
            ExpenseDatabase::class.java,
            "expense_database"
        ).build()
    }

    val repository by lazy {
        ExpenseRepository(database.expenseDao())
    }
    val catRepository by lazy {
        CategoryRepository(database.categoryDao())
    }
}