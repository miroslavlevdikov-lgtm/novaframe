package gbcorp.c999.novaframe.pro

import android.app.Application
import gbcorp.c999.novaframe.pro.di.dataModule
import gbcorp.c999.novaframe.pro.di.dispatcherModule
import gbcorp.c999.novaframe.pro.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class NOFRApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@NOFRApplication)
            modules(appModules)
        }
    }
}