package com.example.newsflow.data

import com.google.gson.annotations.SerializedName

data class NewsResponse(
    val results: List<NetworkArticle>
)
data class NetworkArticle(
    val id: Int,
    val title: String,
    val summery: String,
    @SerializedName("img_url") val imgUrl: String,
    val url: String,
    @SerializedName("news_site") val newsSite: String,
    @SerializedName("published_at") val publishedAt: String

)