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

@Entity(tableName = "forbiddenGrid", indices = [Index(value = ["gridCode"], unique = false)])
data class ForbiddenGridBean(

        var cabinetCode: String = "",

        var cabinetName: String = "",

        var drawerCode: String = "",

        var drawerName: String = "",

        var gridCode: String = "",

        var status: Int = 0,
) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0


}


