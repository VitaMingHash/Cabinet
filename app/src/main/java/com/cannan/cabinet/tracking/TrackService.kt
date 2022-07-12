package com.cannan.cabinet.tracking

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.cannan.cabinet.Bs
import com.cannan.cabinet.IAcceptAidlInterface
import com.cannan.cabinet.ITrackAidlInterface
import com.cannan.cabinet.room.bean.TrackBean
import com.cannan.cabinet.warning.WarningBean
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.LogUtil
import org.greenrobot.eventbus.EventBus

/**
 * @author Ming
 * 2022/7/11
 *
 */
class TrackService : Service() {
    private var trackList = mutableListOf<TrackBean>()

    override fun onBind(intent: Intent?): IBinder? {
        return iTrackAidlInterface as IBinder
    }

    private val iTrackAidlInterface: ITrackAidlInterface = object : ITrackAidlInterface.Stub() {
        override fun sendLog(method: String, location: String, parameters: String) {
            var trackBean = TrackBean()
            trackBean.remark = method
            trackBean.location = location
            trackBean.parameters = parameters
            trackList.add(trackBean)
            if (trackList.size >= 3) {
                insertList()
            }
        }
    }

    private fun insertList() {
        var insertList = mutableListOf<TrackBean>()
        insertList.addAll(trackList)
        trackList.clear()
        Pool.instance.schedule {
            Bs.instance.getTrackDao().insert(insertList)
            detectKeepDay()
            insertList.clear()
        }
    }

    /**
     * 检测保存天数，超过天数删除
     */
    private fun detectKeepDay() {
        var times = System.currentTimeMillis() - TrackManager.keepDays * 24 * 60 * 60
        var detectList = Bs.instance.getTrackDao().getTrack(times)
        if(detectList.isEmpty()){
            return
        }
        Bs.instance.getTrackDao().delete(detectList)
    }
}