/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.xbit.xbeeaccount.data.db.DatabaseConfig.USER_PROFILE_INFO_TABLE
import com.xbit.xbeeaccount.data.db.entity.ProfileInfoEntity

@Dao
interface ProfileInfoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfileInfo(profileInfoEntity: ProfileInfoEntity)

    @Query("SELECT * FROM $USER_PROFILE_INFO_TABLE")
    suspend fun getProfileInfo(): ProfileInfoEntity?
}