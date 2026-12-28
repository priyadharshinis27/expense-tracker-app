package com.own.myexpensetracker.repository

import com.own.myexpensetracker.dao.ExpenseDao
import com.own.myexpensetracker.model.Expense
import kotlinx.coroutines.flow.Flow

class ExpenseRepository (private val expenseDao: ExpenseDao)
{
    fun getAllExpenses(): Flow<List<Expense>> {
        return expenseDao.getAllExpenses()
    }

     suspend fun insertExpense(expense: Expense) {
         expenseDao.insertExpense(expense)
    }

     suspend fun deleteExpense(expense: Expense) {
         expenseDao.deleteExpense(expense)
    }
}