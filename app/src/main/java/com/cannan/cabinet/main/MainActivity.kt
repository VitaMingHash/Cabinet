package com.cannan.cabinet.main

import android.content.*
import android.os.Environment
import android.os.IBinder
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.cannan.cabinet.*
import com.cannan.cabinet.add.bean.RemoveBean
import com.cannan.cabinet.login.fragment.MainFragment
import com.cannan.cabinet.main.fragment.HomeFragment
import com.cannan.cabinet.main.presneter.MainVPresenter
import com.cannan.cabinet.main.view.MainAlert
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.room.bean.WarnBillBean
import com.cannan.cabinet.system.fragment.SystemManagerFragment
import com.cannan.cabinet.utils.aop.loading.LoadingType
import com.cannan.cabinet.utils.aop.loading.LoadingUtil
import com.cannan.cabinet.warning.HUM
import com.cannan.cabinet.warning.TEM
import com.cannan.cabinet.warning.WarningBean
import com.cannan.cabinet.warning.WarningService
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseFragment
import com.cannan.lib.framework.vp.BaseVPActivity
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.utils.TimeUtil
import com.wbliot.smart.SmartControlEntrance
import com.wbliot.smart.bean.SmartSendInfo
import com.wbliot.smart.callback.SmartDeviceControlListener
import com.wbliot.smart.callback.SmartDeviceInfoListener
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.activity_main.time
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import java.io.File
import java.text.DecimalFormat
import java.util.concurrent.ScheduledFuture


/**
 * @author Ming
 * 4/28/22
 */
class MainActivity : BaseVPActivity<MainVPresenter>() {
    var timeChangeReceiver = TimeChangeReceiver()
    var cabinetList = mutableListOf<String>()
    lateinit var gridListener: (ArrayList<Boolean>) -> Unit?
    lateinit var gridListenerDrawerCode: (Int, ArrayList<Boolean>) -> Unit?
    lateinit var drawerListener: (ArrayList<Boolean>) -> Unit?
    lateinit var cabinetListener: (ArrayList<Boolean>) -> Unit?
    lateinit var currentFragment: Fragment
    lateinit var onRecycler: () -> Unit
    var lightOpen = false


    var cabinetOpen = false
    var tem1 = 0f
    var hum1 = 0f
    var tem2 = 0f
    var hum2 = 0f
    var login = true
    var remove = false
    var temup = 0.0f
    var temdown = 0.0f
    var humup = 0.0f
    var humdown = 0.0f
    var putNum = 0
    var timeout = 200
    var taskTimeout = 200
    var temTaskStart = true
    var isSetTemHum = true
    lateinit var timeFuture: ScheduledFuture<*>

    companion object {
        var userCode = "001"
        var userName = "default"
        var userBean: UserBean? = null
    }


    override fun getLayoutId(): Int {
        return R.layout.activity_main
    }


    override fun initView() {
//        LoadingUtil.create(LoadingType.LOADING, this, "正在初始化").show()
        system.clickSingle {
            showFragment(SystemManagerFragment())
        }

        head_RL.clickSingle {
            MainAlert.showInner(this).show()
        }

        warning.clickSingle {
            var intent = Intent(this, WarnActivity::class.java)
            startActivity(intent)
        }
    }

    override fun initData() {
        p?.getFunctionTimeOut()
        EventBus.getDefault().register(this)
        var intentFilter = IntentFilter()
        intentFilter.addAction(Intent.ACTION_TIME_TICK)
        registerReceiver(timeChangeReceiver, intentFilter)

        /**
         * 耗时操作
         */
        splash_ll.visibility = View.GONE
        main_ll.visibility = View.VISIBLE
        login()
        time.text = TimeUtil.getMainTime()

        if (cabinetList.size == 0) {
            SmartControlEntrance.getInstance()
                .init(SmartControlEntrance.CONNECTION_TCP_IP, 9000, null)
            SmartControlEntrance.getInstance().addSmartDeviceInfoListener(mSmartDeviceInfoListener)
            SmartControlEntrance.getInstance().connect()
            SmartControlEntrance.getInstance()
                .addSmartDeviceControlListener(mSmartDeviceControlListener)
        }

//        LogData.fetchDocs()

        Bs.instance.getArgumentDao().getFactory().observe(this) {
            var factory = ""
            var tel = ""
            it.forEach {
                if (it.key == COMPANAY) {
                    factory = it.value
                }

                if (it.key == AFTER_SALE_CALL) {
                    tel = it.value
                }
            }
            main_content.text = "$factory 服务热线 $tel"
        }
    }

