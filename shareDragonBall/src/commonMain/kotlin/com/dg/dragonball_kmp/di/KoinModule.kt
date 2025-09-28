package com.dg.dragonball_kmp.di

import com.dg.dragonball_kmp.data.api.ApiClient
import com.dg.dragonball_kmp.data.repositories.CharacterRepoImpl
import com.dg.dragonball_kmp.data.repositories.CharacterRepository
import com.dg.dragonball_kmp.domain.GetCharacterUseCase
import com.dg.dragonball_kmp.presentation.vm.GetCharacterViewModel
import io.ktor.client.engine.HttpClientEngine
import org.koin.dsl.module

fun appModule(engine: HttpClientEngine) = module {
    single { ApiClient(engine) }
    single<CharacterRepository> { CharacterRepoImpl(get()) }
    factory { GetCharacterUseCase(get()) }
    factory { GetCharacterViewModel(get()) }
}