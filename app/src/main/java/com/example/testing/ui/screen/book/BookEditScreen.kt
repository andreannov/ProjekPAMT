package com.example.testing.ui.screen.book

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testing.ui.viewmodel.BookViewModel
import com.example.testing.ui.viewmodel.CategoryViewModel
import com.example.testing.data.model.Category
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookEditScreen(
    navController: NavController,
    bookId: String,
    bookViewModel: BookViewModel
) {
    val categories by bookViewModel.categories.collectAsState()
    val book by bookViewModel.book.collectAsState()

    var title by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }

    // dropdown
    var expanded by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }

    LaunchedEffect(Unit) {
        bookViewModel.loadBookById(bookId)
        bookViewModel.loadCategories()
    }

    LaunchedEffect(book) {
        book?.let {
            title = it.title
            author = it.author
            selectedCategory = categories.find { c -> c.id == it.categoryId }
        }
    }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Edit Buku", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Judul") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Penulis") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        // ===============================
        // DROPDOWN CATEGORY
        // ===============================

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                value = selectedCategory?.name ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Kategori") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) }
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {

                categories.forEach { category ->
                    DropdownMenuItem(
                        text = { Text(category.name) },
                        onClick = {
                            selectedCategory = category
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                if (selectedCategory != null) {
                    bookViewModel.updateBook(
                        bookId = bookId,
                        title = title,
                        author = author,
                        categoryId = selectedCategory!!.id!!
                    ) {
                        navController.popBackStack()
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan Perubahan")
        }
    }
}