    /**
     * 登录
     */
    fun login() {
        showFragment(MainFragment {
            if (it != null) {
                userBean = it
                userCode = it!!.codeName
                userName = it!!.userName
            }
            var fragments = supportFragmentManager.fragments
            fragments.forEach {
                supportFragmentManager.beginTransaction().remove(it)
            }
            val appDir =
                File(getExternalFilesDir(Environment.DIRECTORY_PICTURES).toString() + "/" + userBean?.headImg)
            if (appDir.exists()) {
                Glide.with(this).load(appDir).into(head_img)
            }

            showFragment(HomeFragment())
            if (userBean?.role == 1) {
                system.visibility = View.VISIBLE
            } else {
                system.visibility = View.INVISIBLE
            }
        })
    }

    fun showFragment(fragment: Fragment) {
        currentFragment = fragment
//        supportFragmentManager.beginTransaction().addToBackStack(null).add(R.id.main_fl, fragment)
        supportFragmentManager.beginTransaction().addToBackStack(null).add(R.id.main_fl, fragment)
            .commit()
//        if (fragment is MainFragment) {
//            showMainBg()
//        } else {
        showContentBg()
//        }
    }

    fun showSystemIcon() {
        system.visibility = View.VISIBLE
    }

    fun hintSystemIcon() {
        system.visibility = View.INVISIBLE
    }

    fun removeFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().remove(fragment).commit()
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

