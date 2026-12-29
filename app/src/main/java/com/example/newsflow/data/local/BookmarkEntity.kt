package com.example.newsflow.data.local
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "bookmarks")
data class BookmarkEntity (
    @PrimaryKey
    val id : Int,
    val title: String,
    val summery: String,
    val imgUrl: String,
    val url: String,
    val publishedAt: String,
    val newsSite:String
)


