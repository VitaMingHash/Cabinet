package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.DrugBean

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface AddDetailDao {
    @Insert
    fun insert(bean: AddDetailBean)

    @Insert
    fun insertList(bean: List<AddDetailBean>)

    @Query("select * from addDetail where addBillCode = :addBillCode")
    fun getDetailByCode(addBillCode: String): List<AddDetailBean>
}