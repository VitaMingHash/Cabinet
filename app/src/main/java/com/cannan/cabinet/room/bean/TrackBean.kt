package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.cannan.cabinet.main.MainActivity

/**
 * @author Ming
 * 2022/7/11
 *
 */

@Entity(tableName = "track", indices = [Index(value = ["persongName"], unique = false)])
class TrackBean {
    var time = System.currentTimeMillis()
    var persongName = MainActivity.userName
    var persongCode = MainActivity.userCode
    var location = ""
    var parameters = ""
    var remark = ""

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "code")
    var code: Int = 0
    override fun toString(): String {
        return "TrackBean(remark='$remark', time=$time, persongName='$persongName', persongCode='$persongCode', location='$location', parameters='$parameters', code=$code)"
    }

}