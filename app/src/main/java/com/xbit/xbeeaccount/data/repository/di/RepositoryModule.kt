/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository.di

import com.xbit.xbeeaccount.data.db.dao.ProfileInfoDao
import com.xbit.xbeeaccount.data.network.RestApiService
import com.xbit.xbeeaccount.data.network.SafeApiUtil
import com.xbit.xbeeaccount.data.repository.remote.ProfileInfoRemoteDataSource
import com.xbit.xbeeaccount.data.repository.ProfileInfoRepository
import com.xbit.xbeeaccount.data.repository.local.ProfileInfoLocalDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for ProfileInfoRepository
 */
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideProfileInfoLocalDataSource(
        profileInfoDao: ProfileInfoDao
    ): ProfileInfoLocalDataSource {
        return ProfileInfoLocalDataSource(profileInfoDao)
    }

    @Singleton
    @Provides
    fun provideProfileInfoRemoteDataSource(
        safeApiUtil: SafeApiUtil,
        restApiService: RestApiService,
        profileInfoLocalDataSource: ProfileInfoLocalDataSource
    ): ProfileInfoRemoteDataSource {
        return ProfileInfoRemoteDataSource(safeApiUtil, restApiService, profileInfoLocalDataSource)
    }

    @Singleton
    @Provides
    fun provideProfileInfoRepository(
        profileInfoLocalDataSource: ProfileInfoLocalDataSource,
        profileInfoRemoteDataSource: ProfileInfoRemoteDataSource
    ): ProfileInfoRepository {
        return ProfileInfoRepository(profileInfoLocalDataSource, profileInfoRemoteDataSource)
    }
}