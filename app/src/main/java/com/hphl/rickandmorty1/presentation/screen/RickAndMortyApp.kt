package com.hphl.rickandmorty1.presentation.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.hphl.rickandmorty1.ui.theme.RickAndMorty1Theme

@Composable
fun RickAndMortyApp() {
    RickAndMorty1Theme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            CharacterListScreen(
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}