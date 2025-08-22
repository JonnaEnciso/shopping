package com.example.shopping.data

import com.example.shopping.data.local.ShoppingItemDao
import com.example.shopping.data.local.ShoppingItemEntity
import kotlinx.coroutines.flow.Flow

class ShoppingRepository(private val dao: ShoppingItemDao) {

    fun getAllItems(): Flow<List<ShoppingItemEntity>> = dao.getAllItems()

        suspend fun insert(item: ShoppingItemEntity) = dao.insertItem(item)

        suspend fun update (item: ShoppingItemEntity) = dao.updateItem(item)

        suspend fun delete(item: ShoppingItemEntity) = dao.deleteItem(item)
    }


