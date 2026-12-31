package com.own.myexpensetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.own.myexpensetracker.interfaces.ExpenseUiEvent
import com.own.myexpensetracker.model.Category
import com.own.myexpensetracker.model.Expense
import com.own.myexpensetracker.repository.CategoryRepository
import com.own.myexpensetracker.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddExpensesViewModel
    @Inject
    constructor(
        private val expenseRepository: ExpenseRepository,
        private val categoryRepository: CategoryRepository,
    ) : ViewModel() {
        // 2. LOADING FLAG FOR WRITE BUTTONS: Prevents double-taps during Insert/Update/Delete
        private val _isSaving = MutableStateFlow(false)
        val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

        // 3. ONE-TIME EVENTS: Queued safely without overwriting or needing reset()
        private val _uiEvents = Channel<ExpenseUiEvent>()
        val uiEvents = _uiEvents.receiveAsFlow()

        val expenses: StateFlow<List<Expense>> =
            expenseRepository.getAllExpenses().stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList(),
            )

        val categories: StateFlow<List<Category>> =
            categoryRepository.getAllCategories().stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList(),
            )

        fun insertExpense(expense: Expense) {
            if (_isSaving.value) return
            viewModelScope.launch {
                try {
                    _isSaving.value = true
                    var rowId = expenseRepository.insertExpense(expense)
                    if (rowId != -1L) {
                        _uiEvents.send(ExpenseUiEvent.ShowToast("Inserted Successfully"))
                    } else {
                        _uiEvents.send(ExpenseUiEvent.ShowToast("Failed while inserting data"))
                    }
                } catch (e: Exception) {
                    _uiEvents.send(ExpenseUiEvent.ShowToast(e.message ?: "Database error"))
                } finally {
                    _isSaving.value = false
                }
            }
        }

        fun getExpense() {
            viewModelScope.launch {
                expenseRepository.getAllExpenses()
            }
        }
    }