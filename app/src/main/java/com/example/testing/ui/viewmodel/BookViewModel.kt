package com.example.testing.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.testing.data.model.Book
import com.example.testing.data.model.Category
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class BookViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books

    private val _book = MutableStateFlow<Book?>(null)
    val book: StateFlow<Book?> = _book

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories

    val loading = MutableStateFlow(false)
    val error = MutableStateFlow<String?>(null)
    private var bookListener: ListenerRegistration? = null
    fun loadBooks() {
        val userId = auth.currentUser?.uid ?: return
        bookListener?.remove()
        loading.value = true
        bookListener = db.collection("books")
            .whereEqualTo("userId", userId)
            .addSnapshotListener { value, e ->
                loading.value = false
                if (e != null) {
                    error.value = e.message
                    return@addSnapshotListener
                }

                val list = value?.documents?.mapNotNull { doc ->
                    doc.toObject(Book::class.java)?.copy(id = doc.id)
                } ?: emptyList()

                _books.value = list
            }
    }


    fun loadBookById(bookId: String) {
        db.collection("books").document(bookId)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    error.value = e.message
                    return@addSnapshotListener
                }
                _book.value = snapshot?.toObject(Book::class.java)?.copy(id = snapshot.id)
            }
    }

    fun loadCategories() {
        db.collection("categories")
            .get()
            .addOnSuccessListener { result ->
                val list = result.documents.mapNotNull { doc ->
                    doc.toObject(Category::class.java)?.copy(id = doc.id)
                }
                _categories.value = list
            }
            .addOnFailureListener { error.value = it.message }
    }

    fun addBook(title: String, author: String, categoryId: String, onResult: (Boolean) -> Unit) {
        val userId = auth.currentUser?.uid ?: return
        val bookMap = hashMapOf(
            "title" to title,
            "author" to author,
            "categoryId" to categoryId,
            "userId" to userId
        )
        db.collection("books")
            .add(bookMap)
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    fun deleteBook(bookId: String, onResult: (Boolean) -> Unit = {}) {
        db.collection("books").document(bookId)
            .delete()
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    fun updateBook(bookId: String, title: String, author: String, categoryId: String, onResult: (Boolean) -> Unit) {
        val data = mapOf("title" to title, "author" to author, "categoryId" to categoryId)
        db.collection("books").document(bookId)
            .set(data, com.google.firebase.firestore.SetOptions.merge())
            .addOnSuccessListener { onResult(true) }
            .addOnFailureListener { onResult(false) }
    }

    fun clearListeners() {
        bookListener?.remove()
        bookListener = null
    }
}
