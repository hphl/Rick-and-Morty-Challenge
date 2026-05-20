package com.hphl.rickandmorty1.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.hphl.rickandmorty1.presentation.state.CharactersUiState
import com.hphl.rickandmorty1.presentation.components.CharactersContent
import com.hphl.rickandmorty1.presentation.components.ErrorContent
import com.hphl.rickandmorty1.presentation.components.LoadingContent

@Composable
fun CharactersScreen(
    modifier: Modifier = Modifier,
    uiState: CharactersUiState,
    onRetry: () -> Unit,
) {

    when (uiState) {
        is CharactersUiState.Loading -> {
            LoadingContent(modifier)
        }

        is CharactersUiState.Success -> {
            CharactersContent(
                characters = uiState.characters,
                modifier = modifier
            )
        }

        is CharactersUiState.Error -> {
            ErrorContent(
                message = "Something went wrong. Please try again.",
                onRetry = onRetry,
                modifier = modifier
            )
        }
    }
}