package com.own.myexpensetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.own.myexpensetracker.model.Expense
import com.own.myexpensetracker.repository.ExpenseRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ExpenseListViewModel(private val expenseRepository: ExpenseRepository) : ViewModel()
{
    val expenses: StateFlow<List<Expense>> = expenseRepository.getAllExpenses()
        //map { expenses -> expenses.groupBy { it.category } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList() //emptyMap()
        )
}