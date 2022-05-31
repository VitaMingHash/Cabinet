package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/10
 * 退药单表
 */

@Entity(tableName = "log", indices = [Index(value = ["logCode"], unique = true)])
data class LogBean(

        /**
         * 单号
         */
        var logCode: String,

        /**
         * 执行人
         */
        var personCode: String,


        /**
         * 详情
         */
        var detail: String,

        /**
         * 备注
         */
        var remark: String,

        /**
         * 类型
         */
        var type: Int,

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),


        /**
         * 拍照时间
         */
        var cameraTime: Long,

        /**
         * 录像时间
         */
        var videoTime: Long,

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0


}


