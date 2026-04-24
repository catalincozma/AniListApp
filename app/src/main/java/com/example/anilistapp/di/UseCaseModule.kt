package com.example.anilistapp.di

import com.example.anilistapp.domain.usecase.GetMediaDetailsUseCase
import com.example.anilistapp.domain.usecase.GetNowShowingUseCase
import com.example.anilistapp.domain.usecase.GetPopularUseCase
import com.example.anilistapp.domain.usecase.impl.GetMediaDetailsUseCaseImpl
import com.example.anilistapp.domain.usecase.impl.GetNowShowingUseCaseImpl
import com.example.anilistapp.domain.usecase.impl.GetPopularUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class UseCaseModule {

    @Binds
    abstract fun bindGetNowShowingUseCase(
        impl: GetNowShowingUseCaseImpl
    ): GetNowShowingUseCase

    @Binds
    abstract fun bindGetPopularUseCase(
        impl: GetPopularUseCaseImpl
    ): GetPopularUseCase

    @Binds
    abstract fun bindGetMediaDetailsUseCase(
        impl: GetMediaDetailsUseCaseImpl
    ): GetMediaDetailsUseCase
}
