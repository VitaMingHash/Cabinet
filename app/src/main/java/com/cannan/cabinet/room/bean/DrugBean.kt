package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/9
 * 药品表
 */

@Entity(tableName = "drug", indices = [Index(value = ["drugCode"], unique = true)])
data class DrugBean(
    /**
     * 药品代码
     */
    var drugCode: String,
    /**
     * 换算值
     */
    var conversionNum: Int,


    /**
     * 换算药品
     */
    var conversionCode: String,

    /**
     * 品名
     */
    var name: String,

    /**
     * 规格 1西林瓶 2安瓿瓶
     */
    var kind: Int,

    /**
     * 单位
     */
    var unit: Int,

    /**
     * 重量
     */
    var weight: Float = 0f,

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
     * 更新人
     */
    var updatePerson: String,

    /**
     * 状态
     * 1使用 0不使用
     */
    var status: Int,


    ) : Serializable {


    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0

    /**
     * 删除
     * 1已删除 0未删除
     */
    @ColumnInfo(name = "isDeleted")
    var deleted: Int = 0
    override fun toString(): String {
        return "DrugBean(drugCode='$drugCode', name='$name', kind='$kind', unit='$unit', weight=$weight, createTime=$createTime, updateTime=$updateTime, createPerson='$createPerson', updatePerson='$updatePerson', status=$status, id=$id)"
    }

    @ColumnInfo(name = "safeStockCount")
    var safeStockCount: Int = 0

    @ColumnInfo(name = "containCount")
    var containCount: Int = 0
    @ColumnInfo(name = "containSpec")
    var containSpec: String = ""


}

