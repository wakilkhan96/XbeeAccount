/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository.remote

import com.xbit.xbeeaccount.data.ProfileInfo
import com.xbit.xbeeaccount.data.network.RestApiService
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import javax.inject.Inject
import kotlin.random.Random

const val TAG = "ProfileInfoRemoteDataSource"

/**
 * ProfileInfoRemoteDataSource is responsible for fetching data and saving data from/to server
 */
class ProfileInfoRemoteDataSource @Inject constructor(
    private val restApiService: RestApiService
) {

    /**
     * Provides profile info by making server request
     */
    suspend fun getProfileInformation(): ProfileInfo {
        XbeeAccountLog.i(TAG, "getProfileInformation")
        val response = restApiService.getRandomProfileData(Random.nextInt(1, 100))

        return ProfileInfo(
            response.data.name.first,
            response.data.name.last,
            response.data.email,
            response.data.picture.medium,
        ).also {
            XbeeAccountLog.i(TAG, "getProfileInformation @Response $it")
        }
    }
}