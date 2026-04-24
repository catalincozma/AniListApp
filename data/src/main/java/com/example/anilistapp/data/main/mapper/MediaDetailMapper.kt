package com.example.anilistapp.data.main.mapper

import com.example.anilistapp.data.graphql.GetMediaDetailsQuery
import com.example.anilistapp.domain.model.Character
import com.example.anilistapp.domain.model.MediaDetails

fun GetMediaDetailsQuery.Media.toMediaDetails() = MediaDetails(
    id = id,
    title = title?.romaji ?: "",
    titleEnglish = title?.english ?: "",
    description = description?.replace(Regex("<[^>]*>"), ""),
    coverImage = coverImage?.large,
    bannerImage = bannerImage,
    trailerUrl = trailer?.let {
      "https://youtube.com/watch?v=${it.id}"
    },
    genres = genres?.filterNotNull() ?: emptyList(),
    averageScore = averageScore,
    language = countryOfOrigin?.let { countryToLanguage(it.toString()) },
    episodes = episodes,
    duration = duration,
    status = status?.toString(),
    season = season?.toString(),
    characters = characters?.nodes?.mapNotNull { it?.toCharacter() } ?: emptyList()
)

fun GetMediaDetailsQuery.Node.toCharacter() = Character(
    id = id,
    name = name?.full ?: "",
    image = image?.medium
)

private fun countryToLanguage(country: String) = when (country) {
    "JP" -> "Japanese"
    "EN" -> "English"
    else -> null
}
