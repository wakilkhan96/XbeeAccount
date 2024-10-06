/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.setting.settingmain

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import coil.load
import com.xbit.xbeeaccount.R
import com.xbit.xbeeaccount.databinding.SettingMainBinding
import com.xbit.xbeeaccount.ui.setting.settingmain.viewmodel.SettingMainViewModel
import com.xbit.xbeeaccount.ui.utils.ProgressDialog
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
    private var progressDialog: ProgressDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        XbeeAccountLog.i(TAG, "onCreate")

        // Tell the fragment that it has options menu items
        setHasOptionsMenu(true)

        progressDialog = ProgressDialog(requireActivity(), false)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        XbeeAccountLog.i(TAG, "onCreateView")

        binding = SettingMainBinding.inflate(inflater, container, false)
        return binding?.root
    }

    @Deprecated("Deprecated in Java",
        ReplaceWith("inflater.inflate(R.menu.menu_main, menu)", "com.xbit.xbeeaccount.R")
    )
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        // Inflate the menu; this adds items to the action bar if it is present.
        inflater.inflate(R.menu.menu_main, menu)
    }

    @Deprecated("Deprecated in Java")
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                XbeeAccountLog.i(TAG, "onOptionsItemSelected - android.R.id.home")
                // Handle Up button click
                Toast.makeText(context, "clicked Up button", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
                true
            }
            R.id.action_settings -> {
                XbeeAccountLog.i(TAG, "onOptionsItemSelected - R.id.action_settings")
                // Handle action for 'Settings'
                Toast.makeText(context, "clicked settings", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_about -> {
                XbeeAccountLog.i(TAG, "onOptionsItemSelected - R.id.action_about")
                // Handle action for 'Settings'
                Toast.makeText(context, "clicked about", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.settingMainFragment_to_aboutFragment)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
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
     * viewLifecycleOwner can't be accessed before the Fragment/View is created,
     * cause getView() is null before onCreateView() or after onDestroyView() called
     */
    private fun initObservers() {
        viewModel.run {
            isLoadingLiveData.observe(viewLifecycleOwner) { event ->
                event.getContentIfNotHandled()?.let { isLoading ->
                    if (isLoading) {
                        progressDialog?.showProgress()
                    } else {
                        progressDialog?.hideProgress()
                    }
                }
            }
            profileInfoLiveData.observe(viewLifecycleOwner) { profileInfo ->
                profileInfo?.let {
                    binding?.userFullName?.text = "${it.familyName} ${it.givenName}"
                    binding?.userEmail?.text = it.profileId
                    loadProfileImage(it.profileImage)
                }
            }
            networkErrorStateLiveData.observe(viewLifecycleOwner) { event ->
                event.getContentIfNotHandled()?.let { isNetworkErrorState ->
                    if (isNetworkErrorState) {
                        Toast.makeText(
                            context,
                            "Network Error, Turn on WiFi/Mobile data",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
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