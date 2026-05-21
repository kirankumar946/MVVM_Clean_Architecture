package com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase

import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.User
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.repository.PostRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class GetPostsUseCaseTest {

    @Mock
    private lateinit var repository: PostRepository
    private lateinit var getPostsUseCase: GetPostsUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        getPostsUseCase = GetPostsUseCase(repository)
    }

    @Test
    fun `invoke should return users from repository`() = runBlocking {
        val expectedUsers = listOf(User(1, "John", "john@example.com"))
        `when`(repository.getUsers()).thenReturn(expectedUsers)

        val result = getPostsUseCase()

        assertEquals(expectedUsers, result)
    }
}