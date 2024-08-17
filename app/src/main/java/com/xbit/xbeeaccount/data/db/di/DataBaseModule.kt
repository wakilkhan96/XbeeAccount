/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.db.di

import android.content.Context
import androidx.room.Room
import com.xbit.xbeeaccount.data.db.AppDatabase
import com.xbit.xbeeaccount.data.db.DatabaseConfig.APP_DATABASE_NAME
import com.xbit.xbeeaccount.data.db.dao.ProfileInfoDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {

    @Singleton
    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            APP_DATABASE_NAME
        ).build()
    }

    @Singleton
    @Provides
    fun providesProfileInfoDao(db: AppDatabase): ProfileInfoDao {
        return db.profileInfoDao()
    }
}