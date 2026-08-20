package com.bupt.androidallstar.ui.activity

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bupt.androidallstar.R
import com.bupt.androidallstar.databinding.ActivityAuthorizeSuccessBinding

class AuthorizeSuccessActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAuthorizeSuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthorizeSuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)
        bindDeviceInfo()
        binding.btnDone.setOnClickListener { finish() }
    }

    private fun bindDeviceInfo() {
        val deviceName = intent.getStringExtra(EXTRA_DEVICE_NAME)
            ?.takeIf { it.isNotBlank() }
            ?: Build.MODEL
        val osLabel = intent.getStringExtra(EXTRA_OS_LABEL)
            ?.takeIf { it.isNotBlank() }
            ?: getString(R.string.authorize_success_os_android, Build.VERSION.RELEASE)
        val appName = getString(R.string.authorize_success_app_name)

        binding.txtDeviceName.text = deviceName
        binding.txtDeviceDetails.text =
            getString(R.string.authorize_success_device_details, osLabel, appName)
    }

    companion object {
        const val EXTRA_DEVICE_NAME = "extra_device_name"
        const val EXTRA_OS_LABEL = "extra_os_label"

        fun newIntent(
            context: Context,
            deviceName: String? = null,
            osLabel: String? = null
        ): Intent {
            return Intent(context, AuthorizeSuccessActivity::class.java).apply {
                deviceName?.let { putExtra(EXTRA_DEVICE_NAME, it) }
                osLabel?.let { putExtra(EXTRA_OS_LABEL, it) }
            }
        }
    }
}
