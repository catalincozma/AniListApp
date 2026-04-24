package com.example.anilistapp.domain.model


data class Media(
    val id: Int,
    val title: String ?= null,
    val titleEnglish: String? = null,
    val coverImage: String? = null,
    val bannerImage: String? = null,
    val averageScore: Int? = null,
    val duration: Int? = null,
    val genres: List<String>,
    val episodes: Int? = null,
    val status: String? = null,
    val type: String? = null
)