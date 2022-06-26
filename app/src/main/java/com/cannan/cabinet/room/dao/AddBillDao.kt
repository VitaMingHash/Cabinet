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
interface AddBillDao {
    @Insert
    fun insert(bean: AddBillBean)

    @Update
    fun update(bean: AddBillBean)

    @Transaction
    @Query("SELECT * FROM addBill where personCode = :personCode and status = 0 and type = 1 order by id desc")
    fun getUnAddedBill(personCode: String): LiveData<List<UnAddBillAll>>

    @Transaction
    @Query("SELECT * FROM addBill where personCode = :personCode and status = 1 and type = 1 order by id desc")
    fun getAddBill(personCode: String): LiveData<List<UnAddBillAll>>

    @Transaction
    @Query("SELECT * FROM addBill where personCode = :personCode and status = 1 and type = 1 and createTime > :startTime and createTime < :endTime order by id desc")
    fun getAddBillByCreate(personCode: String, startTime: Long, endTime: Long): LiveData<List<UnAddBillAll>>

    @Transaction
    @Query("SELECT * FROM addBill where personCode = :personCode and status = 1 and type = 2 order by id desc")
    fun getRebackBill(personCode: String): LiveData<List<UnAddBillAll>>

    @Transaction
    @Query("SELECT * FROM addBill where personCode = :personCode and status = 1 and type = 2 and createTime > :startTime and createTime < :endTime order by id desc")
    fun getRebackBillByCreate(personCode: String, startTime: Long, endTime: Long): LiveData<List<UnAddBillAll>>

    @Transaction
    @Query("SELECT * FROM addBill where addBillCode = :addBillCode and status = 0 and type = 1 order by id desc")
    fun getUnAddedByCode(addBillCode: String): UnAddBillAll

    @Transaction
    @Query("SELECT * FROM addBill where addBillCode = :addBillCode order by id desc")
    fun getUnAddedByCodeAll(addBillCode: String): UnAddBillAll

    @Transaction
    @Query("SELECT * FROM addBill where addBillCode = :addBillCode and status = 1 and type = 1 order by id desc")
    fun getAddedByCode(addBillCode: String): UnAddBillAll

    @Transaction
    @Query("SELECT * FROM addBill where addBillCode = :addBillCode and status = 0 and type = 1 order by id desc")
    fun getUnAddedBillByCode(addBillCode: String): List<UnAddBillAll>

    @Transaction
    @Query("SELECT * FROM addBill where personCode = :personCode and status = 1 and type = 1 order by id desc")
    fun getAddedBill(personCode: String): List<AddBillAll>

    @Transaction
    @Query("SELECT * FROM addBill where addBillCode = :addBillCode")
    fun getAddedBillByCode(addBillCode: String): AddBillBean
}