package com.example.newsflow
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.newsflow.screen.BookmarksScreen
import com.example.newsflow.screen.DetailScreen
import com.example.newsflow.screen.HomeScreen
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        HomeScreen(
                            onArticleClick = { id ->
                                navController.navigate("detail/$id")
                            },
                            onBookmarksClick = {
                                navController.navigate("bookmarks")
                            }
                        )
                    }
                    composable("detail/{articleId}") { backStackEntry ->
                        val articleId = backStackEntry.arguments?.getString("articleId")?.toIntOrNull() ?: 0
                        DetailScreen(
                            articleId = articleId,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("bookmarks") {
                        BookmarksScreen(
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

}