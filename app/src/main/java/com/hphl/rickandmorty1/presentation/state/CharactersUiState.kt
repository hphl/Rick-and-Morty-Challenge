package com.hphl.rickandmorty1.presentation.state

import com.hphl.rickandmorty1.domain.model.Character

sealed interface CharacterUiState {

    data object Loading : CharacterUiState

    data class Success(
        val characters: List<Character>
    ) : CharacterUiState

    data class Error(
        val message: String
    ) : CharacterUiState
}