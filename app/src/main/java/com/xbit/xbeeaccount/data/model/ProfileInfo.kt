/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.model

/**
 * Data class that represents profile information of an user
 */
data class ProfileInfo(
    val familyName:String,
    val givenName: String,
    val profileId: String,
    val profileImage: String
)