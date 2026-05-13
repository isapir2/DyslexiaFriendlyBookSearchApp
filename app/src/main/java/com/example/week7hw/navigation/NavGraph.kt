package com.example.week7hw.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.week7hw.BookViewModel
import com.example.week7hw.BookViewModelFactory
import com.example.week7hw.data.local.AppDatabase
import com.example.week7hw.data.network.service
import com.example.week7hw.data.repository.BookRepository
import com.example.week7hw.data.repository.NetworkBookRepository
import com.example.week7hw.ui.screens.DetailsScreen
import com.example.week7hw.ui.screens.HomeScreen

@Composable
fun NavigationGraph() {
    val navController = rememberNavController()

    val context = LocalContext.current

    val database = remember {
        Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "book_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    val myService = service

    val myDao = database.bookDao()

    val myRepository = NetworkBookRepository(service = myService, dao = myDao)

    val bookViewModel: BookViewModel= viewModel(
        factory = BookViewModelFactory(myRepository)
    )

    NavHost(navController = navController, startDestination = "Home") {
        composable("Home") {
            HomeScreen(bookViewModel, navController)
        }
        composable(route = "Details") {
            DetailsScreen(
                vm = bookViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}