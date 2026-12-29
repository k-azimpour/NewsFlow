package com.example.newsflow.repository
import com.example.newsflow.data.Article
import com.example.newsflow.data.NetworkArticle
import com.example.newsflow.data.NewApi
import com.example.newsflow.data.local.BookmarkDao
import com.example.newsflow.data.local.BookmarkEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
class NewsRepository @Inject constructor(
    private val api : NewApi,
    private val dao : BookmarkDao
) {   //fetch Article from internet and convert it to ui model
    suspend fun getTopNews(): List<Article>{
        // fetching from api is a one time thing so we used list
    return api.getTopNews().results.map { it.toArticle() }
}
val bookmarks: Flow<List<BookmarkEntity>> = dao.getAllBookmarks()
    suspend fun toggleBookmark(article: Article){
        val isSaved = dao.isBookmarked(article.id)
        val entity = article.toEntity()
        if(isSaved){
            dao.delete(entity)
        } else{
            dao.insert(entity)
        }
    }
    private fun NetworkArticle.toArticle() = Article(
        id = id ,
        title = title,
        summery = summery,
        imgUrl = imageUrl,
        url = url,
        newsSite = newsSite,
        publishedAt = publishedAt
    )
    private fun Article.toEntity() = BookmarkEntity(
        id = id ,
        title = title ,
        summery = summery ,
        imgUrl = imgUrl,
        url = url ,
        newsSite = newsSite,
        publishedAt = publishedAt
    )

}