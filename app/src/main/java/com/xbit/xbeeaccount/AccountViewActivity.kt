package com.xbit.xbeeaccount

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.xbit.xbeeaccount.databinding.AccountViewBinding

class AccountViewActivity : AppCompatActivity() {

    private lateinit var binding: AccountViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = AccountViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }

}