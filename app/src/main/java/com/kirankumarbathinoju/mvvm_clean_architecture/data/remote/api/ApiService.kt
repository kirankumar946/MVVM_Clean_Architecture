package com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.api

import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.PostRequest
import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.PostResponse
import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.UserResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<UserResponse>

    @POST("posts")
    suspend fun createPost(@Body request: PostRequest): PostResponse
}