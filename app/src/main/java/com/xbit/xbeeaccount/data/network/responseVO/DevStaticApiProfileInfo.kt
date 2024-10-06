/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.network.responseVO

import com.google.gson.annotations.SerializedName

data class DevStaticApiProfileInfo(
    @SerializedName("familyName") val familyName: String,
    @SerializedName("givenName") val givenName: String,
    @SerializedName("profileId") val profileId: String,
    @SerializedName("profileImage") val profileImage: String
)