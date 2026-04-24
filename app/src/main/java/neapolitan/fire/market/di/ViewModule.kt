package neapolitan.fire.market.di

import neapolitan.fire.market.ui.viewmodel.AppViewModel
import neapolitan.fire.market.ui.viewmodel.CartViewModel
import neapolitan.fire.market.ui.viewmodel.CheckoutViewModel
import neapolitan.fire.market.ui.viewmodel.NPLFROnboardingVM
import neapolitan.fire.market.ui.viewmodel.OrderViewModel
import neapolitan.fire.market.ui.viewmodel.ProductDetailsViewModel
import neapolitan.fire.market.ui.viewmodel.ProductViewModel
import neapolitan.fire.market.ui.viewmodel.NPLFRSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        NPLFRSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        NPLFROnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}