package com.kirankumarbathinoju.mvvm_clean_architecture.domain.repository

import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.User
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.Post
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.PostParams

/**
 * Interface defining the contract for post-related data operations.
 * This resides in the Domain layer and follows the Dependency Inversion Principle.
 */
interface PostRepository {
    /**
     * Fetches a list of users.
     * @return List of [User] domain entities.
     */
    suspend fun getUsers(): List<User>

    /**
     * Creates a new post.
     * @param params The parameters required to create a post.
     * @return The created [Post] domain entity.
     */
    suspend fun createPost(params: PostParams): Post
}