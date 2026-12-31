package com.own.myexpensetracker.repository

import com.own.myexpensetracker.dao.ExpenseDao
import com.own.myexpensetracker.model.Expense
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class ExpenseRepository
    @Inject
    constructor(
        private val expenseDao: ExpenseDao,
    ) {
        fun getAllExpenses(): Flow<List<Expense>> = expenseDao.getAllExpenses()

        suspend fun insertExpense(expense: Expense): Long = expenseDao.insertExpense(expense)

        suspend fun deleteExpense(expense: Expense): Int = expenseDao.deleteExpense(expense)
    }