package com.example.shopping.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shopping_items")
data class ShoppingItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val quantity: Int= 1,
    val isChecked: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)