package com.tomtomdemo.di

import com.tomtomdemo.data.repository.MapRepositoryImpl
import com.tomtomdemo.domain.repository.MapRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideMapRepository(
        impl: MapRepositoryImpl
    ): MapRepository = impl
}
