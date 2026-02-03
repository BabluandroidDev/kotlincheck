package com.example.kotlintest

data class PostResponse(
    val posts: List<post>
)

data class post (val id: Int, val title: String, val body: String, val userId: Int)