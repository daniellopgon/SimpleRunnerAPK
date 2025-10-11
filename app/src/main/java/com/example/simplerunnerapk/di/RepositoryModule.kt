package com.example.simplerunnerapk.di

import com.example.simplerunnerapk.domain.repository.ScoreRepository
import com.example.simplerunnerapk.domain.repository.ScoreRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindScoreRepository(impl: ScoreRepositoryImpl): ScoreRepository
}