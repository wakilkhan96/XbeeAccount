/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.setting.settingmain

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import coil.load
import com.xbit.xbeeaccount.databinding.SettingMainBinding
import com.xbit.xbeeaccount.ui.setting.settingmain.viewmodel.SettingMainViewModel
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import dagger.hilt.android.AndroidEntryPoint

private const val TAG = "SettingMainFragment"

/**
 * Settings main screen for Xbee Account
 */
@AndroidEntryPoint
class SettingMainFragment : Fragment() {

    private var binding: SettingMainBinding? = null
    private val viewModel: SettingMainViewModel by viewModels()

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
        super.onViewCreated(view, savedInstanceState)
        XbeeAccountLog.i(TAG, "onViewCreated")

        // Get the activity and cast it to AppCompatActivity to access the supportActionBar
        (activity as? AppCompatActivity)?.supportActionBar?.apply {
            // Set the title or other properties
            title = "Xbee Account"
            setDisplayHomeAsUpEnabled(false) // If you need the Up button
        }

        initObservers()

        binding?.run {
            profilePictureContainer.run {
                setOnClickListener {
                    Toast.makeText(context, "profile image clicked", Toast.LENGTH_SHORT).show()
                    viewModel.getProfileData(isNeedToFetchFromServer = true)
                }
            }
            profileInfo.run {
                setTitleText("Profile Info")
                setSubtitleText("Edit personal information")
                setOnClickAction {
                    Toast.makeText(context, "clicked profile  info", Toast.LENGTH_SHORT).show()
                }
            }
            securityAndPrivacy.run {
                setTitleText("Security And Privacy")
                hideSubtitleField()
                setOnClickAction {
                    Toast.makeText(context, "clicked security and privacy", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }

        viewModel.getProfileData()
    }

    /**
     * Initialize observers
     *
     * @note
     * viewLifecycleOwner can't be accessed before the Fragmen/View is created,
     * cause getView() is null before onCreateView() or after onDestroyView() called
     */
    private fun initObservers() {
        viewModel.run {
            profileInfoLiveData.observe(viewLifecycleOwner) { profileInfo ->
                profileInfo?.let {
                    binding?.userFullName?.text = "${it.familyName} ${it.givenName}"
                    binding?.userEmail?.text = it.profileId
                    loadProfileImage(it.profileImage)
                }
            }
            networkErrorStateLiveData.observe(viewLifecycleOwner) { networkErrorState ->
                if (networkErrorState == true) {
                    Toast.makeText(
                        context,
                        "Network Error, Turn on WiFi/Mobile data",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun loadProfileImage(imageUrl: String) {
        binding?.profilePicture?.load(imageUrl)
    }

    override fun onResume() {
        super.onResume()
        XbeeAccountLog.i(TAG, "onResume")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}