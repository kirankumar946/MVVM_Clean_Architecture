package com.kirankumarbathinoju.mvvm_clean_architecture.presentation.viewmodel

import app.cash.turbine.test
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.Post
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.PostParams
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.User
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase.CreatePostUseCase
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase.GetPostsUseCase
import com.kirankumarbathinoju.mvvm_clean_architecture.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

@OptIn(ExperimentalCoroutinesApi::class)
class PostViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var getPostsUseCase: GetPostsUseCase
    @Mock
    private lateinit var createPostUseCase: CreatePostUseCase

    private lateinit var viewModel: PostViewModel

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        viewModel = PostViewModel(getPostsUseCase, createPostUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchUsers should update usersState with success`() = runTest {
        val users = listOf(User(1, "John", "john@example.com"))
        `when`(getPostsUseCase()).thenReturn(users)

        viewModel.fetchUsers()

        viewModel.usersState.test {
            assertEquals(Resource.Loading, awaitItem())
            assertEquals(Resource.Success(users), awaitItem())
        }
    }

    @Test
    fun `fetchUsers should update usersState with error on failure`() = runTest {
        val errorMessage = "Network Error"
        `when`(getPostsUseCase()).thenThrow(RuntimeException(errorMessage))

        viewModel.fetchUsers()

        viewModel.usersState.test {
            assertEquals(Resource.Loading, awaitItem())
            assertEquals(Resource.Error(errorMessage), awaitItem())
        }
    }

    @Test
    fun `createPost should update postState with success`() = runTest {
        val title = "Title"
        val body = "Body"
        val params = PostParams(title, body, 1)
        val post = Post(1, title, body, 1)
        `when`(createPostUseCase(params)).thenReturn(post)

        viewModel.createPost(title, body)

        viewModel.postState.test {
            assertEquals(null, awaitItem())
            assertEquals(Resource.Loading, awaitItem())
            assertEquals(Resource.Success(post), awaitItem())
        }
    }
}