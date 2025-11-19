package com.example.testing.ui.navigation

import androidx.compose.runtime.Composable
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
import com.example.testing.ui.viewmodel.BookViewModel
import com.example.testing.ui.viewmodel.CategoryViewModel
import com.example.testing.ui.viewmodel.UserViewModel

@Composable
fun AppNavHost(
    navController: NavHostController,
    startDestination: String = "login"
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        // ----------------------------------------------------
        // BOOK ROUTES
        // ----------------------------------------------------
        composable("books") {
            val bookViewModel: BookViewModel = viewModel()
            BookListScreen(navController, bookViewModel)
        }

        composable("bookAdd") {
            val bookViewModel: BookViewModel = viewModel()
            BookAddScreen(navController, bookViewModel)
        }

        composable("bookEdit/{bookId}") {
            val bookViewModel: BookViewModel = viewModel()
            BookEditScreen(navController, it.arguments?.getString("bookId") ?: "", bookViewModel)
        }

        // ----------------------------------------------------
        // CATEGORY ROUTES
        // ----------------------------------------------------
        composable("categories") {
            val categoryViewModel: CategoryViewModel = viewModel()
            CategoryListScreen(navController, categoryViewModel)
        }

        composable("categoryForm/{catId}") { backStackEntry ->
            val categoryViewModel: CategoryViewModel = viewModel()
            val catId = backStackEntry.arguments?.getString("catId")
            CategoryFormScreen(navController, catId,categoryViewModel)
        }

        // ----------------------------------------------------
        // PROFILE
        // ----------------------------------------------------
        composable("profile") {
            val userViewModel: UserViewModel = viewModel()
            ProfileScreen(navController, userViewModel)
        }
    }
}
