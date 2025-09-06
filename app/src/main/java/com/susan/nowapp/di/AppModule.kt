package com.susan.nowapp.di

import com.susan.nowapp.features.login.data.LoginRepositoryImpl
import com.susan.nowapp.features.login.domain.repository.LoginRepository
import com.susan.nowapp.features.login.domain.usecase.LoginUseCase
import com.susan.nowapp.features.login.presentation.LoginViewModel
import com.susan.nowapp.features.olvidepass.data.OlvidepassRepositoryImpl
import com.susan.nowapp.features.olvidepass.domain.repository.OlvidepassRepository
import com.susan.nowapp.features.olvidepass.domain.usecase.OlvidepassUseCase
import com.susan.nowapp.features.olvidepass.presentation.OlvidepassViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module{

    //repositorio
    single<LoginRepository>{ LoginRepositoryImpl() }
    single<OlvidepassRepository>{ OlvidepassRepositoryImpl() }

    //UseCase
    factory { LoginUseCase(get()) }
    factory { OlvidepassUseCase(get()) }

    //ViewModel
    viewModel { LoginViewModel(get())}
    viewModel { OlvidepassViewModel(get()) }
}