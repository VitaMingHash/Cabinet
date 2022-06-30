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

    @Transaction
    @Query("select * from argument order by id desc")
    fun getAllLive(): LiveData<List<ArgumentBean>>

    @Insert
    fun insert(bean: List<ArgumentBean>)


    @Insert
    fun insert(bean: ArgumentBean)

    @Update
    fun update(bean: ArgumentBean)

    @Update
    fun update(bean: List<ArgumentBean>)

    @Transaction
    @Query("select * from argument where `key`= 'compny' or  `key`= 'after_sale_call' ")
    fun getFactory(): LiveData<List<ArgumentBean>>

    @Transaction
    @Query("select * from argument where `key`= 'temup' or  `key`= 'temdown' or `key`= 'temtime' ")
    fun getTem(): List<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'recycle_num_warning' ")
    fun getEmpty(): ArgumentBean

    @Transaction
    @Query("select * from argument where `key`= 'tem' or  `key`= 'hum' or `key`= 'ahead' or `key`= 'over' or `key`= 'function' ")
    fun getStatus(): List<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'humup' or `key`= 'humdown' or `key`= 'humtime' ")
    fun getHum(): List<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'time_ahead' or `key`= 'point_ahead' ")
    fun getTimeAhead(): List<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'over_time' or `key`= 'over_point' ")
    fun getOverTime(): List<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'temup' or  `key`= 'temdown' or `key`= 'temtime' or  `key`= 'humup'  or  `key`= 'humdown'  or `key`= 'humtime' ")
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

    @Transaction
    @Query("select * from argument where `key`= 'system_tem' or  `key`= 'system_hum' or `key`= 'system_tem_hum_open' ")
    fun getSettingTemHum(): List<ArgumentBean>

    @Transaction
    @Query("select * from argument where `key`= 'cabinet_door_open_time' ")
    fun getCabinetDoor(): LiveData<ArgumentBean>
}