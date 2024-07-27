/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository.remote

import com.xbit.xbeeaccount.data.ProcessedResponse
import com.xbit.xbeeaccount.data.ProfileInfo
import com.xbit.xbeeaccount.data.network.NetworkResponse
import com.xbit.xbeeaccount.data.network.RestApiService
import com.xbit.xbeeaccount.data.network.SafeApiUtil
import com.xbit.xbeeaccount.data.network.responseVO.RandomProfileResponse
import com.xbit.xbeeaccount.data.network.utils.UrlManager
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import javax.inject.Inject
import kotlin.random.Random

const val TAG = "ProfileInfoRemoteDataSource"

/**
 * ProfileInfoRemoteDataSource is responsible for fetching data and saving data from/to server
 */
class ProfileInfoRemoteDataSource @Inject constructor(
    private val safeApiUtil: SafeApiUtil,
    private val restApiService: RestApiService,
) {

    /**
     * Provides profile info by making server request
     */
    suspend fun getProfileInformation(): ProcessedResponse<ProfileInfo?> {
        XbeeAccountLog.i(TAG, "getProfileInformation")
        val networkResponse = safeApiUtil.performApiCall {
            restApiService.getRandomProfileDataWithFullUrl(
                UrlManager.getRandomProfileDataUrl(Random.nextInt(1, 100))
            )
        }

        return when (networkResponse) {
            is NetworkResponse.Success -> {
                val randomProfileResponse = networkResponse.responseData.body()
                ProcessedResponse.Success(
                    convertToProfileInfoResponse(randomProfileResponse)
                )
            }
            is NetworkResponse.Error -> {
                ProcessedResponse.Failed(NetworkResponse.Error())
            }
            is NetworkResponse.NetworkError -> {
                ProcessedResponse.Failed(NetworkResponse.NetworkError)
            }
        }
    }

    private fun convertToProfileInfoResponse(
        randomProfileResponse: RandomProfileResponse?
    ): ProfileInfo? {
        return when {
            randomProfileResponse != null -> {
                randomProfileResponse.data.run {
                    ProfileInfo(name.first, name.last, email, picture.medium)
                }
            }
            else -> {
                null
            }
        }
    }
}