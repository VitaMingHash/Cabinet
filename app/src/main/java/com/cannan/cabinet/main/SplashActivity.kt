package com.cannan.cabinet.main

import android.content.Intent
import android.util.Log
import com.cannan.cabinet.*
import com.cannan.cabinet.data.DatatFactory
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.utils.aop.TextToSpeechUtil
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.ActivityStackManager
import com.iflytek.cloud.*
import com.iflytek.cloud.util.ResourceUtil
import com.iflytek.cloud.util.ResourceUtil.RESOURCE_TYPE
import com.wbliot.arcface.face.FaceServerManager

public class SplashActivity : BaseActivity() {
    var mInit = false

    companion object {
        var mTts: SpeechSynthesizer? = null
    }

    override fun getLayoutId(): Int? {
        return null
    }

    override fun initView() {
        ActivityStackManager.instance.removeAllActivity(this)
    }

    override fun initData() {
        /**
         * 耗时操作
         */
        poolMain(1000) {
            startActivity(Intent(this, MainActivity::class.java))
        }
        pool {
            initDatabase()
        }
        FaceServerManager.getInstance().initFaceServer(this)
        SpeechUtility.createUtility(this, SpeechConstant.APPID + "=880dd501");
        // 初始化合成对象
        mTts = SpeechSynthesizer.createSynthesizer(this, mTtsInitListener);
        // 清空参数
        mTts?.setParameter(SpeechConstant.PARAMS, null)
        //设置使用本地引擎
        mTts?.setParameter(SpeechConstant.ENGINE_TYPE, SpeechConstant.TYPE_LOCAL)
        //设置发音人资源路径
        mTts?.setParameter(ResourceUtil.TTS_RES_PATH, getResourcePath())
        //设置发音人
        mTts?.setParameter(SpeechConstant.VOICE_NAME, "xiaoyan")
        //设置合成语速
        mTts?.setParameter(SpeechConstant.SPEED, "50")
        //设置合成音调
        mTts?.setParameter(SpeechConstant.PITCH, "50");
        //设置合成音量
        mTts?.setParameter(SpeechConstant.VOLUME, "100");

    }


    private fun initDatabase() {
        //规格 单位
        val list = mutableListOf<String>().apply {
            this.add("支")
            this.add("盒")
            this.add("西林")
            this.add("安瓿")
            this.add("管理员")
            this.add("用户")
        }
        val parameters = Bs.instance.getParameterDao().getFind(list)
        if (parameters.size == 0) {
            initDa()
            val bean1 = ParameterBean("支", 1, "支", 3, 1, true)
            val bean2 = ParameterBean("盒", 2, "盒", 3, 2, true)

            val bean3 = ParameterBean("西林瓶", 1, "", 2, 1, true)
            val bean4 = ParameterBean("安瓿瓶", 2, "", 2, 2, true)

            val bean5 = ParameterBean("麻醉室", 1, "", 1, 1, true)
            val bean6 = ParameterBean("药房", 2, "", 1, 2, true)

            //麻醉
            val bean7 = ParameterBean("2*9", 1, "宽度2 长度9", 5, 1, true)
            val bean8 = ParameterBean("7*9", 2, "宽度7 长度9", 5, 2, true)
            val bean9 = ParameterBean("7*6", 3, "宽度7 长度6", 5, 3, true)

            val bean10 = ParameterBean("手术室", 3, "", 1, 1, true)
            val bean11 = ParameterBean("西林盒", 3, "", 2, 1, true)
            val bean12 = ParameterBean("安瓿盒", 4, "", 2, 1, true)
            val bean13 = ParameterBean("芬太尼", 1, "", 7, 1, true)
            val bean14 = ParameterBean("人福药业", 1, "", 6, 1, true)
            val bean15 = ParameterBean("康泰", 2, "", 6, 1, true)

            val beanlist = mutableListOf<ParameterBean>().apply {
                this.add(bean1)
                this.add(bean2)
                this.add(bean3)
                this.add(bean4)
                this.add(bean5)
                this.add(bean6)
                this.add(bean7)
                this.add(bean8)
                this.add(bean9)
                this.add(bean10)
                this.add(bean11)
                this.add(bean12)
                this.add(bean13)
                this.add(bean14)
                this.add(bean15)
            }
            Bs.instance.getParameterDao().insert(beanlist)
        }
    }


