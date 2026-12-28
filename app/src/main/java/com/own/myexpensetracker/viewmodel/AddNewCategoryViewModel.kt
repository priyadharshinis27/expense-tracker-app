package com.own.myexpensetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.own.myexpensetracker.model.Category
import com.own.myexpensetracker.model.Expense
import com.own.myexpensetracker.repository.CategoryRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class AddNewCategoryViewModel(private val repository: CategoryRepository) : ViewModel()
{
    val categories: StateFlow<List<Category>> =
        repository.getAllCategories().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insertCategory(category: Category)
    {
        viewModelScope.async {
            repository.saveCategory(category)

        }
    }
}