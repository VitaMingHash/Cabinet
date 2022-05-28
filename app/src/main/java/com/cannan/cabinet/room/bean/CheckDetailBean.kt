package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * @author Ming
 * 2022/5/10
 * 盘点药品记录
 */

@Entity(tableName = "checkDetail", indices = [Index(value = ["checkDetailCode"], unique = false)])
data class CheckDetailBean(

        /**
         * 单号
         */
        var checkDrugCode: String,

        /**
         * 修正记录编号
         */
        var fixCode: String = "",

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        ) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "CheckDetailBean(checkDrugCode='$checkDrugCode', fixCode='$fixCode', createTime=$createTime, id=$id)"
    }


}


