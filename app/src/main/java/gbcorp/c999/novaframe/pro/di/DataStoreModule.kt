package gbcorp.c999.novaframe.pro.di

import gbcorp.c999.novaframe.pro.data.datastore.SPRBTOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { SPRBTOnboardingPrefs(androidContext()) }
}