package com.hphl.rickandmorty1.domain.model

data class PagedCharacters(
    val characters: List<Character>,
    val pageInfo: PageInfo
)