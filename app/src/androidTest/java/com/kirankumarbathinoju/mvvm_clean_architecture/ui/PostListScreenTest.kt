package com.kirankumarbathinoju.mvvm_clean_architecture.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.User
import com.kirankumarbathinoju.mvvm_clean_architecture.presentation.ui.screen.PostListContent
import com.kirankumarbathinoju.mvvm_clean_architecture.utils.Resource
import org.junit.Rule
import org.junit.Test

class PostListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun postListScreen_showsUsers_whenSuccess() {
        val users = listOf(
            User(1, "Alice", "alice@example.com"),
            User(2, "Bob", "bob@example.com")
        )

        composeTestRule.setContent {
            PostListContent(
                state = Resource.Success(users),
                onNavigateToPost = {}
            )
        }

        composeTestRule.onNodeWithText("Alice").assertIsDisplayed()
        composeTestRule.onNodeWithText("Bob").assertIsDisplayed()
    }

    @Test
    fun postListScreen_showsError_whenError() {
        val errorMessage = "Failed to load users"

        composeTestRule.setContent {
            PostListContent(
                state = Resource.Error(errorMessage),
                onNavigateToPost = {}
            )
        }

        composeTestRule.onNodeWithText(errorMessage).assertIsDisplayed()
    }
}