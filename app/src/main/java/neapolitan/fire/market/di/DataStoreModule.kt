package neapolitan.fire.market.di

import neapolitan.fire.market.data.datastore.NPLFROnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { NPLFROnboardingPrefs(androidContext()) }
}