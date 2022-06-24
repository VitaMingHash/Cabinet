package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.DrugBean

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface DataDao {
    @Insert
    fun insert(bean: DataBean)

    @Insert
    fun insertList(bean: List<DataBean>)

    @Update
    fun updateList(bean: List<DataBean>)


    @Query("select * from data where type = 1")
    fun getAllDrug(): List<DataBean>

    @Query("select * from data where type = 0")
    fun getEmptyDrug(): List<DataBean>

    @Query("select * from data where type = 0 and drawerCode = :drawerCode")
    fun getEmptyDrugByDrawerCode(drawerCode: String): List<DataBean>

    @Query("select * from data where type = 0 and drawerCode = :drawerCode")
    fun getEmptyDrugByDrawerCodeLiveData(drawerCode: String): LiveData<List<DataBean>>

    @Query("select * from data where drugCode in (:drugCode) and type = 1")
    fun getDataByDrugCode(drugCode: List<String>): List<DataBean>

    @Query("select * from data where drugCode = :drugCode and drawerCode = :drawerCode and type = 1")
    fun getDataByDrugCode(drugCode: String, drawerCode: String): List<DataBean>

    @Query("select * from data where drawerCode = :drawerCode and type = 1")
    fun getDataByDrawerCode(drawerCode: String): List<DataBean>

    @Query("select * from data where drawerCode in (:list) and type = 1")
    fun getDataByDrawerList(list: List<String>): List<DataBean>
    @Query("select * from data where qrcode = :qrcode")
    fun getDataByQrcode(qrcode: String): DataBean
}