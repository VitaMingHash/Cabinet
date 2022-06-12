package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.CabinetToDrawerBean
import com.cannan.cabinet.room.bean.UserBean

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface CabinetDao {
    @Insert
    fun insert(bean: CabinetBean)

    @Insert
    fun insert(list: List<CabinetBean>)

    @Update
    fun update(bean: CabinetBean)

    @Delete
    fun delete(bean: CabinetBean)


    @Query("delete from cabinet where paramCode =:deviceCode")
    fun deleteDrawers(deviceCode: String)


    @Query("select * from cabinet order by deviceCode asc")
    fun getAll(): List<CabinetBean>

    @Query("select * from cabinet where type in (0,1) order by deviceCode asc")
    fun getAllCabinet(): LiveData<List<CabinetBean>>


    @Query("select * from cabinet where deviceCode in (:deviceCode) order by deviceCode asc")
    fun getAll(deviceCode: List<String>): List<CabinetBean>

    @Query("select * from cabinet where type in (:list) order by deviceCode asc")
    fun getByType(list: List<Int>): List<CabinetBean>

    @Query("select * from cabinet where type in (0,1,2) order by deviceCode asc")
    fun getAllDrawer(): List<CabinetBean>

//    @Query("select * from cabinet where type in (0,1,2) order by deviceCode asc")
//    fun getCabinetToDrawer(): List<CabinetToDrawerBean>


    @Query("select * from cabinet  limit 6 offset :pageNum*6-6")
    fun getAllCabinetByPage(pageNum: Int): List<CabinetBean>

    @Query("select count(*) from cabinet")
    fun getCabinetCount(): Long


}