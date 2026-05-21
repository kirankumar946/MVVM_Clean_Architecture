package com.kirankumarbathinoju.mvvm_clean_architecture.domain.usecase

import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.User
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.repository.PostRepository

/**
 * Use case to retrieve the list of users from the repository.
 * Encapsulates the business logic for fetching user data.
 */
class GetPostsUseCase(private val repository: PostRepository) {
    /**
     * Executes the use case.
     */
    suspend operator fun invoke(): List<User> {
        return repository.getUsers()
    }
}