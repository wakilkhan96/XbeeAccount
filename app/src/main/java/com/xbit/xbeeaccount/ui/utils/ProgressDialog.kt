/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.utils

import android.app.Activity
import android.os.Bundle
import androidx.annotation.UiThread
import androidx.appcompat.app.AlertDialog
import com.xbit.xbeeaccount.R

class ProgressDialog(
    private val activity: Activity,
    private val isCancellable: Boolean = true,
    themeResId: Int = R.style.CustomAlertDialogTheme
) : AlertDialog(activity, themeResId) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.progress_dialog)
        setCanceledOnTouchOutside(false)
        setCancelable(isCancellable)
    }

    @UiThread
    fun showProgress() {
        if (!activity.isFinishing && !this.isShowing) {
            this.show()
        }
    }

    @UiThread
    fun hideProgress() {
        if (!activity.isFinishing && !activity.isDestroyed && this.isShowing) {
            this.dismiss()
        }
    }
}


/*
    @UiThread Annotation:
    This annotation is used to indicate that a method or constructor should only be called on the UI
    thread. It's not required for creating UI components, but it serves as a reminder or a check to
    ensure you're manipulating UI elements on the main thread.
*/