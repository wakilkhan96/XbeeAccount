/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.network.utils

object UrlManager {

    /**
     * Returns url for retrieving random profile info
     */
    fun getRandomProfileDataUrl(profileId: Int): String {
        return "https://api.freeapi.app/api/v1/public/randomusers/$profileId"
    }

    fun getRandomProfileDataUrlForGithubDevStaticApi(): String {
        return "https://wakilkhan96.github.io/dev-static-api/api/profileinfo.json"
    }
}