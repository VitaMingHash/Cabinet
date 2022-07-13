package com.cannan.cabinet.main

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.cannan.cabinet.R
import com.cannan.lib.framework.mvc.BaseActivity
import com.cannan.lib.utils.FileUtil
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_test.*
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream


class TestActivity : BaseActivity() {

    override fun getLayoutId(): Int? {
        return R.layout.activity_test
    }

    override fun initView() {
        connect.setOnClickListener {
            remove()
        }
    }

    override fun initData() {

    }

    private fun remove() {
        var dataBaseFile1 = getDatabasePath("DY.db")
        var dataBaseFile2 = getDatabasePath("DY.db-shm")
        var dataBaseFile3 = getDatabasePath("DY.db-wal")
        var file1 = filesDir.path + "/DY.db"
        var file2 = filesDir.path + "/DY.db-shm"
        var file3 = filesDir.path + "/DY.db-wal"
        FileUtil().copyfile(dataBaseFile1, File(file1), true)
        FileUtil().copyfile(dataBaseFile2, File(file2), true)
        FileUtil().copyfile(dataBaseFile3, File(file3), true)
    }



}