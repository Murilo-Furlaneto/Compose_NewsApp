package br.com.furlaneto.murilo.newsapp.di

import androidx.room.Room
import br.com.furlaneto.murilo.newsapp.data.database.NewsDatabase
import br.com.furlaneto.murilo.newsapp.data.repository.NewsRepositoryImpl
import br.com.furlaneto.murilo.newsapp.data.service.RetrofitService
import br.com.furlaneto.murilo.newsapp.domain.repository.NewsRepository
import br.com.furlaneto.murilo.newsapp.domain.usecase.*
import br.com.furlaneto.murilo.newsapp.presentation.viewmodel.ExploreViewModel
import br.com.furlaneto.murilo.newsapp.presentation.viewmodel.NewsViewModel
import br.com.furlaneto.murilo.newsapp.presentation.viewmodel.ThemeViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            NewsDatabase::class.java,
            NewsDatabase.DATABASE_NAME
        ).fallbackToDestructiveMigration().build()
    }
    single { get<NewsDatabase>().articleDao() }
}

val repositoryModule = module {
    single<NewsRepository> { NewsRepositoryImpl(get(), get()) }
}

val networkModule = module {
    single { RetrofitService.apiService }
}

val useCaseModule = module {
    single { GetNewsUseCase(get()) }
    single { GetTopHeadlinesUseCase(get()) }
    single { GetNewsByCategoryUseCase(get()) }
    single { GetFavoriteArticles(get()) }
    single { DeleteFavoriteUseCase(get()) }
    single { SaveFavoriteUseCase(get()) }
}

val viewModelModule = module {
    viewModel { NewsViewModel(get(), get(), get(), get(), get()) }
    viewModel { ExploreViewModel(get(), get(), get()) }
    viewModel { ThemeViewModel() }
}

val appModules = listOf(
    databaseModule,
    repositoryModule,
    networkModule,
    useCaseModule,
    viewModelModule
)