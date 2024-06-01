/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.welcome

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.xbit.xbeeaccount.databinding.WelcomeScreenBinding
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog

private const val TAG = "SettingMainFragment"

class WelcomeFragment: Fragment() {
    private var _binding: WelcomeScreenBinding? = null

    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        XbeeAccountLog.i(TAG, "onCreate")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        XbeeAccountLog.i(TAG, "onCreateView")

        _binding = WelcomeScreenBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        XbeeAccountLog.i(TAG, "onViewCreated")

        //  binding.buttonFirst.setOnClickListener {
        //      findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        //  }
    }

    override fun onDestroyView() {
        super.onDestroyView()

        XbeeAccountLog.i(TAG, "onDestroyView")
        _binding = null
    }
}