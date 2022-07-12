package com.cannan.cabinet.main

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.tracking.TrackManager
import com.cannan.lib.threadpool.Pool
import kotlinx.android.synthetic.main.activity_test.*

class TestActivity : AppCompatActivity() {
    val te: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_test)
        connect.setOnClickListener {
            test()
        }
        login.setOnClickListener {

        }
    }




    fun insert() {
    }

    fun test() {
        Pool.instance.schedule(this) {
            TrackManager.addTrack(arrayOf("1", "2"))
        }
    }
}