/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.data

sealed class ProcessedResponse<out T> {
    data class Success<out T>(val responseData: T) : ProcessedResponse<T>()
    data class Failed(val error: Any) : ProcessedResponse<Nothing>()
}
