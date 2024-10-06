/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository.remote

import com.xbit.xbeeaccount.data.ProcessedResponse
import com.xbit.xbeeaccount.data.model.ProfileInfo
import com.xbit.xbeeaccount.data.network.NetworkResponse
import com.xbit.xbeeaccount.data.network.RestApiService
import com.xbit.xbeeaccount.data.network.SafeApiUtil
import com.xbit.xbeeaccount.data.network.responseVO.DevStaticApiProfileInfo
import com.xbit.xbeeaccount.data.network.responseVO.RandomProfileResponse
import com.xbit.xbeeaccount.data.network.utils.UrlManager
import com.xbit.xbeeaccount.data.repository.local.ProfileInfoLocalDataSource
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
    private val profileInfoLocalDataSource: ProfileInfoLocalDataSource
) {

    /**
     * Provides profile info of an user through making server request
     */
    suspend fun getProfileInfoFromServer(): ProcessedResponse<ProfileInfo?> {
        XbeeAccountLog.i(TAG, "getProfileInfoFromServer")

        val networkResponse = safeApiUtil.performApiCall {
            // random profiles from api.freeapi.app
             restApiService.getRandomProfileDataWithFullUrl(
                UrlManager.getRandomProfileDataUrl(Random.nextInt(1, 100))
             )

            // static profile from github pages
            // restApiService.getRandomProfileDataFromDevStaticApi(
            //    UrlManager.getRandomProfileDataUrlForGithubDevStaticApi()
            // )
        }

        return when (networkResponse) {
            is NetworkResponse.Success -> {
                val randomProfileResponse = networkResponse.responseData.body()
                val profileInfo = convertToProfileInfo(randomProfileResponse)
                saveRandomProfileInfoToDatabase(profileInfo)
                ProcessedResponse.Success(profileInfo)
            }
            is NetworkResponse.Error -> {
                ProcessedResponse.Failed(NetworkResponse.Error())
            }
            is NetworkResponse.NetworkError -> {
                ProcessedResponse.Failed(NetworkResponse.NetworkError)
            }
        }
    }

    private fun convertToProfileInfo(
        randomProfileResponse: Any?
    ): ProfileInfo? {
        XbeeAccountLog.i(TAG, "convertToProfileInfo")

        return when(randomProfileResponse) {
            is RandomProfileResponse -> {
                randomProfileResponse.data.run {
                    ProfileInfo(name.first, name.last, email, picture.medium)
                }
            }
            is DevStaticApiProfileInfo -> {
                randomProfileResponse.run {
                    ProfileInfo(familyName, givenName, profileId, profileImage)
                }
            }
            else -> {
                null
            }
        }
    }

    private suspend fun saveRandomProfileInfoToDatabase(profileInfo: ProfileInfo?) {
        XbeeAccountLog.i(TAG, "saveRandomProfileInfoToDatabase")

        if (profileInfo != null) {
            profileInfoLocalDataSource.saveProfileInfoToDB(profileInfo)
        }
    }
}