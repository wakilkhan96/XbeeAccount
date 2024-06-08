/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount.ui.setting.settingmain.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.xbit.xbeeaccount.data.ProfileInfo
import com.xbit.xbeeaccount.data.repository.ProfileInfoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * SettingMainViewModel responsible for holding state of SettingMainFragment
 */
@HiltViewModel
class SettingMainViewModel @Inject constructor(
    private val profileInfoRepository: ProfileInfoRepository
): ViewModel() {
    private var _profileInfoLiveData: MutableLiveData<ProfileInfo?> = MutableLiveData(null)
    val profileInfoLiveData: LiveData<ProfileInfo?> = _profileInfoLiveData

    fun getProfileData() {
        viewModelScope.launch {
            _profileInfoLiveData.value = profileInfoRepository.getProfileInfoFromRemoteDataSource()
        }
    }
}