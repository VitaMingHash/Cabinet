package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.cannan.cabinet.room.bean.AddDetailBean
import com.cannan.cabinet.room.bean.DataBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.PickDetailBean

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface PickDetailDao {
    @Insert
    fun insert(bean: PickDetailBean)

    @Insert
    fun insertList(bean: List<PickDetailBean>)

    @Query("select * from pickDetail where pickBillCode = :pickBillCode")
    fun getDetailByCode(pickBillCode: String): List<PickDetailBean>
}