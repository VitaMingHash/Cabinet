package com.cannan.cabinet.event

import android.util.Log

object AppLOG {

    val TAG = "sysm"
    fun printMessage(message: String) {
        Log.d(TAG, "<>>>" + message)
    }

}