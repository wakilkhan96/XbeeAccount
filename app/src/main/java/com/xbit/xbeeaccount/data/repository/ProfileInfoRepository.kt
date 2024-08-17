/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository

import com.xbit.xbeeaccount.data.ProcessedResponse
import com.xbit.xbeeaccount.data.model.ProfileInfo
import com.xbit.xbeeaccount.data.repository.local.ProfileInfoLocalDataSource
import com.xbit.xbeeaccount.data.repository.remote.ProfileInfoRemoteDataSource
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import javax.inject.Inject

const val TAG = "ProfileInfoRepository"

/**
 * ProfileInfoRepository is responsible for providing profile information
 */
class ProfileInfoRepository @Inject constructor(
    private val profileInfoLocalDataSource: ProfileInfoLocalDataSource,
    private val profileInfoRemoteDataSource: ProfileInfoRemoteDataSource
) {

    /**
     * Get Profile Information from Local storage or remote server
     */
    suspend fun getProfileInformation(
        isNeedToFetchFromServer: Boolean
    ): ProcessedResponse<ProfileInfo?> {
        XbeeAccountLog.i(TAG, "getProfileInformation")

        if (isNeedToFetchFromServer) {
            return getProfileInfoFromRemoteDataSource()
        }

        return when (val response = getProfileInfoFromLocalDataSource()) {
            is ProcessedResponse.Success -> {
                XbeeAccountLog.i(TAG, "Found ProfileInfo in DB")
                response
            }

            else -> {
                XbeeAccountLog.i(TAG, "Couldn't get ProfileInfo in DB, trying to fetch from server")
                getProfileInfoFromRemoteDataSource()
            }
        }
    }

    /**
     * Provides profile info from local storage
     */
    private suspend fun getProfileInfoFromLocalDataSource(): ProcessedResponse<ProfileInfo?> {
        XbeeAccountLog.i(TAG, "getProfileInfoFromLocalDataSource")

        return profileInfoLocalDataSource.getProfileInfoFromDB()
    }

    /**
     * Provides profile info from remote server
     */
    private suspend fun getProfileInfoFromRemoteDataSource(): ProcessedResponse<ProfileInfo?> {
        XbeeAccountLog.i(TAG, "getProfileInfoFromRemoteDataSource")

        return profileInfoRemoteDataSource.getProfileInfoFromServer()
    }
}