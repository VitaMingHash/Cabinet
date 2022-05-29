package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.room.test.TAll

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface UnAddBillDao {
    @Insert
    fun insert(list: List<UnAddBillBean>)

    @Insert
    fun insert(bean: UnAddBillBean)

    @Query("select * from unAddBill where addBillCode = :addBillCode")
    fun getAddBillCode(addBillCode: String): List<UnAddBillBean>

    @Query("select * from unAddBill where addBillCode in (:list)")
    fun getAddBillCode(list: List<String>): List<UnAddBillBean>


    @Update
    fun update(list: List<UnAddBillBean>)

    @Update
    fun update(bean: UnAddBillBean)
}