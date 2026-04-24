package com.example.anilistapp.data.main.di

import com.apollographql.apollo.ApolloClient
import com.example.anilistapp.data.main.repository.MediaDetailsRepositoryImpl
import com.example.anilistapp.data.main.repository.MediaRepositoryImpl
import com.example.anilistapp.domain.repo.MediaDetailsRepository
import com.example.anilistapp.domain.repo.MediaRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideMediaRepository(apolloClient: ApolloClient): MediaRepository {
        return MediaRepositoryImpl(apolloClient)
    }

    @Provides
    @Singleton
    fun provideMediaDetailRepository(apolloClient: ApolloClient): MediaDetailsRepository {
        return MediaDetailsRepositoryImpl(apolloClient)
    }
}
