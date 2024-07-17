/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.network.di

import com.xbit.xbeeaccount.data.network.RestApiService
import com.xbit.xbeeaccount.data.network.converter.CustomConverterFactory
import com.xbit.xbeeaccount.data.network.interceptor.HttpHeaderInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RestApiModule {

    // NOTE: Free api base url, used as dummy url
    // @Url fullUrl will be used for API request
    private const val BASE_URL = "https://api.freeapi.app"

    @Provides
    @Singleton
    fun providesHeaderInterceptor(): HttpHeaderInterceptor {
        return HttpHeaderInterceptor()
    }

    @Provides
    @Singleton
    fun providesHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
    }

    @Singleton
    @Provides
    fun providesOkHttpClient(
        headerInterceptor: HttpHeaderInterceptor,
        loggingInterceptor: HttpLoggingInterceptor
    ): OkHttpClient {
        return OkHttpClient
            .Builder()
            .addInterceptor(headerInterceptor)
            .addInterceptor(loggingInterceptor)
            .build()
    }

    @Singleton
    @Provides
    fun providesRetrofit(okHttpClient: OkHttpClient): Retrofit {
        // Retrofit is a REST Client for Android, makes relatively easy to retrieve structured data
        // Ref. https://square.github.io/retrofit/
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(CustomConverterFactory())
            .client(okHttpClient)
            .build()
    }

    @Singleton
    @Provides
    fun providesRestApiService(retrofit: Retrofit): RestApiService {
        return retrofit.create(RestApiService::class.java)
    }
}

/*
    Ref.
    https://developer.android.com/training/dependency-injection/hilt-android
    https://medium.com/@juan.arciniegas13/android-retrofit2-multi-converter-request-and-response-format-fdd2c7833abe

    Note: At build time, Hilt generates Dagger components for Android classes. Then, Dagger walks
    through your code and performs the following steps:
        - Builds and validates dependency graphs, ensuring that there are no unsatisfied
          dependencies and no dependency cycles.
        - Generates the classes that it uses at runtime to create the actual objects and their
          dependencies.

    > @Module
    A Hilt module is a class that is annotated with @Module. Like a Dagger module, it informs Hilt
    how to provide instances of certain types. Unlike Dagger modules, you must annotate Hilt modules
    with @InstallIn to tell Hilt which Android class each module will be used or installed in.

    The purpose of a Module is to tell dagger how to instantiate an implementation of an interface
    or a class that you do not own.
    Like saying: "Hey Dagger, here's how you build that thing I want."


    > @InstallIn
    For each Android class in which you can perform field injection, there's an associated Hilt
    component that you can refer to in the @InstallIn annotation. Each Hilt component is responsible
    for injecting its bindings into the corresponding Android class.

    Hilt provides the following components:

        -- Hilt component --            -- Injector for --
        SingletonComponent	            Application
        ActivityRetainedComponent	    N/A
        ViewModelComponent	            ViewModel
        ActivityComponent	            Activity
        FragmentComponent	            Fragment
        ViewComponent	                View
        ViewWithFragmentComponent	    View annotated with @WithFragmentBindings
        ServiceComponent	            Service

    Let's say a hilt module annotated with -
        @InstallIn(ActivityComponent.class), This annotation means that all of the dependencies in
        that Module are available in all of the app's activities.

    Note: Hilt doesn't generate a component for broadcast receivers because Hilt injects broadcast
    receivers directly from SingletonComponent.


    > Retrofit
    Retrofit is a REST Client for Android, makes relatively easy to retrieve structured data
    Ref. https://square.github.io/retrofit/


    @Note:
    if Custom converter is used (.addConverterFactory(CustomConverterFactory())) then RestApiService
    class methods must be annotated with custom Response/Request annotations. if not declared then
    following error may occur
        e.g.
          Caused by: java.lang.IllegalArgumentException: Could not locate ResponseBody converter


    @Provides:
    The annotated function supplies the following information to Hilt:
        > The function return type tells Hilt what type the function provides instances of.
        > The function parameters tell Hilt the dependencies of the corresponding type.
        > The function body tells Hilt how to provide an instance of the corresponding type. Hilt
        executes the function body every time it needs to provide an instance of that type.
 */