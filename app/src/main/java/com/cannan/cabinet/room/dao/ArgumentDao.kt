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
}