    fun initDa() {
        pool {
            //添加用户
            var user = UserBean(
                "admin",
                "管理员",
                1,
                1,
                "123456",
                true,
                "123",
                "123",
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "123",
                "123",
                ""
            )
            user.codeName = "001"
            var userDao = Bs.instance.getUserDao()
            userDao.insert(user)

            //添加药品
            val drugBean1 = DrugBean(
                "0001",
                0,
                "",
                "芬太尼",
                1,
                1,
                25.236f,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三",
                1
            )
            val drugBean2 = DrugBean(
                "0002",
                0,
                "",
                "芬太尼",
                2,
                1,
                3.825f,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三",
                1
            )
            val drugBean3 = DrugBean(
                "0003",
                0,
                "",
                "芬太尼",
                1,
                2,
                13.9f,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三",
                1
            )
            val drugBean4 = DrugBean(
                "0004",
                0,
                "",
                "芬太尼",
                2,
                2,
                13.9f,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三",
                1
            )
            val drugDao = Bs.instance.getDrugDao()
            val drugList = mutableListOf<DrugBean>().apply {
                this.add(drugBean1)
                this.add(drugBean2)
                this.add(drugBean3)
                this.add(drugBean4)
            }
            drugDao.insert(drugList)
            val cabinetDao = Bs.instance.getCabinetDao()
            cabinetDao.insert(DatatFactory.createCabinet("01", "1号柜子"))

            var argumentList = mutableListOf<ArgumentBean>()
            val ar1 = ArgumentBean(WARNING_TEM_UP, 1, "30")
            val ar2 = ArgumentBean(WARNING_TEM_DOWN, 1, "10")
            val ar3 = ArgumentBean(WARNING_TEM_TIME, 1, "30")
            val ar4 = ArgumentBean(WARNING_TEM, 1, "0")

            val ar5 = ArgumentBean(WARNING_HUM_UP, 1, "50")
            val ar6 = ArgumentBean(WARNING_HUM_DOWN, 1, "20")
            val ar7 = ArgumentBean(WARNING_HUM_TIME, 1, "30")
            val ar8 = ArgumentBean(WARNING_HUM, 1, "1")

            val ar9 = ArgumentBean(WARNING_FUNCTION_TIMEOVER, 1, "300")
            val ar10 = ArgumentBean(WARNING_FUNCTION, 1, "1")

            val ar11 = ArgumentBean(TIME_AHEAD, 1, "3")
            val ar14 = ArgumentBean(AHEAD, 1, "1")
            val ar16 = ArgumentBean(POINT_AHEAD, 1, "09:30")


            val ar12 = ArgumentBean(TIME_OVER, 1, "09:30")
            val ar13 = ArgumentBean(OVER, 1, "1")
            val ar15 = ArgumentBean(COMPANAY, 1, "-")
            val ar17 = ArgumentBean(AFTER_SALE_CALL, 1, "-")

            val ar18 = ArgumentBean(CAMERA_NAME, 1, "")
            val ar19 = ArgumentBean(CAMERA_IP, 1, "")
            val ar20 = ArgumentBean(CAMERA_PORT, 1, "")
            val ar21 = ArgumentBean(CAMERA_USERNAME, 1, "")
            val ar22 = ArgumentBean(CAMERA_PWD, 1, "")
            val ar23 = ArgumentBean(SYSTEM_TEM, 1, "20")
            val ar24 = ArgumentBean(SYSTEM_HUM, 1, "20")
            val ar25 = ArgumentBean(SYSTEM_TEM_HUM_OPEN, 1, "1")
            val ar26 = ArgumentBean(CABINET_DOOR_OPEN_TIME, 1, "1800")
            val ar27 = ArgumentBean(RECYCLE_MUN_WARNING, 1, "30")

            argumentList.add(ar1)
            argumentList.add(ar2)
            argumentList.add(ar3)
            argumentList.add(ar4)
            argumentList.add(ar5)
            argumentList.add(ar6)
            argumentList.add(ar7)
            argumentList.add(ar8)
            argumentList.add(ar9)
            argumentList.add(ar10)
            argumentList.add(ar11)
            argumentList.add(ar12)
            argumentList.add(ar13)
            argumentList.add(ar14)
            argumentList.add(ar15)
            argumentList.add(ar16)
            argumentList.add(ar17)
            argumentList.add(ar18)
            argumentList.add(ar19)
            argumentList.add(ar20)
            argumentList.add(ar21)
            argumentList.add(ar22)
            argumentList.add(ar23)
            argumentList.add(ar24)
            argumentList.add(ar25)
            argumentList.add(ar26)
            argumentList.add(ar27)
            Bs.instance.getArgumentDao().insert(argumentList)

        }
    }

    fun createCabinetBean(cabinetCode: String, number: Int): CabinetBean {
        return CabinetBean(
            "010" + number,
            number.toString() + "号抽屉",
            4,
            "",
            cabinetCode,
            1,
            1,
            0,
            0,
            System.currentTimeMillis(),
            System.currentTimeMillis(),
            "张三",
            "张三"
        )
    }

    /**
     * 初始化监听。
     */
    private val mTtsInitListener = InitListener { code ->
        if (code != ErrorCode.SUCCESS) {
            mInit = false
            Log.e("codeE", code.toString())
        } else {
            mInit = true
        }
    }


    //获取发音人资源路径
    private fun getResourcePath(): String? {
        val tempBuffer = StringBuffer()
        var type = "tts"
        //合成通用资源
        tempBuffer.append(
            ResourceUtil.generateResourcePath(
                this, RESOURCE_TYPE.assets,
                "$type/common.jet"
            )
        )
        tempBuffer.append(";")
        //发音人资源
        tempBuffer.append(
            ResourceUtil.generateResourcePath(
                this,
                RESOURCE_TYPE.assets,
                type + "/" + "xiaoyan" + ".jet"
            )
        )
        return tempBuffer.toString()
    }
}