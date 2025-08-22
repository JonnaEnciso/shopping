package com.example.shopping.ui

import androidx.core.location.LocationRequestCompat.Quality
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shopping.data.ShoppingRepository
import com.example.shopping.data.local.ShoppingItemEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class ShoppingViewModel(private val repository: ShoppingRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(ShoppingUiState())
    val uiState: StateFlow<ShoppingUiState> = _uiState

    init {
        loadItems()
    }

    private fun loadItems() {
        viewModelScope.launch {
            repository.getAllItems()
                .onStart { _uiState.value = ShoppingUiState(isLoading = true) }
                .catch { e ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
                .collect { items ->
                    _uiState.value = ShoppingUiState(items = items, isLoading = false)

                }
        }
    }

    fun addItem(name: String, quantity: Int = 1) {
        viewModelScope.launch {
            repository.insert(ShoppingItemEntity(name = name, quantity = quantity))
        }

    }

    fun toggleItem(item: ShoppingItemEntity) {
        viewModelScope.launch {
            repository.update(item.copy(isChecked = !item.isChecked))
        }

    }

    fun deleteItem(item: ShoppingItemEntity) {
        viewModelScope.launch {
            repository.delete(item)
        }
    }
}