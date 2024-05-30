/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.setting.settingmain

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.xbit.xbeeaccount.databinding.SettingMainBinding
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog

private const val TAG = "SettingMainFragment"

/**
 * Settings main screen for Xbee Account
 */
class SettingMainFragment : Fragment() {

    private var binding: SettingMainBinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        XbeeAccountLog.i(TAG, "onCreate")
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        XbeeAccountLog.i(TAG, "onCreateView")
        binding = SettingMainBinding.inflate(inflater, container, false)
        return binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        XbeeAccountLog.i(TAG, "onViewCreated")
        binding?.run {
            profileInfo?.run {
                setTitleText("Profile Info")
                setSubtitleText("Edit personal information")
                setOnClickAction {
                    Toast.makeText(context, "clicked profile  info", Toast.LENGTH_SHORT).show()
                }
            }
            securityAndPrivacy?.run {
                setTitleText("Security And Privacy")
                hideSubtitleField()
                setOnClickAction {
                    Toast.makeText(context, "clicked security and privacy", Toast.LENGTH_SHORT).show()
                }
            }
        }

        super.onViewCreated(view, savedInstanceState)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}