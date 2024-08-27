/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.utils

/**
 * A wrapper for data that is exposed via a LiveData that represents an event.
 * It ensures that the content is handled only once.
 */
open class Event<out T>(private val content: T) {

    private var hasBeenHandled = false

    /**
     * Returns the content and prevents its use again.
     */
    fun getContentIfNotHandled(): T? {
        return if (hasBeenHandled) {
            null
        } else {
            hasBeenHandled = true
            content
        }
    }

    /**
     * Returns the content, even if it's already been handled.
     */
    fun peekContent(): T = content

    /**
     * Checks if the event has been handled.
     */
    fun hasBeenHandled(): Boolean = hasBeenHandled
}