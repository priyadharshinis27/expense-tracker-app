package com.own.myexpensetracker.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.own.myexpensetracker.interfaces.DateFilters
import com.own.myexpensetracker.model.Expense
import com.own.myexpensetracker.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.stateIn
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class ExpenseListViewModel
    @Inject
    constructor(
        private val expenseRepository: ExpenseRepository,
    ) : ViewModel() {
        private val _selectedFilter = MutableStateFlow(DateFilters.ALL)
        val selectedFilter: StateFlow<DateFilters> = _selectedFilter.asStateFlow()

        @RequiresApi(Build.VERSION_CODES.O)
        val expenses: StateFlow<List<Expense>> =
            combine(
                expenseRepository.getAllExpenses(),
                _selectedFilter,
            ) { allExpenses, filter ->
                filterExpensesByDate(allExpenses, filter)
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList(),
            )

        fun setFilter(filter: DateFilters) {
            _selectedFilter.value = filter
        }

        @RequiresApi(Build.VERSION_CODES.O)
        private fun filterExpensesByDate(
            allExpenses: List<Expense>,
            filter: DateFilters,
        ): List<Expense> {
            if (filter == DateFilters.ALL) return allExpenses

            val today = LocalDate.now(ZoneId.systemDefault())
            val yesterday = today.minusDays(1)
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

            return allExpenses.filter { expense ->
                val expenseDate =
                    try {
                        LocalDate.parse(expense.date.trim(), formatter)
                    } catch (e: Exception) {
                        return@filter false
                    }

                when (filter) {
                    DateFilters.ALL -> true
                    DateFilters.TODAY -> expenseDate == today
                    DateFilters.YESTERDAY -> expenseDate == yesterday
                    DateFilters.THIS_MONTH ->
                        expenseDate.month == today.month && expenseDate.year == today.year
                }
            }
        }
    }