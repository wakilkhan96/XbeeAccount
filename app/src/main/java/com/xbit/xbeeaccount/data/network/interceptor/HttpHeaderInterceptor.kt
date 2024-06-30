/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.network.interceptor

import com.xbit.xbeeaccount.data.network.annotation.TestAnnotation
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import retrofit2.Invocation

/**
 * OkHttp Interceptor for Retrofit for adding necessary headers to outgoing requests
 *
 * By adding this type of authentication interceptor to the Retrofit client's pipeline, it's possible
 * to authenticate the requests and responses that are sent and received.
 */
class HttpHeaderInterceptor: Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val authenticatedRequest = request.run {
            newBuilder().apply {
                getCustomAnnotation(TestAnnotation::class.java)?.let {
                    addHeader("TestHeaderKey", "TestHeaderValue")
                }
            }.build()
        }
        return chain.proceed(authenticatedRequest)
    }
}

fun <T : Annotation> Request.getCustomAnnotation(annotationClass: Class<T>): T? {
    return this.tag(Invocation::class.java)?.method()?.getAnnotation(annotationClass)
}

/*
Debug info:
    On test -> [ fun <T : Annotation> Request.getCustomAnnotation(annotationClass: Class<T>) ]

{
    @request:       retrofit current request retrieved from chain by chain.request()
    @tag:           request tag of a retrofit request
    @method:        rest api method which is being performed/executed by retrofit
    @annotation:    result received by calling "getAnnotation(annotationClass)"
}

    @request:    Request{
                    method=GET,
                    url=https://api.freeapi.app/api/v1/public/randomusers/68,
                    tags={class retrofit2.Invocation=com.xbit.xbeeaccount.data.network.RestApiService.getRandomProfileData() [68]}
                 }
    @tag:        com.xbit.xbeeaccount.data.network.RestApiService.getRandomProfileData() [68]
    @method:     public abstract java.lang.Object com.xbit.xbeeaccount.data.network.RestApiService.getRandomProfileData(int,kotlin.coroutines.Continuation)
    @annotation: @com.xbit.xbeeaccount.data.network.annotation.TestAnnotation()

*/