package com.zonnon.rawg.games.di

import com.zonnon.rawg.games.feature.home.data.repository.GameRepositoryImpl
import com.zonnon.rawg.games.feature.home.domain.repository.GameRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindGameRepository(
        implementation: GameRepositoryImpl
    ): GameRepository
}