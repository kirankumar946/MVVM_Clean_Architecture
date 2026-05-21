package com.kirankumarbathinoju.mvvm_clean_architecture.data.mapper

import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.UserResponse
import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.PostRequest
import com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto.PostResponse
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.User
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.Post
import com.kirankumarbathinoju.mvvm_clean_architecture.domain.model.PostParams

fun UserResponse.toDomain(): User {
    return User(
        id = this.id,
        name = this.name,
        email = this.email
    )
}

fun PostResponse.toDomain(): Post {
    return Post(
        id = this.id,
        title = this.title,
        body = this.body,
        userId = this.userId
    )
}

fun PostParams.toData(): PostRequest {
    return PostRequest(
        title = this.title,
        body = this.body,
        userId = this.userId
    )
}