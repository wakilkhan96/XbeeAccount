/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository.remote

import com.xbit.xbeeaccount.data.ProfileInfo
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import kotlinx.coroutines.delay

const val TAG = "ProfileInfoRemoteDataSource"

/**
 * ProfileInfoRemoteDataSource is responsible for fetching data and saving data from/to server
 */
class ProfileInfoRemoteDataSource {

    /**
     * Provides profile info by making server request
     */
    suspend fun getProfileInformation(): ProfileInfo {
        // TODO: need to delete intentional delay
        XbeeAccountLog.i(TAG, "getProfileInformation")
        delay(1000)
        return ProfileInfo("Md. Wakil", "khan", "wakil.khan96@gmail.com")
    }
}