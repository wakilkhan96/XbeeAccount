/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.utils

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.LayoutInflater
import android.widget.ProgressBar
import androidx.appcompat.app.AlertDialog
import com.xbit.xbeeaccount.R
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

class LoadingDialog(context: Context) : AlertDialog(context, R.style.CustomDialogTheme) {

    private val progressBar: ProgressBar

    init {
        // Inflate the custom layout for the loading dialog
        val inflater = LayoutInflater.from(context)
        val view = inflater.inflate(R.layout.loading_dialog, null)

        // Initialize the ProgressBar
        progressBar = view.findViewById(R.id.progress_bar)

        // Set the custom view to the dialog
        setView(view)

        // Set the background color
//        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        // Make the dialog non-cancelable
        setCancelable(true)
    }

    // Optional: Add any additional methods if needed
    fun showLoading() {
        if (!isShowing) {
            show()
        }
    }

    fun hideLoading() {
        if (isShowing) {
            dismiss()
        }
    }
}

//@Module
//@InstallIn(SingletonComponent::class)
//object LoadingDialogueModule {
//    @Singleton
//    @Provides
//    fun providesLoadingDialogue(@ApplicationContext context: Context): LoadingDialog {
//        return LoadingDialog(context)
//    }
//}