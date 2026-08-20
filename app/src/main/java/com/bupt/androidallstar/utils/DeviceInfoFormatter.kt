package com.bupt.androidallstar.utils

object DeviceInfoFormatter {
    fun androidOsLabel(release: String): String = "Android $release"

    fun deviceDetails(osLabel: String, appName: String): String = "$osLabel · $appName"
}
