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
interface ForbiddenGridDao {
    @Insert
    fun insert(bean: ForbiddenGridBean)

    @Update
    fun update(bean: ForbiddenGridBean)

    @Transaction
    @Query("SELECT * FROM forbiddenGrid where cabinetCode = :cabinetCode and drawerCode = :drawerCode order by id desc")
    fun getForbiddenGridList(cabinetCode: String, drawerCode: String): List<ForbiddenGridBean>

}