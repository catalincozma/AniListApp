package com.example.anilistapp.domain.model

data class MediaDetails(
    val id: Int,
    val title: String? = null,
    val titleEnglish: String? = null,
    val genres: List<String> = emptyList(),
    val characters: List<Character> = emptyList(),
    val description: String? = null,
    val coverImage: String? = null,
    val bannerImage: String? = null,
    val trailerUrl: String? = null,
    val averageScore: Int? = null,
    val language: String? = null,
    val episodes: Int? = null,
    val duration: Int? = null,
    val status: String? = null,
    val season: String? = null,
)