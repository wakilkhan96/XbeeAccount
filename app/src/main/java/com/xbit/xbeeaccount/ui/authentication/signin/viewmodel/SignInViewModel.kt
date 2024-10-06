/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.authentication.signin.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xbit.xbeeaccount.data.ProcessedResponse
import com.xbit.xbeeaccount.data.model.ProfileInfo
import com.xbit.xbeeaccount.data.repository.ProfileInfoRepository
import com.xbit.xbeeaccount.utils.Event
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val profileInfoRepository: ProfileInfoRepository
): ViewModel() {

    private var _isLoadingLiveData: MutableLiveData<Event<Boolean?>> = MutableLiveData(Event(null))
    val isLoadingLiveData: LiveData<Event<Boolean?>> = _isLoadingLiveData

    private var _signInInfoLiveData: MutableLiveData<Event<ProfileInfo?>> = MutableLiveData(Event(null))
    val signInInfoLiveData: LiveData<Event<ProfileInfo?>> = _signInInfoLiveData

    fun requestSignIn() {
        viewModelScope.launch {
            _isLoadingLiveData.value = Event(true)

            val response = profileInfoRepository.getProfileInformation(false)
            when (response) {
                is ProcessedResponse.Success -> {
                    _signInInfoLiveData.value = Event(response.responseData)
                }
                else-> {
                    _signInInfoLiveData.value = Event(ProfileInfo(
                        null.toString(),
                        null.toString(),
                        null.toString(),
                        null.toString()
                    ))
                }
            }

            _isLoadingLiveData.value = Event(false)
        }
    }
}