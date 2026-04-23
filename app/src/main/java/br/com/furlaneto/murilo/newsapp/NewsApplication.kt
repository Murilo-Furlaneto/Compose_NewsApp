package br.com.furlaneto.murilo.newsapp

import android.app.Application
import br.com.furlaneto.murilo.newsapp.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class NewsApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@NewsApplication)
            modules(appModules)
        }
    }
}