package com.example.week7hw

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.week7hw.data.model.Book
import com.example.week7hw.data.repository.BookRepository
import com.example.week7hw.ui.screens.DetailsScreen
import com.example.week7hw.ui.screens.HomeScreen
import org.junit.Rule
import org.junit.Test

// 1. A super simple fake repository just for our UI tests
// The () tells Kotlin to inherit from your newly unlocked class!
class UITestFakeRepository : BookRepository() {
    var throwError = false
    override suspend fun refreshHomeScreen(query: String): List<Book> {
        if (throwError) throw Exception("Network crash")
        return listOf(
            Book(id = "1", title = "The Very Hungry Caterpillar", author = listOf("Eric Carle"))
        )
    }
}

class BookUITests {

    // This rule sets up the Compose testing environment
    @get:Rule
    val composeTestRule = createComposeRule()

    // UI TEST 1: The Sad Path (Data does not load)
    @Test
    fun sadPath_showsErrorMessage() {
        val fakeRepo = UITestFakeRepository()
        fakeRepo.throwError = true // Force a crash!
        val viewModel = BookViewModel(fakeRepo)

        composeTestRule.setContent {
            val navController = rememberNavController()
            HomeScreen(bookViewModel = viewModel, navController = navController)
        }

        // Check if the UI correctly displays the error snag screen
        composeTestRule.onNodeWithText("Oops! There's a snag: Network crash").assertIsDisplayed()
    }

    // UI TEST 2: The Happy Path (Loads data AND navigates 2 screens)
    @Test
    fun happyPath_loadsDataAndNavigatesToDetails() {
        val fakeRepo = UITestFakeRepository()
        val viewModel = BookViewModel(fakeRepo)

        composeTestRule.setContent {
            val navController = rememberNavController()

            // A mini navigation graph to test exactly 2 screens!
            NavHost(navController = navController, startDestination = "Home") {
                composable("Home") {
                    HomeScreen(bookViewModel = viewModel, navController = navController)
                }
                composable("Details") {
                    DetailsScreen(vm = viewModel)
                }
            }
        }

        // 1. Verify the book loaded properly on the Home Screen
        composeTestRule.onNodeWithText("The Very Hungry Caterpillar").assertIsDisplayed()

        // 2. Click the book!
        composeTestRule.onNodeWithText("The Very Hungry Caterpillar").performClick()

        // 3. Verify it successfully navigated to the Details screen by checking for the Author text
        composeTestRule.onNodeWithText("Author: Eric Carle").assertIsDisplayed()
    }
}