package br.com.furlaneto.murilo.newsapp.routes

import android.net.Uri
import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import br.com.furlaneto.murilo.newsapp.domain.entity.Article
import br.com.furlaneto.murilo.newsapp.presentation.screen.*
import br.com.furlaneto.murilo.newsapp.presentation.viewmodel.NewsViewModel
import br.com.furlaneto.murilo.newsapp.presentation.viewmodel.ThemeViewModel
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.koin.androidx.compose.koinViewModel
import kotlin.reflect.typeOf

@Serializable
data class ArticleDetailRoute(val article: Article)

val ArticleNavType = object : NavType<Article>(isNullableAllowed = false) {
    override fun get(bundle: Bundle, key: String): Article? {
        return bundle.getString(key)?.let { Json.decodeFromString(it) }
    }
    override fun parseValue(value: String): Article {
        return Json.decodeFromString(Uri.decode(value))
    }
    override fun serializeAsValue(value: Article): String {
        return Uri.encode(Json.encodeToString(value))
    }
    override fun put(bundle: Bundle, key: String, value: Article) {
        bundle.putString(key, Json.encodeToString(value))
    }
}

@Composable
fun AppRoutes(
    navController: NavHostController,
    themeViewModel: ThemeViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = AppPages.HomeScreen.route,
        modifier = modifier
    ) {
        composable(route = AppPages.HomeScreen.route) {
            HomeScreen(
                onArticleClick = { article ->
                    navController.navigate(ArticleDetailRoute(article))
                },
                newsViewModel = koinViewModel()
            )
        }
        
        composable(route = AppPages.ExploreScreen.route) {
            ExploreScreen(
                onArticleClick = { article ->
                    navController.navigate(ArticleDetailRoute(article))
                },
                viewModel = koinViewModel()
            )
        }
        
        composable(route = AppPages.SavedScreen.route) {
            SavedScreen(viewModel = koinViewModel(), onArticleClick = { article ->
                navController.navigate(ArticleDetailRoute(article))
            })
        }
        
        composable(route = AppPages.SettingsScreen.route) {
            SettingsScreen(themeViewModel = themeViewModel)
        }
        
        composable<ArticleDetailRoute>(
            typeMap = mapOf(typeOf<Article>() to ArticleNavType)
        ) { backStackEntry ->
            val route: ArticleDetailRoute = backStackEntry.toRoute()
            ArticleDetailScreen(
                article = route.article,
                onBackClick = { navController.popBackStack() },
                viewModel = koinViewModel()
            )
        }
    }
}