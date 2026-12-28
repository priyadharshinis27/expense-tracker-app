package com.own.myexpensetracker.dao

import androidx.room3.Query
import androidx.room3.Update
import androidx.room3.Delete
import androidx.room3.Dao
import androidx.room3.Insert
import com.own.myexpensetracker.model.Expense
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {

    // CREATE
    @Insert
    suspend fun insertExpense(expense: Expense)

    // READ
    @Query("SELECT * FROM expenses")
    fun getAllExpenses(): Flow<List<Expense>>

    // READ by ID
//    @Query("SELECT * FROM expenses WHERE id =  id")
//    suspend fun getExpenseById(id: Int): Expense?

    // UPDATE
    @Update
    suspend fun updateExpense(expense: Expense)

    // DELETE
    @Delete
    suspend fun deleteExpense(expense: Expense)
}