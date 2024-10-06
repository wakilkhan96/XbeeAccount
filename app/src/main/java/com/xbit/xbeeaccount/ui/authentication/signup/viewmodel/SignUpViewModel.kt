/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.authentication.signup.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.xbit.xbeeaccount.utils.Event
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * SignUp View Model
 */
@HiltViewModel
class SignUpViewModel @Inject constructor(
): ViewModel() {
    private var _isLoadingLiveData: MutableLiveData<Event<Boolean?>> = MutableLiveData(Event(null))
    val isLoadingLiveData: LiveData<Event<Boolean?>> = _isLoadingLiveData
}