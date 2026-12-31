package com.own.myexpensetracker.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.own.myexpensetracker.model.Expense
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    // CREATE
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertExpense(expense: Expense): Long

    // READ
    @Query("SELECT * FROM expenses")
    fun getAllExpenses(): Flow<List<Expense>>

    // READ by ID
//    @Query("SELECT * FROM expenses WHERE id =  id")
//    suspend fun getExpenseById(id: Int): Expense?

    // UPDATE
    @Update
    suspend fun updateExpense(expense: Expense): Int

    // DELETE
    @Delete
    suspend fun deleteExpense(expense: Expense): Int
}