package com.example.week7hw

import org.junit.Assert.assertEquals
import org.junit.Test

class BookReducerTest {

    @Test
    fun `FetchBooks action sets state to Loading and clears errors`() {
        // Arrange: Set up our starting point with a fake error to ensure it gets cleared
        val oldState = BookState(uiState = UiState.Empty, errorMessage = "Some old error")

        // We want to test what happens when the user triggers a fetch
        val action = BookAction.FetchBooks

        // Act: Run the reducer function
        val newState = bookReducer(state = oldState, action = action)

        // Assert: Check if the reducer did its job right
        // The UI should immediately switch to the Loading spinner
        assertEquals(UiState.Loading, newState.uiState)

        // The old error message should be wiped out (set to null)
        assertEquals(null, newState.errorMessage)
    }
}