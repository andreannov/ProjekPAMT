package com.example.testing.ui.screen.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testing.data.model.User
import com.example.testing.ui.viewmodel.AuthViewModel
import com.example.testing.ui.viewmodel.UserViewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun RegisterScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    userViewModel: UserViewModel
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text("Register", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nama Lengkap") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation()
        )


        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Konfirmasi Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation()
        )


        Spacer(Modifier.height(12.dp))

        if (errorMessage != null) {
            Text(
                text = errorMessage ?: "",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }

        Button(
            onClick = {
                if (name.isBlank()) {
                    errorMessage = "Nama tidak boleh kosong"
                    return@Button
                }
                if (password != confirmPassword) {
                    errorMessage = "Password dan konfirmasi tidak sama"
                    return@Button
                }

                authViewModel.register(email, password) { success, message ->
                    if (success) {
                        val uid = FirebaseAuth.getInstance().currentUser!!.uid
                        val newUser = User(
                            uid = uid,
                            email = email,
                            name = name
                        )
                        userViewModel.addUser(newUser) {
                            navController.navigate("login") {
                                popUpTo("register") { inclusive = true }
                            }
                        }

                    } else {
                        val msg = when {
                            message?.contains("expired") == true ||
                                    message?.contains("credential") == true ->
                                "Sesi login bermasalah, coba lagi."

                            else ->
                                "Register gagal. Cek kembali email & password kamu."
                        }

                        errorMessage = msg
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Daftar")
        }

        Spacer(Modifier.height(12.dp))

        TextButton(
            onClick = { navController.navigate("login") }
        ) {
            Text("Sudah punya akun? Login")
        }
    }
}
