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
interface UnPickBillDao {
    @Insert
    fun insert(bean: UnPickBillBean)

    @Insert
    fun insert(bean: List<UnPickBillBean>)

    @Update
    fun update(list: List<UnPickBillBean>)

    @Update
    fun update(bean: UnPickBillBean)
}