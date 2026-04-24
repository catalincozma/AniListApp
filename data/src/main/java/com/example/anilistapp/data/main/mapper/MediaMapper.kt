package com.example.anilistapp.data.main.mapper

import android.R.attr.duration
import com.example.anilistapp.data.graphql.GetNowShowingQuery
import com.example.anilistapp.data.graphql.GetPopularQuery
import com.example.anilistapp.domain.model.Media

fun GetNowShowingQuery.Medium.toMedia() = Media(
    id = id,
    title = title?.romaji ?: "",
    titleEnglish = title?.english ?: "",
    coverImage = coverImage?.large,
    bannerImage = bannerImage,
    averageScore = averageScore,
    genres = genres?.filterNotNull() ?: emptyList(),
    episodes = episodes,
    status = status?.toString(),
    duration = duration
)

fun GetPopularQuery.Medium.toMedia() = Media(
    id = id,
    title = title?.romaji ?: "",
    titleEnglish = title?.english ?: "",
    coverImage = coverImage?.large,
    bannerImage = bannerImage,
    averageScore = averageScore,
    genres = genres?.filterNotNull() ?: emptyList(),
    episodes = episodes,
    status = status?.toString(),
    duration = duration
)
