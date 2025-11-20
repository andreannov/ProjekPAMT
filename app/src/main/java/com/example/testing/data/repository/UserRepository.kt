package com.example.testing.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.example.testing.data.model.User
import kotlinx.coroutines.tasks.await

class UserRepository {
    private val db = FirebaseFirestore.getInstance()
    private val usersRef = db.collection("users")

    suspend fun getUser(uid: String): User? {
        val doc = usersRef.document(uid).get().await()
        return if (doc.exists()) doc.toObject(User::class.java) else null
    }

    suspend fun addUser(user: User) {
        usersRef.document(user.uid).set(user, SetOptions.merge()).await()
    }

    suspend fun deleteUser(uid: String) {
        usersRef.document(uid).delete().await()
    }
}
