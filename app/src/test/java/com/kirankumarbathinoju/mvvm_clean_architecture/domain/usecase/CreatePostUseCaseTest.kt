package com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase

import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.Post
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.PostParams
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.repository.PostRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class CreatePostUseCaseTest {

    @Mock
    private lateinit var repository: PostRepository
    private lateinit var createPostUseCase: CreatePostUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        createPostUseCase = CreatePostUseCase(repository)
    }

    @Test
    fun `invoke should create post when title is valid`() = runBlocking {
        val params = PostParams("Title", "Body", 1)
        val expectedPost = Post(1, "Title", "Body", 1)
        `when`(repository.createPost(params)).thenReturn(expectedPost)

        val result = createPostUseCase(params)

        assertEquals(expectedPost, result)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `invoke should throw exception when title is empty`() = runBlocking {
        val params = PostParams("", "Body", 1)
        createPostUseCase(params)
        Unit
    }
}