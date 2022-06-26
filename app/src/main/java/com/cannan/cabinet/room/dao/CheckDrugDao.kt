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
interface CheckDrugDao {
    @Insert
    fun insert(bean: CheckDrugBean)

    @Update
    fun update(bean: CheckDrugBean)

    @Transaction
    @Query("SELECT * FROM checkDrug where personCode = :personCode order by id desc")
    fun getCheckedBill(personCode: String): LiveData<List<CheckDrugBean>>

    @Transaction
    @Query("SELECT * FROM checkDrug where personCode = :personCode and createTime > :startTime and createTime < :endTime order by id desc")
    fun getCheckedBillCreate(personCode: String, startTime: Long, endTime: Long): LiveData<List<CheckDrugBean>>


    @Transaction
    @Query("SELECT * FROM checkDrug where personCode = :personCode order by id desc")
    fun getCheckedBillList(personCode: String): List<CheckDrugBean>
}