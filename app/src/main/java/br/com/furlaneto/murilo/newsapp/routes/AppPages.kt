package br.com.furlaneto.murilo.newsapp.routes

sealed class AppPages(val route: String) {
    object HomeScreen: AppPages("home")
    object ExploreScreen: AppPages("explore")
    object SavedScreen: AppPages("saved")
    object SettingsScreen: AppPages("settings")
    object ArticleDetailScreen: AppPages("details")
}