    fun mainHint() {
        login_success_ll1.visibility = View.GONE
        login_success_ll2.visibility = View.GONE
        stopTime()
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun Event(fragment: BaseFragment) {
        showFragment(fragment)
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun Event2(removeBean: RemoveBean) {
        onBackPressed()
        if (removeBean.position != null) {
            closeDrawer(removeBean.position!!)
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun Event3(warningBean: WarningBean) {
        LogUtil.e("接收广播", warningBean)
        when (warningBean.type) {
            TEM.toString() -> {
                if (warningBean.s1!!.toFloat() != 0.0f && warningBean.s2!!.toFloat() != 0.0f) {
                    temup = warningBean.s1!!.toFloat()
                    temdown = warningBean.s2!!.toFloat()
                    getTem()
                }
            }

            HUM.toString() -> {
                if (warningBean.s1!!.toFloat() != 0.0f && warningBean.s2!!.toFloat() != 0.0f) {
                    humup = warningBean.s1!!.toFloat()
                    humdown = warningBean.s2!!.toFloat()
                    getTem()
                }
            }
        }
    }


    private val mSmartDeviceInfoListener = object : SmartDeviceInfoListener {

        /**
         * 设备注册 获取设备编号回复
         */
        override fun onRegistered(
            deviceId: String,
            deviceVersionNumber: String?,
            deviceRemoteAddress: String?
        ) {
            LogUtil.e("重新连接重新连接重新连接")
            cabinetList.clear()
            MainLooper.runOnUiThread {
                unonline.visibility = View.GONE
                online.visibility = View.VISIBLE
                LoadingUtil.dismiss()
            }
            if (!cabinetList.contains(deviceId)) {
                cabinetList.add(deviceId)
            }
            if (remove) {
                LoadingUtil.dismiss()
            }
            if (temTaskStart) {
                temTaskStart = false
                getAllTem()
            }
            if (isSetTemHum) {
                isSetTemHum = false
                setTemHum()
                initLightStatus()
            }
//            startCabinetDoorTask()

//            startWarningService()
        }

        /**
         * 心跳
         */
        override fun onHeartbeat(deviceId: String?) {

        }

        /**
         * 设备掉线
         */
        override fun onRemoved(deviceId: String?) {
            MainLooper.runOnUiThread {
                unonline.visibility = View.VISIBLE
                online.visibility = View.GONE
                remove = true
                LogUtil.e("掉线掉线掉线掉线掉线掉线")
                LoadingUtil.create(LoadingType.LOADING, this@MainActivity, "正在重新连接").show()
            }
        }

        /**
         * 版本信息
         */
        override fun onVersionInformation(
            deviceId: String?,
            softwareVersion: String?,
            hardwareVersion: String?
        ) {
        }

        override fun onSetDeviceId(deviceId: String?, success: Boolean) {
            LogUtil.e("onSetDeviceId", success.toString())
        }

        override fun onDeviceRestart(deviceId: String?, success: Boolean) {
            LogUtil.e("onDeviceRestart", success.toString())
        }

        override fun onDeviceTest(deviceId: String?, success: Boolean) {
            LogUtil.e("onTimeSynchronization", success.toString())
        }

        override fun onTimeSynchronization(deviceId: String?, success: Boolean) {
            LogUtil.e("onTimeSynchronization", success.toString())
        }
    }


    private val mSmartDeviceControlListener = object : SmartDeviceControlListener {

        /**
         * 锁控制
         */
        override fun onLockControl(deviceId: String?, success: Boolean) {
//            LogUtil.e("onLockControl", success.toString())
        }

        /**
         * 获取锁状态
         */
        override fun onGetLockState(deviceId: String?, lockStateList: ArrayList<Boolean>) {
//            LogUtil.e("onGetLockState", lockStateList.toString())
            if (::drawerListener.isInitialized) {
                drawerListener.invoke(lockStateList)
            }
            if (::cabinetListener.isInitialized) {
                cabinetListener.invoke(lockStateList)
            }
        }

        /**
         * 获取是否在位状态
         */
        override fun onGetStoreState(
            deviceId: String?,
            boxNumber: Int,
            storeStateList: ArrayList<Boolean>
        ) {
            if (storeStateList[7]) {
                LogUtil.e("开")
                //SplashActivity.mTts?.startSpeaking("门已打开",null)
                //SplashActivity.mTts?.stopSpeaking()
            } else {
                LogUtil.e("关")
            }
            if (::gridListener.isInitialized) {
                gridListener.invoke(storeStateList)
            }
            if (::gridListenerDrawerCode.isInitialized) {
                gridListenerDrawerCode.invoke(boxNumber, storeStateList)
            }

        }

        /**
         * 灯控制
         */
        override fun onLightControl(deviceId: String?, success: Boolean) {
            LogUtil.e("onLightControl", success.toString())
        }


        /**
         * 称重重量
         */
        override fun onGetWeightValue(deviceId: String?, weight: Float) {
            LogUtil.e("onGetWeightValue", weight.toString())
        }


        /**
         * 称重去皮回复
         */
        override fun onSetPeelWeight(deviceId: String?, success: Boolean) {
            LogUtil.e("onSetPeelWeight", success.toString())
        }

        /**
         * 回收数量回复
         * 设备编号
         * 抽屉号
         * 个数
         */
        override fun onGetRecycleCount(deviceId: String?, count: Int, i: Int) {
            if (::onRecycler.isInitialized && putNum != i) {
//                LogUtil.e("结束", i)
//                var put = i - putNum
//                putNum = i
                onRecycler.invoke()
            }
        }

        override fun onSetRecycleCount(p0: String?, p1: Boolean) {

        }

        /**
         * 设置温湿度
         */
        override fun onSetTemperatureHumidity(deviceId: String?, success: Boolean) {
            LogUtil.e("onSetTemperatureHumidity", success.toString())
        }

        /**
         * 温湿度回调
         */
        override fun onGetTemperatureHumidity(
            deviceId: String?,
            i: Int,
            temperature: Float,
            humidity: Float
        ) {
            if (i == 1) {
                tem1 = temperature
                hum1 = humidity
            }
            if (i == 2) {
                tem2 = temperature
                hum2 = humidity
            }
            MainLooper.runOnUiThread {
                val df = DecimalFormat("#.0")
                tem_content.text =
                    "柜外温湿度:${df.format(tem1)}°C; ${df.format(hum1)}    柜内温湿度:${df.format(tem2)}°C; ${
                        df.format(
                            hum2
                        )
                    } "
            }

//            if (temdown != 0.0f && temperature < temdown) {
//                val warningBean =
//                    WarnBillBean("", "", WARNING_TEM_LOW, "", 0, System.currentTimeMillis())
//                Bs.instance.getWarningDao().insert(warningBean)
//                SplashActivity.mTts?.startSpeaking("温度超限，请处理", null)
//            }
//            if (temup != 0.0f && temperature > temup) {
//                val warningBean =
//                    WarnBillBean("", "", WARNING_TEM_OVER, "", 0, System.currentTimeMillis())
//                Bs.instance.getWarningDao().insert(warningBean)
//                SplashActivity.mTts?.startSpeaking("温度超限，请处理", null)
//            }
//            if (humdown != 0.0f && humidity < humdown) {
//                val warningBean =
//                    WarnBillBean("", "", WARNING_HUM_LOW, "", 0, System.currentTimeMillis())
//                Bs.instance.getWarningDao().insert(warningBean)
//                SplashActivity.mTts?.startSpeaking("湿度超限，请处理", null)
//            }
//            if (humup != 0.0f && humidity > humup) {
//                val warningBean =
//                    WarnBillBean("", "", WARNING_HUM_OVER, "", 0, System.currentTimeMillis())
//                Bs.instance.getWarningDao().insert(warningBean)
//                SplashActivity.mTts?.startSpeaking("湿度超限，请处理", null)
//            }
        }

        /**
         * 灯亮
         */
        override fun onWarningOutput(deviceId: String?, success: Boolean) {
            LogUtil.e("onWarningLight", success.toString())
        }

        /**
         * 红外感应1，微动2，正常0
         */
        override fun onWarningControl(deviceId: String?, message: Int) {
//            p?.warning(message)
        }

        /**
         * 新增红外阈值配置:红外触发阈值为 0~4096 数值越大，越灵敏
         */
        override fun onIrThreshold(deviceId: String?, success: Boolean) {

        }

        /**
         * 温度感应
         */
        override fun onGetBoxTemperature(p0: String?, p1: Float) {
            MainLooper.runOnUiThread {
                val df = DecimalFormat("#.0")
                boxtem_content.text = "制冷抽屉温度${df.format(p1)}"
            }
        }


    }

    /**
     * 开锁
     */
    fun openDrawer(position: Int) {
        if (cabinetList.size > 0) {
            SplashActivity.mTts?.startSpeaking((position + 1).toString() + "号抽屉打开", null)
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder().lockControl(cabinetList[0], position + 1, 1).build()
            )
        }
    }

    /**
     * 关锁
     */
    fun closeDrawer(position: Int) {
//        if (cabinetList.size > 0) {
//            SmartControlEntrance.getInstance().sendMessage(SmartSendInfo.Builder().lockControl(cabinetList[0], position, 1).build())
//        }
    }

    fun getTem() {
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder().getTemperatureHumidity(cabinetList[0], 1).build()
            )
        }
    }

