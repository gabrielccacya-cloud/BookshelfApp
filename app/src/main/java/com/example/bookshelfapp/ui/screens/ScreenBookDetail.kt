package com.example.bookshelfapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.bookshelfapp.model.BookDetail
import com.example.bookshelfapp.network.BooksApiService

@Composable
fun ScreenBookDetail(navController: NavHostController, api: BooksApiService, bookId: String) {
    var book by remember { mutableStateOf<BookDetail?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(bookId) {
        try {
            book = api.getBookById(bookId)
        } catch (e: Exception) {
            book = null
        }
        isLoading = false
    }

    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
            CircularProgressIndicator()
        }
    } else if (book != null) {
        Column(modifier = Modifier.padding(16.dp)) {
            // 🔹 URL segura para Coil
            val imageUrl = book?.volumeInfo?.imageLinks?.thumbnail?.replace("http://", "https://")

            AsyncImage(
                model = imageUrl,
                contentDescription = book?.volumeInfo?.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                contentScale = ContentScale.Crop,
                placeholder = null,
                error = null
            )
            Spacer(Modifier.height(16.dp))
            Text(book?.volumeInfo?.title ?: "", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text(book?.volumeInfo?.authors?.joinToString(", ") ?: "")
            Spacer(Modifier.height(8.dp))
            Text(book?.volumeInfo?.description ?: "")
        }
    } else {
        Text("No se pudo cargar el libro", modifier = Modifier.padding(16.dp))
    }
}
