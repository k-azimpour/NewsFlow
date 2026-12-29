package com.example.newsflow.data

data class Article(
    val id: Int,
    val title: String,
    val summery: String? = null,
    val imgUrl: String ? = null,
    val url:String,
    val newsSite: String,
    val publishedAt: String
)
