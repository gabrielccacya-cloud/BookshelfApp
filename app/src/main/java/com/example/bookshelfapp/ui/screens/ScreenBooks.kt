package com.example.bookshelfapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookshelfapp.model.BookItem
import com.example.bookshelfapp.network.BooksApiService

@Composable
fun ScreenBooks(navController: NavHostController, api: BooksApiService) {
    var books by remember { mutableStateOf(listOf<BookItem>()) }
    var query by remember { mutableStateOf("jazz") }
    var isLoading by remember { mutableStateOf(false) }

    LaunchedEffect(query) {
        isLoading = true
        books = try {
            api.searchBooks(query).items
        } catch (e: Exception) {
            emptyList()
        }
        isLoading = false
    }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Buscar libros") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(4.dp)
            ) {
                items(books) { book ->
                    Column(
                        modifier = Modifier
                            .padding(4.dp)
                            .fillMaxWidth()
                    ) {
                        // 🔹 URL segura para Coil
                        val imageUrl = book.volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://")

                        AsyncImage(
                            model = imageUrl,
                            contentDescription = book.volumeInfo.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(150.dp),
                            placeholder = null,
                            error = null
                        )
                        Text(book.volumeInfo.title, maxLines = 2)
                    }
                }
            }
        }
    }
}
