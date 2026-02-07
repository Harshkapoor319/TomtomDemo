package com.tomtomdemo.di

import com.tomtomdemo.data.remote.api.TomTomRoutingApi
import com.tomtomdemo.data.remote.api.TomTomSearchApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val TOMTOM_BASE_URL = "https://api.tomtom.com/"
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()
    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(TOMTOM_BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    @Provides
    @Singleton
    fun provideTomTomSearchApi(retrofit: Retrofit): TomTomSearchApi =
        retrofit.create(TomTomSearchApi::class.java)
    @Provides
    @Singleton
    fun provideTomTomRoutingApi(retrofit: Retrofit): TomTomRoutingApi =
        retrofit.create(TomTomRoutingApi::class.java)
}
