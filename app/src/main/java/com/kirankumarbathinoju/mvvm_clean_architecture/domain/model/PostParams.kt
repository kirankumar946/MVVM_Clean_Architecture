package com.kirankumarbathinoju.mvvm_clean_architecture.domain.model

data class PostParams(
    val title: String,
    val body: String,
    val userId: Int
)