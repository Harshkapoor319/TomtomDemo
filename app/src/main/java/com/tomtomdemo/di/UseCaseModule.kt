package com.tomtomdemo.di

import com.tomtomdemo.domain.repository.MapRepository
import com.tomtomdemo.domain.usecase.GetNearbyPlacesUseCase
import com.tomtomdemo.domain.usecase.GetRouteUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object UseCaseModule {

    @Provides
    fun provideGetNearbyPlacesUseCase(
        repository: MapRepository
    ): GetNearbyPlacesUseCase =
        GetNearbyPlacesUseCase(repository)

    @Provides
    fun provideGetRouteUseCase(
        repository: MapRepository
    ): GetRouteUseCase =
        GetRouteUseCase(repository)
}
