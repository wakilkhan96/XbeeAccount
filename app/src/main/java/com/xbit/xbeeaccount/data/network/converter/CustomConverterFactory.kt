/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data.network.converter

import com.tickaroo.tikxml.TikXml
import com.tickaroo.tikxml.retrofit.TikXmlConverterFactory
import com.xbit.xbeeaccount.data.network.annotation.ConverterFormat
import com.xbit.xbeeaccount.data.network.annotation.RequestFormat
import com.xbit.xbeeaccount.data.network.annotation.ResponseFormat
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Converter
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.lang.reflect.Type

/**
 * Custom Converter Factory class will be used with the retrofit implementation
 * overriding the RequestBodyConverter and ResponseBodyConverter methods
 */
class CustomConverterFactory: Converter.Factory() {

    private val jsonConverterFactory: Converter.Factory = GsonConverterFactory.create()
    private val xmlConverterFactory: Converter.Factory = TikXmlConverterFactory.create(
        TikXml.Builder()
            .exceptionOnUnreadXml(false)
            .writeDefaultXmlDeclaration(true)
            .build()
    )

    override fun responseBodyConverter(
        type: Type,
        annotations: Array<out Annotation>,
        retrofit: Retrofit
    ): Converter<ResponseBody, *>? {
        annotations.forEach { annotation ->
            if (annotation is ResponseFormat) {
                return when (annotation.value) {
                    ConverterFormat.JSON -> {
                        jsonConverterFactory.responseBodyConverter(
                            type,
                            annotations,
                            retrofit
                        )
                    }
                    ConverterFormat.XML -> {
                        xmlConverterFactory.responseBodyConverter(
                            type,
                            annotations,
                            retrofit
                        )
                    }
                }
            }
        }
        return null
    }

    override fun requestBodyConverter(
        type: Type,
        parameterAnnotations: Array<out Annotation>,
        methodAnnotations: Array<out Annotation>,
        retrofit: Retrofit
    ): Converter<*, RequestBody>? {
        methodAnnotations.forEach { annotation ->
            if (annotation is RequestFormat) {
                return when (annotation.value) {
                    ConverterFormat.JSON -> {
                        jsonConverterFactory.requestBodyConverter(
                            type,
                            parameterAnnotations,
                            methodAnnotations,
                            retrofit
                        )
                    }
                    ConverterFormat.XML -> {
                        xmlConverterFactory.requestBodyConverter(
                            type,
                            parameterAnnotations,
                            methodAnnotations,
                            retrofit
                        )
                    }
                }
            }
        }
        return null
    }
}

/*
    > TikXml.Builder()
    Ref. https://medium.com/@sameerzinzuwadia/android-kotlin-xml-parsing-with-retrofit-6879401d7901
    exceptionOnUnreadXml() - do or not show error when there is no XML mapping found in the mapping
        data class
    writeDefaultXmlDeclaration() - Should the default xml declaration be written at the beginning of
        the xml document

    > Retrofit Multi-Converter | Dynamic request and response format
    Ref. https://medium.com/@juan.arciniegas13/android-retrofit2-multi-converter-request-and-response-format-fdd2c7833abe
    A scenario sending a request body on JSON and getting and XML response or vice versa, building a
    dynamic Converter Factory with a different request and response format is handy here.

*/
