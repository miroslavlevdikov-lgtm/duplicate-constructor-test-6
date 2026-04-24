package neapolitan.fire.market

import android.app.Application
import neapolitan.fire.market.di.dataModule
import neapolitan.fire.market.di.dispatcherModule
import neapolitan.fire.market.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class NPLFRApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@NPLFRApplication)
            modules(appModules)
        }
    }
}