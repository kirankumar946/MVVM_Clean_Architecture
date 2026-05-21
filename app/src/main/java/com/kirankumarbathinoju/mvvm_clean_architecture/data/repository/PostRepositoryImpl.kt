package com.kirankumarbathinoju.mvvm_clean_architecture.data.repository

import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.api.ApiService
import com.kirankumarbathinoju.mvvm_clean_architecture.data.mapper.toData
import com.kirankumarbathinoju.mvvm_clean_architecture.data.mapper.toDomain
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.Post
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.PostParams
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.User
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.repository.PostRepository

/**
 * Implementation of the [PostRepository] interface.
 * Coordinates data flow between the Domain layer and the Remote data source.
 */
class PostRepositoryImpl(private val api: ApiService) : PostRepository {

    override suspend fun getUsers(): List<User> {
        return api.getUsers().map { it.toDomain() }
    }

    override suspend fun createPost(params: PostParams): Post {
        return api.createPost(params.toData()).toDomain()
    }
}