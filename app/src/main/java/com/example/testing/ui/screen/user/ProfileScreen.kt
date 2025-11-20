package com.example.testing.ui.screen.user

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.testing.ui.viewmodel.BookViewModel
import com.example.testing.ui.viewmodel.UserViewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ProfileScreen(
    navController: NavController,
    userViewModel: UserViewModel,
    bookViewModel: BookViewModel
) {

    val user by userViewModel.user.collectAsState()

    LaunchedEffect(Unit) {
        userViewModel.loadCurrentUser()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,  
            verticalArrangement = Arrangement.Center
        ) {

            Text("Profile", style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(16.dp))

            user?.let {
                Text("Email: ${it.email}")
                Text("Nama: ${it.name}")
            }

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    userViewModel.clearUser()
                    FirebaseAuth.getInstance().signOut()
                    bookViewModel.clearListeners()
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text("Logout")
            }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    userViewModel.deleteAccount { success ->
                        if (success) {
                            navController.navigate("login") {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error),
                modifier = Modifier.fillMaxWidth(0.8f)
            ) {
                Text("Hapus Akun")
            }
        }
    }
}
