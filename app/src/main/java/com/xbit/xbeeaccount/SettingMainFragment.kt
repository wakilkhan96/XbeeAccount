/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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
        super.onViewCreated(view, savedInstanceState)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}