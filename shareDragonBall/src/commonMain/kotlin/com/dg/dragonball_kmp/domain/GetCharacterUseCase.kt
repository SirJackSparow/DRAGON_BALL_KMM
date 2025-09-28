package com.dg.dragonball_kmp.domain

import com.dg.dragonball_kmp.data.model.DragonballModel
import com.dg.dragonball_kmp.data.repositories.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GetCharacterUseCase(private val characterRepository: CharacterRepository) {
    operator fun invoke(): Flow<Result<DragonballModel>> =
        flow {
            try {
                characterRepository.getCharacters().onSuccess {
                    emit(Result.success(it))
                }.onFailure {
                    emit(Result.failure(it))
                }
            } catch (e: Exception) {
                emit(Result.failure(e))
            }
        }
}