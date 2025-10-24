package com.example.bookshelfapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bookshelfapp.network.RetrofitBuilder
import com.example.bookshelfapp.ui.screens.ScreenBookDetail
import com.example.bookshelfapp.ui.screens.ScreenBooks

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            NavHost(navController, startDestination = "books") {
                composable("books") {
                    ScreenBooks(navController, RetrofitBuilder.apiService)
                }
                composable("bookDetail/{id}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id") ?: ""
                    ScreenBookDetail(navController, RetrofitBuilder.apiService, id)
                }
            }
        }
    }
}
