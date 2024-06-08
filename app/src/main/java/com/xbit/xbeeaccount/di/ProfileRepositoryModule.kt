/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.di

import com.xbit.xbeeaccount.data.remote.ProfileInfoRemoteDataSource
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
object ProfileRepositoryModule {

    @Provides
    fun provideProfileInfoRemoteDataSource(): ProfileInfoRemoteDataSource {
        return ProfileInfoRemoteDataSource()
    }

    @Provides
    fun provideProfileInfoRepository(
        profileInfoRemoteDataSource: ProfileInfoRemoteDataSource
    ): ProfileInfoRepository {
        return ProfileInfoRepository(profileInfoRemoteDataSource)
    }
}