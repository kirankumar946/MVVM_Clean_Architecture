package com.kirankumarbathinoju.mvvm_clean_architecture.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.Post
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.PostParams
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.User
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase.CreatePostUseCase
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase.GetPostsUseCase
import com.kirankumarbathinoju.mvvm_clean_architecture.utils.Resource
import com.kirankumarbathinoju.mvvm_clean_architecture.utils.Resource.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the Post and User related screens.
 * Orchestrates the UI state by communicating with Use Cases.
 */
@HiltViewModel
class PostViewModel @Inject constructor(
    private val getPostsUseCase: GetPostsUseCase,
    private val createPostUseCase: CreatePostUseCase
) : ViewModel() {

    /**
     * UI State for the list of users.
     */
    private val _usersState = MutableStateFlow<Resource<List<User>>>(Loading)
    val usersState: StateFlow<Resource<List<User>>> = _usersState

    /**
     * UI State for the post creation process.
     */
    private val _postState = MutableStateFlow<Resource<Post>?>(null)
    val postState: StateFlow<Resource<Post>?> get() = _postState

    /**
     * Fetches the list of users and updates [usersState].
     */
    fun fetchUsers() {
        viewModelScope.launch {
            _usersState.value = Loading
            try {
                val users = getPostsUseCase()
                _usersState.value = Success(users)
            } catch (e: Exception) {
                _usersState.value = Error(e.message ?: "Error")
            }
        }
    }

    /**
     * Creates a new post with the given [title] and [body].
     */
    fun createPost(title: String, body: String) {
        viewModelScope.launch {
            if (title.isBlank() || body.isBlank()) {
                _postState.value = Error("Fields cannot be empty")
                return@launch
            }

            _postState.value = Loading
            try {
                val response = createPostUseCase(
                    PostParams(title, body, 1)
                )
                _postState.value = Success(response)
            } catch (e: Exception) {
                _postState.value = Error(e.message ?: "Error")
            }
        }
    }
}