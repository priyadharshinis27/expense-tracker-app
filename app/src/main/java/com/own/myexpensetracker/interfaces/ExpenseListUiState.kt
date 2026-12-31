package com.own.myexpensetracker.interfaces

import com.own.myexpensetracker.model.Expense

// 1. Persistent screen state (for Get All / List rendering)
sealed interface ExpenseListUiState {
    data object Loading : ExpenseListUiState

    data class Success(
        val expenses: List<Expense>,
    ) : ExpenseListUiState

    data class Error(
        val message: String,
    ) : ExpenseListUiState
}

// 2. One-time events (for Insert, Update, Delete feedback & navigation)
sealed interface ExpenseUiEvent {
    data class ShowToast(
        val message: String,
    ) : ExpenseUiEvent

    data object NavigateBack : ExpenseUiEvent
}