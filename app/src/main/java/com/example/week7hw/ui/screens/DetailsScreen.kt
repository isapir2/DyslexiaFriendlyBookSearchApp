package com.example.week7hw.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.week7hw.BookAction
import com.example.week7hw.BookViewModel
import com.example.week7hw.R

val OpenDyslexicFont = FontFamily(Font(R.font.opendyslexic))

@Composable
fun DetailsScreen(vm: BookViewModel, onBackClick: () -> Unit) { // Added onBackClick here!
    val state by vm.state.collectAsState()
    val book = state.selectedBook

    val currentFont = if (state.isDyslexiaFontEnabled) OpenDyslexicFont else FontFamily.Default

    LaunchedEffect(book) {
        Log.d("Analytics", "User viewed details for book: ${book?.title}")
    }

    if (book != null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // The New Back Button!
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                TextButton(onClick = onBackClick) {
                    Text("← Back", fontFamily = currentFont, fontSize = 18.sp)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (book.coverId != null) {
                val coverUrl = "https://covers.openlibrary.org/b/id/${book.coverId}-L.jpg"

                AsyncImage(
                    model = coverUrl,
                    contentDescription = "Cover of ${book.title}",
                    modifier = Modifier
                        .height(250.dp)
                        .fillMaxWidth(),
                    contentScale = ContentScale.Fit
                )
            } else {
                // Optional: If there is no cover, you can show a little placeholder text!
                Text("No cover available", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Wrapping the text in a Card makes it look much more professional
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = book.title,
                        fontFamily = currentFont,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    val authorText = book.author?.joinToString(", ") ?: "Unknown Author"
                    Text(
                        text = "By $authorText",
                        fontFamily = currentFont,
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Dyslexia Friendly Font", fontFamily = currentFont, fontSize = 16.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Switch(
                    checked = state.isDyslexiaFontEnabled,
                    onCheckedChange = {
                        vm.fireAction(BookAction.ToggleDyslexiaFont)
                    }
                )
            }
        }
    } else {
        Text("No Book Selected")
    }
}