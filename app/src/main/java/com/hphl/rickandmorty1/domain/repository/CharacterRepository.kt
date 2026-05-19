package com.hphl.rickandmorty1.domain.repository

import com.hphl.rickandmorty1.domain.model.PagedCharacters

interface CharacterRepository {
    suspend fun getCharacters(page: Int): PagedCharacters
}