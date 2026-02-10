package com.frcoding.kioskapp.di

import com.frcoding.kioskapp.data.remote.ApolloProvider
import com.frcoding.kioskapp.data.remote.graphql.GraphQlService
import com.frcoding.kioskapp.data.remote.graphql.GraphQlServiceImpl
import com.frcoding.kioskapp.data.repository.MerchantRepositoryImpl
import com.frcoding.kioskapp.domain.repository.MerchantRepository
import com.frcoding.kioskapp.presentation.menu_screen.MenuScreenViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val networkModule = module {
    single { ApolloProvider.client }
}

val graphQlServiceModule = module {
    single<GraphQlService> { GraphQlServiceImpl(get()) }
}

val merchantRepositoryModule = module {
    single<MerchantRepository> { MerchantRepositoryImpl(get()) }
}

val menuViewModelModule = module {
    viewModelOf(::MenuScreenViewModel)
}