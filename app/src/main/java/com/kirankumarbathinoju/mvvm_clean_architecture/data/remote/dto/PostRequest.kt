package com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto

data class PostRequest(
    val title: String,
    val body: String,
    val userId: Int
)