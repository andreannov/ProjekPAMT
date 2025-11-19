package com.example.testing

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.testing.ui.navigation.AppNavHost
import com.example.testing.ui.theme.TestingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TestingAppTheme {
                val navController = rememberNavController()

                AppNavHost(
                    navController = navController,
                    startDestination = "login")
            }
        }
    }
}
