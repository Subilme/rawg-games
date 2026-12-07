package com.zonnon.rawg.games.di

import com.zonnon.rawg.games.feature.games.data.repositories.GameRepositoryImpl
import com.zonnon.rawg.games.feature.games.domain.repositories.GameRepository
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