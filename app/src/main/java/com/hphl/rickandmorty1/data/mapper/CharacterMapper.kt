package com.hphl.rickandmorty1.data.mapper

import com.hphl.rickandmorty1.data.dto.CharacterDto
import com.hphl.rickandmorty1.data.dto.CharacterResponseDto
import com.hphl.rickandmorty1.data.dto.InfoDto
import com.hphl.rickandmorty1.domain.model.Character
import com.hphl.rickandmorty1.domain.model.PageInfo
import com.hphl.rickandmorty1.domain.model.PagedCharacters

fun CharacterDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        status = status,
        species = species,
        image = image
    )
}

fun CharacterResponseDto.toDomain(): PagedCharacters {
    return PagedCharacters(
        characters = results.map { it.toDomain() },
        pageInfo = info.toDomain()
    )
}

fun InfoDto.toDomain(): PageInfo {
    return PageInfo(
        nextPage = extractPageNumber(this.next),
        count = this.count,
        totalPages = this.pages,
        previousPage = extractPageNumber(this.prev),
    )
}

private fun extractPageNumber(nextUrl: String?): Int? {
    return nextUrl
        ?.substringAfter("page=", "")
        ?.toIntOrNull()
}