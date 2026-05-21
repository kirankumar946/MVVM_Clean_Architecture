package com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase

import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.Post
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.PostParams
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.repository.PostRepository

/**
 * Use case to create a new post using the repository.
 * Encapsulates the business logic for post creation.
 */
class CreatePostUseCase(private val repository: PostRepository) {
    /**
     * Executes the use case.
     */
    suspend operator fun invoke(params: PostParams): Post {
        if (params.title.isBlank()) {
            throw IllegalArgumentException("Title cannot be empty")
        }
        return repository.createPost(params)
    }
}