package com.kirankumarbathinoju.mvvm_clean_architecture.domain.model

data class Post(
    val id: Int,
    val title: String,
    val body: String,
    val userId: Int
)