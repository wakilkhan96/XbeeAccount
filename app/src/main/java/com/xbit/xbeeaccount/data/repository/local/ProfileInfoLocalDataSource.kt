/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.repository.local

import com.xbit.xbeeaccount.data.ProcessedResponse
import com.xbit.xbeeaccount.data.model.ProfileInfo
import com.xbit.xbeeaccount.data.db.dao.ProfileInfoDao
import com.xbit.xbeeaccount.data.db.entity.ProfileInfoEntity
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import javax.inject.Inject

const val TAG = "ProfileInfoLocalDataSource"

/**
 * ProfileInfoLocalDataSource is responsible for retrieving/storing data from/to db
 */
class ProfileInfoLocalDataSource @Inject constructor(
    private val profileInfoDao: ProfileInfoDao,
) {

    /**
     * Provides profile info by performing Database query
     */
    suspend fun getProfileInfoFromDB(): ProcessedResponse<ProfileInfo?> {
        XbeeAccountLog.i(TAG, "getProfileInfoFromDB")

        val queryResponse = profileInfoDao.getProfileInfo()
        return if (queryResponse != null) {
            ProcessedResponse.Success(
                convertToProfileInfoResponse(queryResponse)
            )
        } else {
            ProcessedResponse.Failed("No data found in DB")
        }
    }

    private fun convertToProfileInfoResponse(
        profileInfoEntity: ProfileInfoEntity?
    ): ProfileInfo? {
        XbeeAccountLog.i(TAG, "convertToProfileInfoResponse")

        return when {
            profileInfoEntity != null -> {
                profileInfoEntity.run {
                    ProfileInfo(familyName, givenName, loginId, profileImage)
                }
            }
            else -> {
                null
            }
        }
    }

    /**
     * Stores profile info into Database
     */
    suspend fun saveProfileInfoToDB(profileInfo: ProfileInfo) {
        XbeeAccountLog.i(TAG, "saveProfileInfoToDB")

        profileInfo.run {
            profileInfoDao.insertProfileInfo(
                ProfileInfoEntity(0, profileId, familyName, givenName, profileImage)
            )
        }
    }
}