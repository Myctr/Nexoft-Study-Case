package com.example.nexoftstudycase.di

import com.example.nexoftstudycase.repository.ApiRepository
import com.example.nexoftstudycase.repository.ApiRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModules {
    @Binds
    @Singleton
    abstract fun bindApiRepository(impl: ApiRepositoryImpl): ApiRepository
}