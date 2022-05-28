package com.cannan.cabinet

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/5/5
 *
 */
class TestFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val v = inflater.inflate(R.layout.activity_main3,container,false)
        run()
        return v
    }

    fun run(){
        Pool.instance.schedule(this,10000){
            LogUtil.e("123123")
        }
    }
}