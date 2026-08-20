package com.bupt.androidallstar

import com.bupt.androidallstar.utils.DeviceInfoFormatter
import org.junit.Assert.assertEquals
import org.junit.Test

class DeviceInfoFormatterTest {
    @Test
    fun androidOsLabel_includesRelease() {
        assertEquals("Android 14", DeviceInfoFormatter.androidOsLabel("14"))
    }

    @Test
    fun deviceDetails_matchesDesignFormat() {
        assertEquals(
            "iOS 18.0 · TenPayGo App",
            DeviceInfoFormatter.deviceDetails("iOS 18.0", "TenPayGo App")
        )
        assertEquals(
            "Android 14 · TenPayGo App",
            DeviceInfoFormatter.deviceDetails("Android 14", "TenPayGo App")
        )
    }
}
