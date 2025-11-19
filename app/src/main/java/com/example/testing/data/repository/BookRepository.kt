package com.example.testing.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.example.testing.data.model.Book
import kotlinx.coroutines.tasks.await

class BookRepository {
    private val db = FirebaseFirestore.getInstance()
    private val booksRef = db.collection("books")

    suspend fun getBooks(): List<Book> {
        val snapshot = booksRef.get().await()
        return snapshot.documents.map { doc ->
            Book(
                id = doc.id,
                title = doc.getString("title") ?: "",
                author = doc.getString("author") ?: "",
                categoryId = doc.getString("categoryId") ?: ""
            )
        }
    }

    suspend fun addBook(book: Book) {
        booksRef.add(book).await()
    }

    suspend fun updateBook(book: Book) {
        booksRef.document(book.id).set(book, SetOptions.merge()).await()
    }

    suspend fun deleteBook(bookId: String) {
        booksRef.document(bookId).delete().await()
    }
}