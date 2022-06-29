package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.ParameterBean

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface ParameterDao {
    @Insert
    fun insert(bean: ParameterBean)

    @Insert
    fun insert(list: List<ParameterBean>)

    @Query("select * from parameter where keyValue = :keyValue  order by id desc")
    fun getMaxBeanList(keyValue: Int): List<ParameterBean>

    @Query("select * from parameter order by id desc")
    fun getAll(): List<ParameterBean>

    @Query("select * from parameter where `key` in  (:list)  ")
    fun getFind(list: List<String>): List<ParameterBean>

    @Query("select * from parameter where keyValue = :keyValue order by orderNum desc")
    fun getByKeyValue(keyValue: Int): List<ParameterBean>

    @Update
    fun update(bean: ParameterBean)

    @Delete
    fun delete(bean: ParameterBean)



}