package com.dg.dragonball_kmp.presentation.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dg.dragonball_kmp.data.model.DragonballModel
import com.dg.dragonball_kmp.domain.GetCharacterUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GetCharacterViewModel(private val getCharacterUseCase: GetCharacterUseCase) : ViewModel() {

    private var _state = MutableStateFlow<CharacterState>(CharacterState.Initiate)
    val state: StateFlow<CharacterState> = _state

    init {
        getCharacters()
    }

    fun getCharacters() {

        viewModelScope.launch {
            _state.value = CharacterState.Initiate
            getCharacterUseCase().collect { result ->
                result.onSuccess { value ->
                    _state.value = CharacterState.Success(value)
                }.onFailure {
                    _state.value = CharacterState.Error(it.message.toString())
                }
            }
        }
    }

}

sealed interface CharacterState {
    object Initiate : CharacterState
    data class Success(val data: DragonballModel) : CharacterState
    data class Error(val message: String) : CharacterState
}