    fun openCabinet() {
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance()
                .sendMessage(SmartSendInfo.Builder().lockControl(cabinetList[0], 7, 1).build())
        }
        SplashActivity.mTts?.startSpeaking("门已打开", null)

    }

    /**
     * 开红灯
     */
    fun openRedLight() {
        warning(2)
    }

    /**
     * 开绿灯
     */
    fun openGreenLight() {
        warning(4)
    }

    /**
     * 柜子灯控制
     */
    fun openCabinetLight(open: Boolean) {
        lightOpen = open
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder()
                    .warningOutput(cabinetList[0], open, false, false, false, false).build()
            )
        }
    }

    /**
     * 关所有灯
     */
    fun closeLight() {
        warning(7)
    }

    /**
     * 7全亮 0不亮 1灯
     */
    fun warning(position: Int) {
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder().warningOutput(cabinetList[0], true, true, true, true, true)
                    .build()
            )
        }
    }

    fun tem(tem: Int, hum: Int) {
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder().setTemperatureHumidity(
                    cabinetList[0],
                    tem,
                    hum
                ).build()
            )
        }
    }

    fun getRecycleCount(drawer: Int, onRecycler: () -> Unit) {
        this.onRecycler = onRecycler
        SmartControlEntrance.getInstance()
            .sendMessage(SmartSendInfo.Builder().getRecycleCount(cabinetList[0], drawer).build())
    }

    fun getGridStatus(position: Int, gridListener: (ArrayList<Boolean>) -> Unit) {
        this.gridListener = gridListener
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder().getStoreState(cabinetList[0], position).build()
            )
        }
    }

    fun getGridStatusDrawerCode(
        position: Int, gridListenerDrawerCode: (Int, ArrayList<Boolean>) -> Unit
    ) {
        LogUtil.e("获取抽屉position", position)
        this.gridListenerDrawerCode = gridListenerDrawerCode
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder().getStoreState(cabinetList[0], position).build()
            )
        }
    }

    fun getDrawerStatus(drawerListener: (ArrayList<Boolean>) -> Unit) {
        this.drawerListener = drawerListener
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance()
                .sendMessage(SmartSendInfo.Builder().getLockState(cabinetList[0]).build())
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


    /**
     * 关闭指定抽屉全部灯
     *
     * 抽屉号
     */
    fun closeGridLight(drawer: Int) {
        var list = arrayListOf<Int>()
        for (index in 0..63) {
            list.add(0x00)
        }

        SmartControlEntrance.getInstance().sendMessage(
            SmartSendInfo.Builder().multipleLightControl(
                cabinetList[0],
                drawer + 1,
                list
            ).build()
        )
    }

    /**
     * 清空回收抽屉
     */
    fun clearDrawer() {
        SmartControlEntrance.getInstance().sendMessage(
            SmartSendInfo.Builder().setRecycleCount(
                cabinetList[0],
                1,
                0
            ).build()
        )
    }

    lateinit var pt: ScheduledFuture<*>
    fun openGridLight(drawer: Int, gridCode: Int, box: Boolean) {
        var time = 0
        pt = poolWith(0, 100) {
            if (time >= 2) {
                pt.cancel(false)
            }
            LogUtil.e("格子亮灯", gridCode)
            openDrawerLight(drawer, gridCode, box)
            time++
        }
    }


    /**
     * 打开指定格子的灯
     *
     * 抽屉号
     * 格子号
     * 是否是盒子
     */
    private fun openDrawerLight(drawer: Int, gridCode: Int, box: Boolean) {
        var list = arrayListOf<Int>()
        if (!box) {
            for (index in 0..63) {
                if (index == gridCode) {
                    list.add(0x03)
                } else {
                    list.add(0x00)
                }
            }
        } else {
            var startPosition = 3 * (gridCode - 1) + gridCode / 2
            for (index in 0..63) {
                if (index == startPosition || index == startPosition + 1 || index == startPosition + 2) {
                    list.add(0x03)
                } else {
                    list.add(0x00)
                }
            }
        }
        SmartControlEntrance.getInstance().sendMessage(
            SmartSendInfo.Builder().multipleLightControl(
                cabinetList[0],
                drawer + 1,
                list
            ).build()
        )
    }

    /**
     * 功能超时
     */
//    fun startTime() {
//        time_tv.visibility = View.VISIBLE
//        taskTimeout = timeout
//        if (::timeFuture.isInitialized) {
//            timeFuture.cancel(false)
//        }
//        timeFuture = poolMainAt(0, 1000) {
//            if (taskTimeout <= 0) {
//                // TODO: 重新登录
//                stopTime()
//                showFragment(MainFragment {
//                    startTime()
//                })
//            } else {
//                time_tv.text = "锁屏倒计时: ${taskTimeout}"
//                taskTimeout--
//            }
//        }
//    }

    fun stopTime() {
        time_tv.visibility = View.INVISIBLE
        if (::timeFuture.isInitialized) {
            timeFuture.cancel(false)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        unregisterReceiver(timeChangeReceiver)
    }

    fun getWarningMsg() {
        Bs.instance.getWarningDao().getAll().observe(this) {
            var num = 0
            it.forEach {
                if (it.status == 0) {
                    num++
                }
            }

            if (num != 0) {
                LogUtil.e("开报警灯")
                startWarningLight()
            }
            if (num == 0) {
                LogUtil.e("关报警灯")
                stopWarning()
            }
            warning_num.text = num.toString()
        }
    }

    fun startCommonLoading() {
        MainLooper.runOnUiThread {
            LoadingUtil.create(LoadingType.COMMON, this).show()
        }
    }

    fun startLoading() {
        MainLooper.runOnUiThread {
            LoadingUtil.create(LoadingType.LOADING, this).show()
        }
    }

    fun stopLoading() {
        LoadingUtil.dismiss()
    }

    private var serviceConnection: ServiceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName, service: IBinder) {
            var iWarningAidlInterface = IWarningAidlInterface.Stub.asInterface(service)
            poolMain(100) {
                iWarningAidlInterface.sendMessage("1", "2", "3", "4", "5")
            }
        }

        override fun onServiceDisconnected(name: ComponentName) {
        }
    }

    private fun startWarningService() {
        if (login) {
            login = false
            val intentService = Intent(this, WarningService::class.java)
            bindService(intentService, serviceConnection, BIND_AUTO_CREATE)
        }
    }


    lateinit var warningLightTask: ScheduledFuture<*>

    /**
     * 前置闪光灯
     */
    fun fontWarningLightStart() {
        if (::warningLightTask.isInitialized) {
            warningLightTask.cancel(false)
        }
        if (cabinetList.size > 0) {
            var time = 0
            warningLightTask = poolWith(0, 1000) {
                if (time > 10) {
                    SmartControlEntrance.getInstance().sendMessage(
                        SmartSendInfo.Builder()
                            .warningOutput(cabinetList[0], lightOpen, false, false, false, false)
                            .build()
                    )
                    warningLightTask.cancel(false)
                    return@poolWith
                }
                SmartControlEntrance.getInstance().sendMessage(
                    SmartSendInfo.Builder()
                        .warningOutput(cabinetList[0], lightOpen, true, false, false, false).build()
                )
                pool(500) {
                    SmartControlEntrance.getInstance().sendMessage(
                        SmartSendInfo.Builder()
                            .warningOutput(cabinetList[0], lightOpen, false, true, false, false)
                            .build()
                    )
                }
                time++
            }
        }
    }

    lateinit var lightTask: ScheduledFuture<*>

    /**
     * 开闪光灯
     */
    fun startWarningLight() {
        stopWarning()
//        if (cabinetList.size > 0) {
//            lightTask = poolWith(0, 1000) {
//                SmartControlEntrance.getInstance().sendMessage(
//                    SmartSendInfo.Builder()
//                        .warningOutput(cabinetList[0], lightOpen, false, false, true, true).build()
//                )
//                pool(500) {
//                    SmartControlEntrance.getInstance().sendMessage(
//                        SmartSendInfo.Builder()
//                            .warningOutput(cabinetList[0], lightOpen, false, false, false, false)
//                            .build()
//                    )
//                }
//            }
//        }
        //临时调整
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder()
                    .warningOutput(cabinetList[0], lightOpen, true, false, true, true)
                    .build()
            )
        }
    }


    /**
     * 关闭闪光灯
     */
    fun stopWarning() {
//        if (::lightTask.isInitialized) {
//            lightTask.cancel(false)
//        }
//        pool(1000) {
//            SmartControlEntrance.getInstance().sendMessage(
//                SmartSendInfo.Builder()
//                    .warningOutput(cabinetList[0], lightOpen, false, false, false, false).build()
//            )
//        }

        //临时调整
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder()
                    .warningOutput(cabinetList[0], lightOpen, false, false, false, false)
                    .build()
            )

        }
    }


    fun getAllTem() {
        poolWith(0, 10000) {
            SmartControlEntrance.getInstance().sendMessage(
                SmartSendInfo.Builder().getTemperatureHumidity(cabinetList[0], 2).build()
            )
        }
        pool(100) {
            poolWith(0, 10000) {
                SmartControlEntrance.getInstance().sendMessage(
                    SmartSendInfo.Builder().getTemperatureHumidity(cabinetList[0], 1).build()
                )
            }
        }
        pool(200) {
            poolWith(0, 10000) {
                SmartControlEntrance.getInstance().sendMessage(
                    SmartSendInfo.Builder().getBoxTemperature(cabinetList[0]).build()
                )
            }
        }
    }


    fun setTemHum() {
        pool {
            var list = Bs.instance.getArgumentDao().getSettingTemHum()
            var tem = ""
            var hum = ""
            var open = ""
            list.forEach {
                when (it.key) {
                    SYSTEM_TEM -> {
                        tem = it.value
                    }
                    SYSTEM_HUM -> {
                        hum = it.value
                    }
                    SYSTEM_TEM_HUM_OPEN -> {
                        open = it.value
                    }
                }
            }
            if (tem != "" && hum != "" && open != "") {
                if (cabinetList.size > 0) {
                    SmartControlEntrance.getInstance().sendMessage(
                        SmartSendInfo.Builder().setTemperatureHumidity(
                            cabinetList[0],
                            tem.toInt(),
                            hum.toInt()
                        ).build()
                    )
                }
            }
        }
    }


    /**
     * 开绿灯
     */
    fun openDrawerLight() {
        SmartControlEntrance.getInstance().sendMessage(
            SmartSendInfo.Builder()
                .warningOutput(cabinetList[0], lightOpen, true, false, false, false).build()
        )
    }

    /**
     * 关开绿灯
     */
    fun closeDrawerLight() {
        SmartControlEntrance.getInstance().sendMessage(
            SmartSendInfo.Builder()
                .warningOutput(cabinetList[0], lightOpen, false, false, false, false).build()
        )
    }


    /**
     * 大门未关闭报警
     */
    fun startCabinetDoorTask() {
        MainLooper.runOnUiThread {
            Bs.instance.getArgumentDao().getCabinetDoor().observe(this) {
                if (it == null) {
                    return@observe
                }
                startDoorTask(it.value.toInt())
            }
        }
    }


    lateinit var doorTask: ScheduledFuture<*>

    fun startDoorTask(time: Int) {
        var num = 0
        if (::doorTask.isInitialized) {
            doorTask.cancel(false)
        }
        doorTask = poolAt(0, 1000) {
            getCabinetStatus {
                num++
                if (num >= time && !it[6]) {
                    //报警
                    val warningBean =
                        WarnBillBean(
                            userName,
                            "",
                            WARNING_OPEN_DOOR,
                            "",
                            0,
                            System.currentTimeMillis()
                        )
                    Bs.instance.getWarningDao().insert(warningBean)
                    doorTask.cancel(false)
                    startDoorTask(time)
                } else if (it[6]) {
                    doorTask.cancel(false)
                    startDoorTask(time)
                }
            }
        }

    }

    /**
     * 获取报警信息
     */
    fun getCabinetStatus(cabinetListener: (ArrayList<Boolean>) -> Unit) {
        this.cabinetListener = cabinetListener
        if (cabinetList.size > 0) {
            SmartControlEntrance.getInstance()
                .sendMessage(SmartSendInfo.Builder().getLockState(cabinetList[0]).build())
        }
    }


    /**
     * 初始化关闭灯
     */
    fun initLightStatus() {
        for (index in 0..5) {
             closeGridLight(index)
        }
        SmartControlEntrance.getInstance().sendMessage(
            SmartSendInfo.Builder()
                .warningOutput(cabinetList[0], false, false, false, false, false).build()
        )
    }

}