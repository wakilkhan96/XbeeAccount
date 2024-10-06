/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.authentication.mfa

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.xbit.xbeeaccount.R
import com.xbit.xbeeaccount.databinding.TwoFactorAuthenticationBinding
import com.xbit.xbeeaccount.ui.authentication.mfa.viewmodel.TwoFactorAuthenticationViewModel
import com.xbit.xbeeaccount.ui.utils.ProgressDialog
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import dagger.hilt.android.AndroidEntryPoint

private const val TAG = "TwoFactorAuthenticationFragment"

/**
 * TwoFactorAuthentication screen
 */
@AndroidEntryPoint
class TwoFactorAuthenticationFragment: Fragment() {

    private lateinit var binding: TwoFactorAuthenticationBinding
    private val viewModel: TwoFactorAuthenticationViewModel by viewModels()
    private var progressDialog: ProgressDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        XbeeAccountLog.i(TAG, "onCreate")

        progressDialog = ProgressDialog(requireActivity(), false)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        XbeeAccountLog.i(TAG, "onCreateView")

        binding = TwoFactorAuthenticationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        XbeeAccountLog.i(TAG, "onViewCreated")

        // Get the activity and cast it to AppCompatActivity to access the supportActionBar
        (activity as? AppCompatActivity)?.supportActionBar?.apply {
            // Set the title or other properties
            title = "Two Factor Authentication"
            setDisplayHomeAsUpEnabled(false) // If you need the Up button
        }

        initObservers()

        binding.run {
            verifyButton.setOnClickListener {
                XbeeAccountLog.i(TAG, "verifyButton onClick")
                findNavController().navigate(R.id.twoFactorAuthenticationFragment_to_tncFragment)
            }
        }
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
            // add here
        }
    }

}