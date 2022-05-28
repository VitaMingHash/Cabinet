package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/9
 * 药柜表
 */

@Entity(tableName = "cabinet", indices = [Index(value = ["deviceCode"], unique = true)])
data class CabinetBean(

        /**
         * 设备编号
         */
        var deviceCode: String,

        /**
         * 设备名称
         */
        var deviceName: String,

        /**
         * 设备类型(0主柜 1负柜 2光感瓶子抽屉 3光感盒子抽屉 4回收抽屉)
         */
        var type: Int,

        /**
         * 存放药品
         */
        var drugCode: String,


        /**
         * 父设备编号
         */
        var paramCode: String = "",

        /**
         * 状态
         */
        var status: Int,

        /**
         * 连接状态
         */
        var connectStatus: Int,

        /**
         * 长
         */
        var height: Int = 0,

        /**
         * 宽
         */
        var width: Int = 0,

        /**
         * 创建时间
         */
        var createTime: Long,

        /**
         * 更新时间
         */
        var updateTime: Long = System.currentTimeMillis(),

        /**
         * 创建人
         */
        var createPerson: String,

        /**
         * 更新时间
         */
        var updatePerson: String

) : Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "CabinetBean(deviceCode='$deviceCode', drugName='$deviceName', type=$type, paramCode='$paramCode', status='$status', connectStatus='$connectStatus', height=$height, width=$width, createTime=$createTime, updateTime=$updateTime, createPerson='$createPerson', updatePerson='$updatePerson', id=$id)"
    }
}

