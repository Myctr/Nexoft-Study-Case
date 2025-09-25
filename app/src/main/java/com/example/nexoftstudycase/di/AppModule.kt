package com.example.nexoftstudycase.di

import com.example.nexoftstudycase.BuildConfig
import com.example.nexoftstudycase.common.remote.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
object AppModule {
    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit
            .Builder()
            .baseUrl(BuildConfig.API_BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService = retrofit.create(ApiService::class.java)

    @Provides
    @Singleton
    internal fun provideClient(apiInterceptor: ApiInterceptor): OkHttpClient =
        OkHttpClient
            .Builder()
            .addInterceptor(apiInterceptor)
            .build()

    @Provides
    @Singleton
    internal fun provideInterceptor(
    ): ApiInterceptor = ApiInterceptor()
}