package com.example.newsflow.viewmodel
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsflow.data.Article
import com.example.newsflow.data.local.BookmarkEntity
import com.example.newsflow.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject
sealed class NewsUiState{
    object Loading: NewsUiState()
    data class Success(val article : List<Article>): NewsUiState()
    data class Error(val message: String): NewsUiState()
}
@HiltViewModel
class NewsViewModel @Inject constructor(private val repository: NewsRepository) : ViewModel(){
    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState : StateFlow<NewsUiState> = _uiState
    private val _bookMarks = MutableStateFlow<List<BookmarkEntity>>(emptyList())
    val bookMarks : StateFlow<List<BookmarkEntity>> =_bookMarks
    init{
        fetchNews()
        observBookmarks()
    }
    fun fetchNews(){
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            try {
                val article = repository.getTopNews()
                _uiState.value = NewsUiState.Success(article)
            } catch (e: Exception){
                _uiState.value = NewsUiState.Error(e.message ?:"Unknown error")
            }
        }
    }
    fun observBookmarks(){
        // when ever we change the marked one it updates it
        viewModelScope.launch {
            repository.bookmarks.collectLatest { list->
                _bookMarks.value = list
            }

        }
    }
    fun toggleBookMarks(article: Article){
        // the mark button
        viewModelScope.launch {
            repository.toggleBookmark(article)
        }
    }



}
