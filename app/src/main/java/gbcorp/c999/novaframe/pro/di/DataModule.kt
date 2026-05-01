package gbcorp.c999.novaframe.pro.di

import gbcorp.c999.novaframe.pro.data.repository.NOFRBookingRepository
import gbcorp.c999.novaframe.pro.data.repository.SPRBTOnboardingRepo
import gbcorp.c999.novaframe.pro.data.repository.NOFRServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        SPRBTOnboardingRepo(
            sprbtOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { NOFRServiceRepository() }

    single{
        NOFRBookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}