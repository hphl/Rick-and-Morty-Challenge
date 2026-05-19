package com.hphl.rickandmorty1.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hphl.rickandmorty1.domain.usecase.GetCharactersUseCase
import com.hphl.rickandmorty1.presentation.state.CharacterUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class CharacterViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<CharacterUiState>(CharacterUiState.Loading)

    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    init {
        fetchCharacters()
    }

    fun fetchCharacters(page: Int = 1) {
        viewModelScope.launch {
            _uiState.value = CharacterUiState.Loading

            try {
                val result = getCharactersUseCase(page)

                _uiState.value = CharacterUiState.Success(
                    characters = result.characters
                )
            } catch (exception: Exception) {
                _uiState.value = CharacterUiState.Error(
                    message = exception.message ?: "Unknown error"
                )
            }
        }
    }
}