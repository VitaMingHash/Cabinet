package com.cannan.cabinet.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.cannan.cabinet.room.bean.LogBean

@Dao
interface LogDao {
    @Insert
    fun insertLog(bean: LogBean)
    @Query("select * from log")
    fun getAllLog(): List<LogBean>




}