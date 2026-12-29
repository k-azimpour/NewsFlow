package com.example.newsflow.di
import android.content.Context
import androidx.room.Room
import com.example.newsflow.data.NewApi
import com.example.newsflow.data.local.BookmarkDao
import com.example.newsflow.data.local.NewsDatabase
import com.example.newsflow.repository.NewsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object NewsModule {
    @Provides
    @Singleton
    fun provideApi(): NewApi{
        return Retrofit.Builder()
            .baseUrl("https://api.spaceflightnewsapi.net/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NewApi::class.java)
    }
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NewsDatabase{
        return Room.databaseBuilder(
            context,
            NewsDatabase::class.java,
            "news_db"
        ).fallbackToDestructiveMigration(dropAllTables = true)
            .build()
    }
    @Provides
    fun provideBookmarkDao(db: NewsDatabase): BookmarkDao{
        return db.bookmarkDao()
    }
    @Provides
    fun provideRepository(
        api: NewApi,
        dao : BookmarkDao
    ) : NewsRepository{
        return NewsRepository(api , dao)
    }

}