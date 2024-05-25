/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.utils.view

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import com.xbit.xbeeaccount.databinding.CustomListItemBinding
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog

const val TAG = "CustomListItem"

/**
 * CustomListItem is custom menu view item having Title, Subtitle
 * Item can be enabled or disabled on demand
 */
class CustomListItem(
    context: Context, attrs: AttributeSet? = null
) : ConstraintLayout(context, attrs) {
    private var customListItemBinding: CustomListItemBinding

    init {
        XbeeAccountLog.i(TAG, "init CustomListItem")
        customListItemBinding =
            CustomListItemBinding.inflate(LayoutInflater.from(context), this, false)
        addView(customListItemBinding.root)
    }

    /**
     * Sets on click action on List Item
     */
    fun setOnClickAction(listener: View.OnClickListener) {
        XbeeAccountLog.i(TAG, "setOnClickAction")
        customListItemBinding.root.setOnClickListener(listener)
    }

    /**
     * Sets title text of List Item
     */
    fun setTitleText(titleText: String?) {
        XbeeAccountLog.i(TAG, "setTitleText")
        titleText?.let { text->
            customListItemBinding.titleTextView.text = text
        }
    }

    /**
     * Sets subtitle text of List Item
     */
    fun setSubtitleText(subTitleText: String?) {
        XbeeAccountLog.i(TAG, "setSubtitleText")
        subTitleText?.let { text->
            customListItemBinding.subtitleTextView.text = text
        }
    }

    /**
     * Hides subtitle field
     *
     * @note: title field will be centered vertically when subtitle is gone
     */
    fun hideSubtitleField() {
        XbeeAccountLog.i(TAG, "hideSubtitleField")
        customListItemBinding.subtitleTextView.visibility = View.GONE
    }
}

/*
    Android Custom View using ConstraintLayout with XML
    https://jordandixoncom.wordpress.com/2017/12/30/custom-views-with-constraint-layout-and-kotlin/
    https://developer.android.com/develop/ui/views/layout/custom-views/create-view
    https://github.com/hasancse91/android-custom-view
    https://medium.com/@akshaynighot73/creating-compound-views-in-android-b6a148fddb99

    *** https://stackoverflow.com/questions/60433269/how-to-use-view-binding-on-custom-views
*/