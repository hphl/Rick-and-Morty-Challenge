package com.hphl.rickandmorty1.domain.usecase

import com.hphl.rickandmorty1.domain.model.PagedCharacters
import com.hphl.rickandmorty1.domain.repository.CharacterRepository
import jakarta.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(page: Int): PagedCharacters {
        return repository.getCharacters(page)
    }
}