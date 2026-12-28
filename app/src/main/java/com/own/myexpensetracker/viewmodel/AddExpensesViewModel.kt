package com.own.myexpensetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.own.myexpensetracker.model.Category
import com.own.myexpensetracker.model.Expense
import com.own.myexpensetracker.repository.CategoryRepository
import com.own.myexpensetracker.repository.ExpenseRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn

class AddExpensesViewModel(private val expenseRepository: ExpenseRepository,
                           private val categoryRepository: CategoryRepository) : ViewModel()
{
    val expenses: StateFlow<List<Expense>> =
        expenseRepository.getAllExpenses().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val categories: StateFlow<List<Category>> =
        categoryRepository.getAllCategories().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    fun insertExpense(expense: Expense)
    {
        viewModelScope.async {
            expenseRepository.insertExpense(expense)

        }
    }

    fun getExpense()
    {
        viewModelScope.async {
            expenseRepository.getAllExpenses()

        }
    }
}