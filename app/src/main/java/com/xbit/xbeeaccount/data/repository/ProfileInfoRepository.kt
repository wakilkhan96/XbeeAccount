/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository

import com.xbit.xbeeaccount.data.ProfileInfo
import com.xbit.xbeeaccount.data.repository.remote.ProfileInfoRemoteDataSource
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import javax.inject.Inject

const val TAG = "ProfileInfoRepository"

/**
 * ProfileInfoRepository is responsible for providing profile information
 */
class ProfileInfoRepository @Inject constructor(
    private val profileInfoRemoteDataSource: ProfileInfoRemoteDataSource
) {

    /**
     * Provides profile info from local storage
     */
    suspend fun getProfileInfoFromLocalDataSource(): ProfileInfo {
        // TODO: need to implement
        XbeeAccountLog.i(TAG, "getProfileInfoFromLocalDataSource")

        return ProfileInfo("", "", "", "")
    }

    /**
     * Provides profile info from remote server
     */
    suspend fun getProfileInfoFromRemoteDataSource(): ProfileInfo {
        // TODO: need to refactor
        XbeeAccountLog.i(TAG, "getProfileInfoFromRemoteDataSource")

        return profileInfoRemoteDataSource.getProfileInformation()
    }
}