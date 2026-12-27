package com.example.newsflow.data

data class Article(
    val id: Int,
    val title: String,
    val summery: String,
    val imgUrl: String,
    val url:String,
    val newsSite: String,
    val publishedAt: String
)
