package com.example.shopping.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shopping.data.local.ShoppingItemEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingScreen(viewModel: ShoppingViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    var newItemName by remember { mutableStateOf("") }
    var newItemQuantity by remember { mutableStateOf("1") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Lista de compras 🛒") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Formulario para agregar productos
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextField(
                    value = newItemName,
                    onValueChange = { newItemName = it },
                    label = { Text("Producto") },
                    modifier = Modifier.weight(2f)
                )
                TextField(
                    value = newItemQuantity,
                    onValueChange = { newItemQuantity = it },
                    label = { Text("Cant.") },
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = {
                        if (newItemName.isNotBlank()) {
                            viewModel.addItem(
                                name = newItemName,
                                quantity = newItemQuantity.toIntOrNull() ?: 1
                            )
                            newItemName = ""
                            newItemQuantity = "1"
                        }
                    },
                    modifier = Modifier.alignByBaseline()
                ) {
                    Text("Agregar")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Lista de compras
            if (uiState.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(uiState.items) { item ->
                        ShoppingItemRow(
                            item = item,
                            onToggle = { viewModel.toggleItem(it) },
                            onDelete = { viewModel.deleteItem(it) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ShoppingItemRow(
    item: ShoppingItemEntity,
    onToggle: (ShoppingItemEntity) -> Unit,
    onDelete: (ShoppingItemEntity) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "${item.name} (${item.quantity})",
            style = MaterialTheme.typography.bodyLarge
        )
        Row {
            Checkbox(
                checked = item.isChecked,
                onCheckedChange = { onToggle(item) }
            )
            IconButton(onClick = { onDelete(item) }) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar")
            }
        }
    }
}
