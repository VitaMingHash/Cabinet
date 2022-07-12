package com.cannan.cabinet.main

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.tracking.TrackManager
import com.cannan.cabinet.utils.aop.monitor.Monitor
import com.cannan.cabinet.utils.aop.track.Track
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_test.*

class TestActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_test)
        connect.setOnClickListener {
            test()
        }
        login.setOnClickListener {
            TrackManager.addTrack("123", "123", arrayOf("1", "2"))
        }
    }

    @Track
    @Monitor
    fun test() {
        Pool.instance.schedule(this){
            Bs.instance.getTrackDao().getTrack()
        }
    }
}