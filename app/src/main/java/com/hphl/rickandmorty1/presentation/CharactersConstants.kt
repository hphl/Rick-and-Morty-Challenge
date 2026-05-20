package com.hphl.rickandmorty1.presentation

import com.hphl.rickandmorty1.domain.model.Character

object CharactersConstants {
    val CHARACTER_RICK = Character(
        id = 1,
        name = "Rick Sanchez",
        status = "Alive",
        species = "Human",
        image = "https://rickandmortyapi.com/api/character/avatar/1.jpeg"
    )
}