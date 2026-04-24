package neapolitan.fire.market.di

import neapolitan.fire.market.data.repository.CartRepository
import neapolitan.fire.market.data.repository.NPLFROnboardingRepo
import neapolitan.fire.market.data.repository.OrderRepository
import neapolitan.fire.market.data.repository.ProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        NPLFROnboardingRepo(
            nplfrOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ProductRepository() }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}