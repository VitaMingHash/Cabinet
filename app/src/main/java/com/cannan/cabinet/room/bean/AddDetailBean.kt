package com.cannan.cabinet.room.bean

import androidx.room.*
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/10
 * 加药单详情表
 */
@Entity(tableName = "addDetail", indices = [Index(value = ["addBillCode"], unique = false)])
data class AddDetailBean(

        /**
         * 加药单单号
         */
        var addBillCode: String,

        /**
         * 所属柜子
         */
        var cabinetCode: String = "",

        /**
         * 所属柜子
         */
        var cabinetName: String = "",

        /**
         * 所属抽屉
         */
        var drawerCode: String = "",

        /**
         * 所属抽屉
         */
        var drawerName: String = "",

        /**
         * 所属格子
         */
        var gridCode: String = "",

        /**
         * 所属抽屉
         */
        var gridName: String = "",

        /**
         * 药品代码
         */
        var drugCode: String = "",

        /**
         * 创建时间
         */
        var createTime: Long = System.currentTimeMillis(),

        /**
         * 数量
         */
        var num: Int = 0,

        /**
         * 批号
         */
        var batch: String = "",

        /**
         * 效期
         */
        var validity: String = "",

        /**
         * 生产厂家
         */
        var factory: String = "",

        @Ignore
        var drugBean: DrugBean? = null,
):Serializable  {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0
    override fun toString(): String {
        return "AddDetailBean(addBillCode='$addBillCode', cabinetCode='$cabinetCode', drawerCode='$drawerCode', gridCode='$gridCode', drugCode='$drugCode', batch='$batch', validity='$validity', factory='$factory')"
    }
    constructor() : this("", "", "","","","", "", "", 0, 0, "", "", "", null)

}
