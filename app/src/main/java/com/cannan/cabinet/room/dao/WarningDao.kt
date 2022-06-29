package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.cannan.cabinet.room.bean.*

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface WarningDao {

    @Transaction
    @Query("select * from warnBill order by id desc")
    fun getAll(): LiveData<List<WarnBillBean>>

    @Transaction
    @Query("select * from warnBill order by id desc")
    fun getAlls(): List<WarnBillBean>

    @Transaction
    @Query("select * from warnBill where status = '0'  order by id desc")
    fun getUndisposeAll(): List<WarnBillBean>

    @Insert
    fun insert(bean: List<WarnBillBean>)

    @Update
    fun update(bean: WarnBillBean)

    @Update
    fun update(bean: List<WarnBillBean>)

    @Insert
    fun insert(bean: WarnBillBean)

    @Query("select * from warnBill  limit 7 offset :pageNum*7-7")
    fun getAllWarnByPage(pageNum: Int): List<WarnBillBean>

    @Query("select count(*) from warnBill")
    fun getWarnCount(): Int
}