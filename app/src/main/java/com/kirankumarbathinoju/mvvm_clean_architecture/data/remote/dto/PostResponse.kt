package com.kirankumarbathinoju.mvvm_clean_architecture.data.remote.dto

data class PostResponse(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)