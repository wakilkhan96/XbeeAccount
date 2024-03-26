/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.xbit.xbeeaccount.databinding.AccountViewBinding
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog

private const val TAG = "AccountViewActivity"
class AccountViewActivity : AppCompatActivity() {

    private lateinit var binding: AccountViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        XbeeAccountLog.i(TAG, "onCreate")

        binding = AccountViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }

}