/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.xbit.xbeeaccount.data.db.DatabaseConfig.USER_PROFILE_INFO_TABLE

/**
 * ProfileInfoEntity represents stored profile information of an user inside DB
 */
@Entity(tableName = USER_PROFILE_INFO_TABLE)
data class ProfileInfoEntity(
    @PrimaryKey @ColumnInfo(name = "user_profile_id") val profileId: Int = 0,
    @ColumnInfo(name = "loginId") val loginId: String,
    @ColumnInfo(name = "user_family_name") val familyName: String,
    @ColumnInfo(name = "user_given_name") val givenName: String,
    @ColumnInfo(name = "user_profile_url") val profileImage: String
)