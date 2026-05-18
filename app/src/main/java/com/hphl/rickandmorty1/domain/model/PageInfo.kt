package com.hphl.rickandmorty1.domain.model

data class PageInfo(
    val count: Int,
    val totalPages: Int,
    val nextPage: Int?,
    val previousPage: Int?
)