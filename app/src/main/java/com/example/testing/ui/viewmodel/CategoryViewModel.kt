package com.example.testing.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testing.data.model.Category
import com.example.testing.data.repository.CategoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CategoryViewModel(private val repo: CategoryRepository = CategoryRepository()) : ViewModel() {
    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadCategories() {
        _loading.value = true
        viewModelScope.launch {
            try {
                _categories.value = repo.getCategories()
            } catch (e: Exception) {
                _error.value = e.message
            }
            _loading.value = false
        }
    }

    fun addCategory(category: Category, onDone: () -> Unit = {}) {
        viewModelScope.launch {
            repo.addCategory(category)
            loadCategories()
            onDone()
        }
    }

    fun updateCategory(category: Category, onDone: () -> Unit = {}) {
        viewModelScope.launch {
            repo.updateCategory(category)
            loadCategories()
            onDone()
        }
    }

    fun deleteCategory(id: String) {
        viewModelScope.launch {
            repo.deleteCategory(id)
            loadCategories()
        }
    }
}
