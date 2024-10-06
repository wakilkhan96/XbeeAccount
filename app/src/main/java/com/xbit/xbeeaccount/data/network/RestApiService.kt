/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.network

import com.xbit.xbeeaccount.data.network.annotation.ConverterFormat
import com.xbit.xbeeaccount.data.network.annotation.ResponseFormat
import com.xbit.xbeeaccount.data.network.annotation.TestAnnotation
import com.xbit.xbeeaccount.data.network.responseVO.DevStaticApiProfileInfo
import com.xbit.xbeeaccount.data.network.responseVO.RandomProfileResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Url

/**
 * Rest Api interface for Retrofit
 * Retrofit creates implementation of the API endpoints defined by this interface.
 */
interface RestApiService {

    @TestAnnotation
    @ResponseFormat(ConverterFormat.JSON)
    @GET("api/v1/public/randomusers/{id}")
    suspend fun getRandomProfileData(@Path("id") userId: Int): Response<RandomProfileResponse>

    @TestAnnotation
    @ResponseFormat(ConverterFormat.JSON)
    @GET
    suspend fun getRandomProfileDataWithFullUrl(@Url fullUrl: String): Response<RandomProfileResponse>

    @TestAnnotation
    @ResponseFormat(ConverterFormat.JSON)
    @GET
    suspend fun getRandomProfileDataFromDevStaticApi(@Url fullUrl: String): Response<DevStaticApiProfileInfo>

}

/*
    Retrofit
    ( A type-safe HTTP client for Android> Retrofit )
    Retrofit is a REST Client for Android that makes relatively easy to retrieve structured data
    Ref. https://square.github.io/retrofit/

    > REQUEST METHOD
    Every method must have an HTTP annotation that provides the request method and relative URL.
    There are eight built-in annotations:
        ( HTTP, GET, POST, PUT, PATCH, DELETE, OPTIONS and HEAD )
    The relative URL of the resource is specified in the annotation.
    e.g.
        @GET("users/list")

    You can also specify query parameters in the URL.
    e.g.
        @GET("users/list?sort=desc")


    > URL MANIPULATION
    request URL can be updated dynamically using replacement blocks and parameters on the method.
    A replacement block is an alphanumeric string surrounded by { and }.
    A corresponding parameter must be annotated with '@Path' using the same string.
    e.g.
        @GET("group/{id}/users")
        Call<List<User>> groupList(@Path("id") int groupId);

    Query parameters can also be added.
    e.g.
        @GET("group/{id}/users")
        Call<List<User>> groupList(@Path("id") int groupId, @Query("sort") String sort);

    For complex query parameter combinations a Map can be used.
    e.g.
        @GET("group/{id}/users")
        Call<List<User>> groupList(@Path("id") int groupId, @QueryMap Map<String, String> options);


    > REQUEST BODY
    An object can be specified for use as an HTTP request body with the @Body annotation.
    e.g.
        @POST("users/new")
        Call<User> createUser(@Body User user);

*/