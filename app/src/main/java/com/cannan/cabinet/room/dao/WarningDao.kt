package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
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

    @Insert
    fun insert(bean: List<WarnBillBean>)

    @Insert
    fun insert(bean: WarnBillBean)
}