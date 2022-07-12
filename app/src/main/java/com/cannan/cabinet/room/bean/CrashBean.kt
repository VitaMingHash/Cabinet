package com.cannan.cabinet.room.bean

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.cannan.cabinet.main.MainActivity

/**
 * @author Ming
 * 2022/7/12
 *
 */
@Entity(tableName = "crash", indices = [Index(value = ["code"], unique = false)])
class CrashBean {
    var time = System.currentTimeMillis()
    var persongName = MainActivity.userName
    var persongCode = MainActivity.userCode
    var location = ""

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "code")
    var code: Int = 0


}