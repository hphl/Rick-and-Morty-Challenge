package com.hphl.rickandmorty1.data.repository

import com.hphl.rickandmorty1.data.api.RickAndMortyApiService
import com.hphl.rickandmorty1.data.mapper.toDomain
import com.hphl.rickandmorty1.domain.model.PagedCharacters
import com.hphl.rickandmorty1.domain.repository.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val apiService: RickAndMortyApiService
): CharacterRepository {
    override suspend fun getCharacters(page: Int): PagedCharacters {
        return apiService
            .getCharacters(page)
            .toDomain()
    }
}