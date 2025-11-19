package com.example.testing.ui.screen.user

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testing.ui.viewmodel.UserViewModel

@Composable
fun ProfileScreen(navController: NavController, userViewModel: UserViewModel) {

    val user by userViewModel.user.collectAsState()

    LaunchedEffect(Unit) {
        userViewModel.loadCurrentUser()
    }

    Column(Modifier.padding(16.dp)) {
        Text("Profile", style = MaterialTheme.typography.titleLarge)

        user?.let {
            Text("Email: ${it.email}")
            Text("Nama: ${it.name}")
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                userViewModel.clearUser()
                navController.navigate("login") {
                    popUpTo(0) { inclusive = true }
                }
            }
        ) {
            Text("Logout")
        }
    }
}
