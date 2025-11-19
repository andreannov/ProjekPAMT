package com.example.testing.ui.screen.category

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testing.data.model.Category
import com.example.testing.ui.viewmodel.CategoryViewModel

@Composable
fun CategoryFormScreen(navController: NavController, catId: String?, viewModel: CategoryViewModel = CategoryViewModel()) {
    val categories by viewModel.categories.collectAsState()
    val cat = categories.find { it.id == catId } ?: Category()

    var name by remember { mutableStateOf(cat.name) }

    LaunchedEffect(Unit) { viewModel.loadCategories() }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(if (catId == "new") "Tambah Kategori" else "Edit Kategori", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(name, { name = it }, label = { Text("Nama Kategori") })
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            if (catId == "new" || catId == null)
                viewModel.addCategory(Category(name = name)) { navController.popBackStack() }
            else
                viewModel.updateCategory(Category(id = catId, name = name)) { navController.popBackStack() }
        }) { Text("Simpan") }
        if (catId != "new" && catId != null) {
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = {
                viewModel.deleteCategory(catId)
                navController.popBackStack()
            }) { Text("Hapus") }
        }
    }
}