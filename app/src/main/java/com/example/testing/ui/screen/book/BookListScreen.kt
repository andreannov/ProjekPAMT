package com.example.testing.ui.screen.book

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testing.ui.viewmodel.AuthViewModel
import com.example.testing.ui.viewmodel.BookViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookListScreen(
    navController: NavController,
    viewModel: BookViewModel,
    authViewModel: AuthViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val books by viewModel.books.collectAsState()
    val categories by viewModel.categories.collectAsState()

    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadBooks()
        viewModel.loadCategories()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Buku") },
                actions = {
                    IconButton(onClick = {
                        authViewModel.signOut()
                        navController.navigate("login") { popUpTo("books") { inclusive = true } }
                    }) {
                        Icon(Icons.Default.Logout, contentDescription = "Logout")
                    }
                    IconButton(onClick = { navController.navigate("bookAdd") }) {
                        Icon(Icons.Default.Add, contentDescription = "Tambah Buku")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when {
                loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                error != null -> Text(error ?: "Error", modifier = Modifier.align(Alignment.Center))
                else -> {
                    LazyColumn {
                        items(books) { book ->
                            val categoryName = categories.find { it.id == book.categoryId }?.name ?: "Tidak ada kategori"
                            ListItem(
                                headlineContent = { Text(book.title) },
                                supportingContent = { Text("${book.author} • $categoryName") },
                                trailingContent = {
                                    IconButton(onClick = {
                                        viewModel.deleteBook(book.id) { success -> if (success) viewModel.loadBooks() }
                                    }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { navController.navigate("bookEdit/${book.id}") }
                            )
                            Divider()
                        }
                    }
                }
            }
        }
    }
}
