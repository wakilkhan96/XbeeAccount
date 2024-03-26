/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.utils.log

import android.util.Log

private const val TAG = "XbeeAccountLog"

object XbeeAccountLog {

    fun d(tag: String, msg: String) {
        Log.d(TAG, getLogMessage(tag, msg))
    }

    fun e(tag: String, msg: String) {
        Log.e(TAG, getLogMessage(tag, msg))
    }
    fun i(tag: String, msg: String) {
        Log.i(TAG, getLogMessage(tag, msg))
    }

    fun v(tag: String, msg: String) {
        Log.v(TAG, getLogMessage(tag, msg))
    }

    fun w(tag: String, msg: String) {
        Log.w(TAG, getLogMessage(tag, msg))
    }

    private fun getLogMessage(tag: String, msg: String): String {
        return "[$tag] $msg"
    }
}