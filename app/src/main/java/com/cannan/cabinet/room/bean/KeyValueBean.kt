package com.cannan.cabinet.room.bean

import androidx.room.Entity
import androidx.room.Index

/**
 * @author Ming
 * 2022/5/18
 *
 */

@Entity(tableName = "keyvalue", indices = [Index(value = ["type"], unique = true)])
data class KeyValueBean(

        /**
         * 类型
         */
        var type: String,

        /**
         * 参数
         */
        var value:String,


        /**
         * 状态 是否启用
         */
        var status :Boolean,


)