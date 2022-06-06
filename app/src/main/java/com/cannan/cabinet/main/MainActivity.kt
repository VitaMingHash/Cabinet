package com.cannan.cabinet.main

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.util.Log
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.cannan.cabinet.R
import com.cannan.cabinet.add.bean.RemoveBean
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.login.fragment.MainFragment
import com.cannan.cabinet.pool
import com.cannan.cabinet.poolMain
import com.cannan.cabinet.system.fragment.SystemManagerFragment
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.TimeUtil
import com.wbliot.smart.SmartControlEntrance
import com.wbliot.smart.bean.SmartSendInfo
import com.wbliot.smart.callback.SmartDeviceControlListener
import com.wbliot.smart.callback.SmartDeviceInfoListener
import kotlinx.android.synthetic.main.activity_main.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode


/**
 * @author Ming
 * 4/28/22
 */
class MainActivity : BaseActivity() {
    var timeChangeReceiver = TimeChangeReceiver()
    lateinit var time: TextView
    var cabinetList = mutableListOf<String>()
    lateinit var gridListener: (ArrayList<Boolean>) -> Unit?
    lateinit var drawerListener: (ArrayList<Boolean>) -> Unit?

    companion object {
        var personCode = "001"
        var personName = "zhangsan"
    }


    override fun getLayoutId(): Int {
        return R.layout.activity_main
    }

    override fun initView() {
        time = findViewById(R.id.time)
        system.setOnClickListener {
            showFragment(SystemManagerFragment())
//            AlertUtil.Builder(this)
//                    .setTitle("标题")
//                    .setContent("内容内容内容")
//                    .setLeft("左侧")
//                    .setRight("右侧")
//                    .setLeftClickListener {
//                        LogUtil.e("左侧")
//                    }
//                    .setRightClickListener {
//                        LogUtil.e("右侧")
//                    }
//                    .build()
//                    .show()
        }
    }

    override fun initData() {
        EventBus.getDefault().register(this)
        var intentFilter = IntentFilter()
        intentFilter.addAction(Intent.ACTION_TIME_TICK)
        registerReceiver(timeChangeReceiver, intentFilter)

        /**
         * 耗时操作
         */
        splash_ll.visibility = View.GONE
        main_ll.visibility = View.VISIBLE
        showFragment(MainFragment())
        time.text = TimeUtil.getMainTime()

        SmartControlEntrance.getInstance().init(SmartControlEntrance.CONNECTION_TCP_IP, 9000, null)
        SmartControlEntrance.getInstance().addSmartDeviceInfoListener(mSmartDeviceInfoListener)
        SmartControlEntrance.getInstance().connect()
        SmartControlEntrance.getInstance().addSmartDeviceControlListener(mSmartDeviceControlListener)

        pool(3000) {
            light()
        }

    }


    fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().addToBackStack(null).add(R.id.main_fl, fragment).commit()
        if (fragment is MainFragment) {
            showMainBg()
        } else {
            showContentBg()
        }
    }

    fun removeFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().addToBackStack(null).remove(fragment).commit()
    }

    fun back() {
        supportFragmentManager.popBackStack()
    }

    fun showMainBg() {
        home_ll.background = ContextCompat.getDrawable(this, R.mipmap.mainbg)
    }

    fun showContentBg() {
        home_ll.setBackgroundColor(ContextCompat.getColor(this, R.color.color_E9EEF9))
    }

    override fun onDestroy() {
        super.onDestroy()
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        unregisterReceiver(timeChangeReceiver)
    }

    inner class TimeChangeReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            when (intent?.action) {
                Intent.ACTION_TIME_TICK -> {
                    time.text = TimeUtil.getMainTime()
                }
            }
        }
    }

    fun loginSuccess() {
        login_success_ll1.visibility = View.VISIBLE
        login_success_ll2.visibility = View.VISIBLE
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun Event(fragment: BaseFragment) {
        showFragment(fragment)
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun Event2(removeBean: RemoveBean) {
        onBackPressed()
    }

    private val mSmartDeviceInfoListener = object : SmartDeviceInfoListener {
        override fun onRegistered(deviceId: String, deviceVersionNumber: String?, deviceRemoteAddress: String?) {
            if (!cabinetList.contains(deviceId)) {
                cabinetList.add(deviceId)
            }
        }

        override fun onHeartbeat(deviceId: String?) {

        }

        override fun onRemoved(deviceId: String?) {

        }

        override fun onVersionInformation(deviceId: String?, softwareVersion: String?, hardwareVersion: String?) {
        }

        override fun onSetDeviceId(deviceId: String?, success: Boolean) {

        }

        override fun onDeviceRestart(deviceId: String?, success: Boolean) {

        }

        override fun onDeviceTest(deviceId: String?, success: Boolean) {

        }

        override fun onTimeSynchronization(deviceId: String?, success: Boolean) {

        }
    }


    private val mSmartDeviceControlListener = object : SmartDeviceControlListener {
        override fun onLockControl(deviceId: String?, success: Boolean) {

        }

        override fun onGetLockState(deviceId: String?, lockStateList: ArrayList<Boolean>) {
            if (::drawerListener.isInitialized) {
                drawerListener.invoke(lockStateList)
            }
        }

        override fun onGetStoreState(deviceId: String?, boxNumber: Int, storeStateList: ArrayList<Boolean>) {
            if (::gridListener.isInitialized) {
                gridListener.invoke(storeStateList)
            }
        }

        override fun onLightControl(deviceId: String?, success: Boolean) {

        }

        override fun onGetWeightValue(deviceId: String?, weight: Float) {

        }

        override fun onSetPeelWeight(deviceId: String?, success: Boolean) {

        }

        override fun onGetRecycleCount(deviceId: String?, count: Int) {

        }

        override fun onSetTemperatureHumidity(deviceId: String?, success: Boolean) {

        }

        override fun onGetTemperatureHumidity(deviceId: String?, temperature: Float, humidity: Float) {

        }

        override fun onWarningLight(deviceId: String?, success: Boolean) {


        }

        override fun onWarningControl(deviceId: String?, message: Int) {

        }
    }

    fun openDrawer(position: Int) {
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(SmartSendInfo.Builder().lockControl(cabinetList[0], 1, 0).build())
        }
    }

    fun getGridStatus(gridListener: (ArrayList<Boolean>) -> Unit) {
        this.gridListener = gridListener
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(SmartSendInfo.Builder().getStoreState(cabinetList[0], 1).build())
        }
    }

    fun getDrawerStatus(drawerListener: (ArrayList<Boolean>) -> Unit) {
        this.drawerListener = drawerListener
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(SmartSendInfo.Builder().getLockState(cabinetList[0]).build())
        }
    }

    fun light() {
        if (cabinetList.size > 0) {
            val lightState = arrayListOf<Int>()
            for (index in 0..63) {
                lightState.add(0x01)
            }
            SmartControlEntrance.getInstance().sendMessage(
                    SmartSendInfo.Builder().multipleLightControl(
                            cabinetList[0],
                            1,
                            lightState
                    ).build()
            )
        }
    }
}