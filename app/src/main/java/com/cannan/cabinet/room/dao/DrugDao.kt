package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.cannan.cabinet.room.bean.AddBillBean
import com.cannan.cabinet.room.bean.DrugBean

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface DrugDao {
    @Insert
    fun insert(bean: DrugBean)

    @Insert
    fun insert(list: List<DrugBean>)

    @Update
    fun update(bean: DrugBean)


    @Query("select * from drug where status = 1 order by drugCode asc")
    fun getDrugAll(): List<DrugBean>

    @Query("select * from drug where drugCode in (:list) ")
    fun getDrugList(list: Set<String>): List<DrugBean>

    @Query("select * from drug where drugCode = :code")
    fun getDrugBean(code: String): DrugBean

    @Query("select * from drug")
    fun getAllDrug(): LiveData<List<DrugBean>>

    @Query("select * from drug")
    fun getAllDrugs(): List<DrugBean>

    @Query("select * from drug where isDeleted = 0 limit 10 offset :pageNum*10-10")
    fun getAllDrugByPage(pageNum: Int): List<DrugBean>

    @Query("select count(*) from drug where isDeleted = 0 ")
    fun getDrugCount(): Int


}