package com.dg.dragonball_kmp.data.repositories

import com.dg.dragonball_kmp.data.model.DragonballModel

interface CharacterRepository {
    suspend fun getCharacters(): Result<DragonballModel>
}