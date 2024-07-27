/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository.di

import com.xbit.xbeeaccount.data.network.RestApiService
import com.xbit.xbeeaccount.data.network.SafeApiUtil
import com.xbit.xbeeaccount.data.repository.remote.ProfileInfoRemoteDataSource
import com.xbit.xbeeaccount.data.repository.ProfileInfoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/**
 * Hilt module for ProfileInfoRepository
 */
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    fun provideProfileInfoRemoteDataSource(
        safeApiUtil: SafeApiUtil,
        restApiService: RestApiService
    ): ProfileInfoRemoteDataSource {
        return ProfileInfoRemoteDataSource(safeApiUtil, restApiService)
    }

    @Provides
    fun provideProfileInfoRepository(
        profileInfoRemoteDataSource: ProfileInfoRemoteDataSource
    ): ProfileInfoRepository {
        return ProfileInfoRepository(profileInfoRemoteDataSource)
    }
}