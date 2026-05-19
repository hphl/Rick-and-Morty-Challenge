package com.hphl.rickandmorty1.presentation.state

import com.hphl.rickandmorty1.domain.model.Character

sealed interface CharactersUiState {

    data object Loading : CharactersUiState

    data class Success(
        val characters: List<Character>
    ) : CharactersUiState

    data class Error(
        val message: String
    ) : CharactersUiState
}