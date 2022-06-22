package com.cannan.cabinet.check.bean

import android.os.Parcelable
import com.cannan.cabinet.room.bean.DataBean
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/25
 *
 */
class CheckGridBean : Serializable {

    var batch: String = ""

    var validity: String = ""

    var factory: String = ""

    var code = 0

    var put = false

    var finish = false

    /**
     * 1 为光感有药 data无药  2 为光感无药 data有药  3 修改为无药 4修改为有药 5修改为光感异常 6修改为光感异常且转移
     */
    var result = 0


    var dataBean: DataBean? = null
    fun detail(): String {
        return batch + validity + factory
    }

    override fun toString(): String {
        return "CheckGridBean(code=$code, finish=$finish, result=$result, dataBean=$dataBean)"
    }


}