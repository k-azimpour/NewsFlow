package com.example.newsflow.data
import retrofit2.http.GET
import retrofit2.http.Query
interface NewApi {
    @GET("v4/articles/")
    suspend fun getTopNews(
        @Query("limit") limit: Int =20,
        @Query("offset") offset:Int =0
    ): NewsResponse
}