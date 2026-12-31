package com.own.myexpensetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.own.myexpensetracker.interfaces.ExpenseUiEvent
import com.own.myexpensetracker.model.Category
import com.own.myexpensetracker.repository.CategoryRepository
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
class AddNewCategoryViewModel
    @Inject
    constructor(
        private val repository: CategoryRepository,
    ) : ViewModel() {
        private val _isSaving = MutableStateFlow(false)
        val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

        // 3. ONE-TIME EVENTS: Queued safely without overwriting or needing reset()
        private val _uiEvents = Channel<ExpenseUiEvent>()
        val uiEvents = _uiEvents.receiveAsFlow()
        val categories: StateFlow<List<Category>> =
            repository.getAllCategories().stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList(),
            )

        fun insertCategory(category: Category) {
            if (_isSaving.value) return
            viewModelScope.launch {
                _isSaving.value = true
                try {
                    var rowId = repository.saveCategory(category)
                    if (rowId != -1L) {
                        _uiEvents.send(ExpenseUiEvent.ShowToast("Inserted Successfully"))
                    } else {
                        _uiEvents.send(ExpenseUiEvent.ShowToast("Failed while inserting data"))
                    }
                } catch (e: Exception) {
                    _uiEvents.send(ExpenseUiEvent.ShowToast("database error ${e.message}"))
                } finally {
                    _isSaving.value = false
                }
            }
        }
    }