/*
 * Copyright (c) 2024, Xbit
 */

package com.xbit.xbeeaccount

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import com.xbit.xbeeaccount.databinding.AccountViewBinding
import com.xbit.xbeeaccount.utils.ACTION_SIGN_IN
import com.xbit.xbeeaccount.utils.log.XbeeAccountLog
import dagger.hilt.android.AndroidEntryPoint

private const val TAG = "AccountViewActivity"

@AndroidEntryPoint
class AccountViewActivity : AppCompatActivity() {

    private lateinit var binding: AccountViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        XbeeAccountLog.i(TAG, "onCreate")

        binding = AccountViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set the Toolbar as the ActionBar
        val toolbar = binding.toolbar
        setSupportActionBar(toolbar) // This should be called in the Activity

        navigateToProperScreen()
    }


    /**
     * Dynamically change start destination of navigation graph
     *
     * Ref. https://developer.android.com/guide/navigation/navcontroller
     * Ref. https://developer.android.com/guide/navigation/use-graph/navigate
     * Ref. https://medium.com/@anoopg87/set-start-destination-for-navhostfragment-dynamically-b072a29bfe49
     */
    private fun navigateToProperScreen() {
        XbeeAccountLog.i(TAG, "navigateToProperScreen")

        val launchAction = intent.action
        XbeeAccountLog.i(TAG, "launchAction: $launchAction")
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment)
        if (navHostFragment is NavHostFragment) {
            val destination =
                if (launchAction == ACTION_SIGN_IN) R.id.signInFragment else R.id.settingMainFragment

            val navController = navHostFragment.navController
            val navGraph = navController.navInflater.inflate(R.navigation.nav_graph)
            navGraph.setStartDestination(destination)
            navController.graph = navGraph
        }

    }
}