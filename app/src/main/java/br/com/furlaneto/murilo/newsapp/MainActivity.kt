package br.com.furlaneto.murilo.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import br.com.furlaneto.murilo.newsapp.presentation.components.BottomBarComponent
import br.com.furlaneto.murilo.newsapp.presentation.viewmodel.ThemeViewModel
import br.com.furlaneto.murilo.newsapp.routes.AppRoutes
import br.com.furlaneto.murilo.newsapp.ui.theme.NewsAppTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeViewModel: ThemeViewModel = koinViewModel()
            val isDarkMode by themeViewModel.isDarkMode.collectAsState()

            NewsAppTheme(darkTheme = isDarkMode) {
                MainContent(themeViewModel)
            }
        }
    }
}

@Composable
fun MainContent(themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()
    
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { 
            BottomBarComponent(navController = navController) 
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())) {
            AppRoutes(
                navController = navController,
                themeViewModel = themeViewModel
            )
        }
    }
}