package com.example.shopping.ui

import com.example.shopping.data.local.ShoppingItemEntity

data class ShoppingUiState (
    val items: List<ShoppingItemEntity> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)