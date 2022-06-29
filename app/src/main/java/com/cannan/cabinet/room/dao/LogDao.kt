package com.cannan.cabinet.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.room.bean.UserBean

@Dao
interface LogDao {
    @Insert
    fun insert(bean: LogBean)

    @Query("select * from log order by id desc")
    fun getAllLog(): List<LogBean>

    @Query("select * from log  limit 7 offset :pageNum*7-7")
    fun getAllLogByPage(pageNum: Int): List<LogBean>

    @Query("select count(*) from log order by id desc")
    fun getLogCount(): Int


}