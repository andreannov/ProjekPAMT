package com.example.testing.ui.screen.category

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.testing.ui.viewmodel.CategoryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen(
    navController: NavController,
    viewModel: CategoryViewModel = viewModel()
) {
    val categories by viewModel.categories.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadCategories()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kategori Buku") },
                actions = {
                    IconButton(onClick = { navController.navigate("categoryForm/new") }) {
                        Icon(
                            imageVector = Icons.Filled.Add,
                            contentDescription = "Tambah Kategori"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            items(categories) { cat ->
                ListItem(
                    headlineContent = { Text(cat.name) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("categoryForm/${cat.id}")
                        }
                )
                HorizontalDivider()
            }
        }
    }
}
