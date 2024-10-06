/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.authentication.signin

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.text.style.UnderlineSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.xbit.xbeeaccount.R

import com.xbit.xbeeaccount.databinding.SignInBinding
import com.xbit.xbeeaccount.ui.authentication.signin.viewmodel.SignInViewModel
import com.xbit.xbeeaccount.ui.utils.ProgressDialog
import com.xbit.xbeeaccount.utils.ACTION_SIGN_IN
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import dagger.hilt.android.AndroidEntryPoint

private const val TAG = "SignInFragment"

/**
 * SignIn screen for Xbee Account
 */
@AndroidEntryPoint
class SignInFragment: Fragment() {

    // TODO( fix crashes due to configuration change from dark mode to light )

    private lateinit var binding: SignInBinding
    private val viewModel: SignInViewModel by viewModels()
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

        binding = SignInBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        XbeeAccountLog.i(TAG, "onViewCreated")

        // Get the activity and cast it to AppCompatActivity to access the supportActionBar
        (activity as? AppCompatActivity)?.supportActionBar?.apply {
            // Set the title or other properties
            title = "Sign in"
            setDisplayHomeAsUpEnabled(false) // If you need the Up button
        }

        initObservers()

        binding.run {
            signInButton.run {
                setOnClickListener {
                    Toast.makeText(context, "sign in button clicked", Toast.LENGTH_SHORT).show()
                    viewModel.requestSignIn()
                }
            }
            createAccountTextView.run {
                // Make TextView clickable
                movementMethod = LinkMovementMethod.getInstance()
                highlightColor = Color.TRANSPARENT // Optional: remove background highlight when clicked

                val clickableSpan = object : ClickableSpan() {
                    override fun onClick(widget: View) {
                        XbeeAccountLog.i(TAG, "createAccountTextView onClick")
                        findNavController().navigate(R.id.signInFragment_to_signUpFragment)
                    }
                }
                val foregroundColorSpan = ForegroundColorSpan(
                    requireContext().getColor(R.color.text_color_default)
                )
                text = SpannableString("Create account").apply {
                    // Set UnderlineSpan to underline the text
                    setSpan(UnderlineSpan(), 0, this.length, 0)
                    // Set ClickableSpan to handle the click
                    setSpan(clickableSpan, 0, this.length, 0)
                    // Retrieve the color based on the current theme
                    setSpan(foregroundColorSpan, 0, this.length, 0)
                }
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
            signInInfoLiveData.observe(viewLifecycleOwner) { event ->
                event.getContentIfNotHandled()?.let { profileInfo ->
                    profileInfo.let {
                        val isExternalSignInRequest = requireActivity().intent.action == ACTION_SIGN_IN
                        if (isExternalSignInRequest) {
                            // To prevent memory leak, hide progress bar before finishing activity
                            progressDialog?.hideProgress()
                            progressDialog = null

                            requireActivity().run {
                                setResult(
                                    RESULT_OK, Intent().putExtra("login_info", it.toString())
                                )
                                // Close the activity and return the result
                                finish()
                            }
                        }
                    }
                }
            }
        }
    }

}