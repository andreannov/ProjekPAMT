package com.example.testing.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.example.testing.data.model.Category
import kotlinx.coroutines.tasks.await

class CategoryRepository {
    private val db = FirebaseFirestore.getInstance()
    private val categoryRef = db.collection("categories")

    suspend fun getCategories(): List<Category> {
        val snapshot = categoryRef.get().await()
        return snapshot.documents.map { doc ->
            Category(
                id = doc.id,
                name = doc.getString("name") ?: ""
            )
        }
    }

    suspend fun addCategory(category: Category) {
        categoryRef.add(category).await()
    }

    suspend fun updateCategory(category: Category) {
        categoryRef.document(category.id).set(category, SetOptions.merge()).await()
    }

    suspend fun deleteCategory(catId: String) {
        categoryRef.document(catId).delete().await()
    }
}