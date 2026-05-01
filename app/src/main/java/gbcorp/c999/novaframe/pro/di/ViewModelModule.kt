package gbcorp.c999.novaframe.pro.di

import gbcorp.c999.novaframe.pro.ui.viewmodel.NOFRBookingViewModel
import gbcorp.c999.novaframe.pro.ui.viewmodel.NOFRCheckoutViewModel
import gbcorp.c999.novaframe.pro.ui.viewmodel.SPRBTOnboardingVM
import gbcorp.c999.novaframe.pro.ui.viewmodel.NOFRServiceDetailsViewModel
import gbcorp.c999.novaframe.pro.ui.viewmodel.NOFRServiceViewModel
import gbcorp.c999.novaframe.pro.ui.viewmodel.SPRBTSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        SPRBTSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        SPRBTOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        NOFRServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        NOFRServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        NOFRBookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        NOFRCheckoutViewModel(
            bookingRepository = get(),
        )
    }
}