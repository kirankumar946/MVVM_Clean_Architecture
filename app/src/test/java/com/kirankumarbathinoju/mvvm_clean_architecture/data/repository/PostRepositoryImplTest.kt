package com.kirankumarbathinoju.mvvm_clean_architecture.data.repository

import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.api.ApiService
import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.PostRequest
import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.PostResponse
import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.UserResponse
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.PostParams
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class PostRepositoryImplTest {

    @Mock
    private lateinit var apiService: ApiService
    private lateinit var repository: PostRepositoryImpl

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        repository = PostRepositoryImpl(apiService)
    }

    @Test
    fun `getUsers should return domain users`() = runBlocking {
        val remoteUsers = listOf(UserResponse(1, "John", "john@example.com"))
        `when`(apiService.getUsers()).thenReturn(remoteUsers)

        val result = repository.getUsers()

        assertEquals(1, result.size)
        assertEquals("John", result[0].name)
    }

    @Test
    fun `createPost should return domain post`() = runBlocking {
        val params = PostParams("Title", "Body", 1)
        val remotePost = PostResponse(1, "Title", "Body", 1)
        `when`(apiService.createPost(PostRequest("Title", "Body", 1))).thenReturn(remotePost)

        val result = repository.createPost(params)

        assertEquals("Title", result.title)
        assertEquals(1, result.id)
    }
}