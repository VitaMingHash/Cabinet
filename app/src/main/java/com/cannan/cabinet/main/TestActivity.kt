package com.cannan.cabinet.main

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.cannan.cabinet.R
import com.cannan.cabinet.camera.CameraManager
import kotlinx.android.synthetic.main.activity_test.*

class TestActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_test)

        login.setOnClickListener {
            CameraManager().login(this)
        }
    }
}