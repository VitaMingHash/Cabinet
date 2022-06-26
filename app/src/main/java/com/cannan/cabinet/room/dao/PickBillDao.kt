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
interface PickBillDao {
    @Insert
    fun insert(bean: PickBillBean)

    @Update
    fun update(bean: PickBillBean)

    @Insert
    fun insert(bean: List<PickBillBean>)

    @Transaction
    @Query("SELECT * FROM pickBill where personCode = :personCode and status = 0 order by id desc")
    fun getUnPickBillLive(personCode: String): LiveData<List<UnPickBillAll>>

    @Transaction
    @Query("SELECT * FROM pickBill where personCode = :personCode and status = 1 order by id desc")
    fun getPickBillLive(personCode: String): LiveData<List<UnPickBillAll>>
    @Transaction
    @Query("SELECT * FROM pickBill where personCode = :personCode and status = 1 and createTime > :startTime and createTime < :endTime order by id desc")
    fun getPickBillLiveCreate(personCode: String, startTime: Long, endTime: Long): LiveData<List<UnPickBillAll>>

    @Transaction
    @Query("SELECT * FROM pickBill where pickBillCode = :pickBillCode and status = 0 order by id desc")
    fun getUnPickedByCode(pickBillCode: String): UnPickBillAll

    @Transaction
    @Query("SELECT * FROM pickBill where pickBillCode = :pickBillCode order by id desc")
    fun getUnPickedByCodeAll(pickBillCode: String): UnPickBillAll

    @Transaction
    @Query("SELECT * FROM pickBill where personCode = :personCode and status = 0 order by id desc")
    fun getUnPickBill(personCode: String): List<UnPickBillAll>

    @Transaction
    @Query("SELECT * FROM pickBill where personCode = :personCode and status = 1 order by id desc")
    fun getPickedBill(personCode: String): List<PickBillAll>
}