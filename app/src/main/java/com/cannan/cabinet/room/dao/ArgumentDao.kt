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
interface ArgumentDao {

    @Transaction
    @Query("select * from argument order by id desc")
    fun getAll(): List<ArgumentBean>

    @Insert
    fun insert(bean: List<ArgumentBean>)


    @Insert
    fun insert(bean: ArgumentBean)

    @Update
    fun update(bean: ArgumentBean)

    @Transaction
    @Query("select * from argument where `key`= 'temup' or  `key`= 'temdown'  or  `key`= 'humup'  or  `key`= 'humdown'  ")
    fun getTemHum(): LiveData<List<ArgumentBean>>

    @Transaction
    @Query("select * from argument where `key`= 'function_timeover' ")
    fun getTimeOver(): LiveData<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'compny' ")
    fun getCompany(): LiveData<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'AFTER_SALE_CALL' ")
    fun getAfterSaleCall(): LiveData<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'temup' or  `key`= 'temdown' ")
    fun getTemList(): List<ArgumentBean>

    @Query("select * from argument  limit 7 offset :pageNum*7-7")
    fun getAllParamByPage(pageNum: Int): List<ArgumentBean>

    @Query("select count(*) from argument")
    fun getParamCount(): Int
}