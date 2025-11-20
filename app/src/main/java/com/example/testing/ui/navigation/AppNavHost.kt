package com.example.testing.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.testing.ui.screen.auth.LoginScreen
import com.example.testing.ui.screen.auth.RegisterScreen
import com.example.testing.ui.screen.book.BookAddScreen
import com.example.testing.ui.screen.book.BookEditScreen
import com.example.testing.ui.screen.book.BookListScreen
import com.example.testing.ui.screen.category.CategoryFormScreen
import com.example.testing.ui.screen.category.CategoryListScreen
import com.example.testing.ui.screen.user.ProfileScreen
import com.example.testing.ui.viewmodel.*

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = "login"
) {
    val authViewModel: AuthViewModel = viewModel()
    val bookViewModel: BookViewModel = viewModel()
    val categoryViewModel: CategoryViewModel = viewModel()
    val userViewModel: UserViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        // ============================
        // LOGIN
        // ============================
        composable("login") {
            LoginScreen(navController, authViewModel)
        }

        // REGISTER
        composable("register") {
            RegisterScreen(navController, authViewModel, userViewModel)
        }

        // ============================
        // BOOKS
        // ============================
        composable("books") {
            BookListScreen(navController, bookViewModel, authViewModel)
        }

        composable("bookAdd") {
            BookAddScreen(navController, bookViewModel)
        }

        composable("bookEdit/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            BookEditScreen(navController, id, bookViewModel)
        }

        // ============================
        // CATEGORIES
        // ============================
        composable("categories") {
            CategoryListScreen(navController, categoryViewModel)
        }

        composable("categoryForm/{catId}") { backStack ->
            val catId = backStack.arguments?.getString("catId")
            CategoryFormScreen(navController, catId, categoryViewModel)
        }

        // ============================
        // PROFILE
        // ============================
        composable("profile") {
            ProfileScreen(navController, userViewModel, bookViewModel)
        }
    }
}
