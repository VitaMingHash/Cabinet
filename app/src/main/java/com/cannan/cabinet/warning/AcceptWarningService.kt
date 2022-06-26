package com.cannan.cabinet.warning

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.cannan.cabinet.IAcceptAidlInterface
import com.cannan.lib.utils.LogUtil
import org.greenrobot.eventbus.EventBus

/**
 * @author Ming
 * 2022/6/21
 *
 */
class AcceptWarningService : Service() {

    override fun onBind(intent: Intent?): IBinder? {
        return iAcceptAidlInterface as IBinder
    }

    private var iAcceptAidlInterface: IAcceptAidlInterface = object : IAcceptAidlInterface.Stub() {
        override fun sendMessage(
            type: String?,
            s1: String?,
            s2: String?,
            s3: String?,
            s4: String?
        ) {
            var warningBean = WarningBean()
            warningBean.type = type
            warningBean.s1 = s1
            warningBean.s2 = s2
            warningBean.s3 = s3
            warningBean.s4 = s4
            LogUtil.e("发送数据", warningBean.toString())
            EventBus.getDefault().post(warningBean)
        }
    }
}