/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.setting.settingmain.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xbit.xbeeaccount.data.ProcessedResponse
import com.xbit.xbeeaccount.data.model.ProfileInfo
import com.xbit.xbeeaccount.data.network.NetworkResponse
import com.xbit.xbeeaccount.data.repository.ProfileInfoRepository
import com.xbit.xbeeaccount.utils.Event
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

const val TAG = "SettingMainViewModel"

/**
 * SettingMainViewModel responsible for holding state of SettingMainFragment
 */
@HiltViewModel
class SettingMainViewModel @Inject constructor(
    private val profileInfoRepository: ProfileInfoRepository
): ViewModel() {

    private var _isLoadingLiveData: MutableLiveData<Event<Boolean?>> = MutableLiveData(Event(null))
    val isLoadingLiveData: LiveData<Event<Boolean?>> = _isLoadingLiveData

    private var _networkErrorStateLiveData: MutableLiveData<Event<Boolean?>> = MutableLiveData(Event(null))
    val networkErrorStateLiveData: LiveData<Event<Boolean?>> = _networkErrorStateLiveData

    private var _profileInfoLiveData: MutableLiveData<ProfileInfo?> = MutableLiveData(null)
    val profileInfoLiveData: LiveData<ProfileInfo?> = _profileInfoLiveData

    /**
     * Responsible for getting Profile info
     */
    fun getProfileData(isNeedToFetchFromServer: Boolean = false) {
        XbeeAccountLog.i(TAG, "getProfileData")

        viewModelScope.launch {
            _isLoadingLiveData.value = Event(true)

            val response = profileInfoRepository.getProfileInformation(isNeedToFetchFromServer)
            when (response) {
                is ProcessedResponse.Success -> {
                    _profileInfoLiveData.value = response.responseData
                }
                is ProcessedResponse.Failed -> {
                    val error = response.error
                    when (error) {
                        is NetworkResponse.NetworkError -> {
                            _networkErrorStateLiveData.value = Event(true)
                        }
                        is NetworkResponse.Error -> {
                            TODO()
                        }
                        is String -> {
                            TODO()
                        }
                    }
                }
            }
            _isLoadingLiveData.value = Event(false)
        }
    }
}