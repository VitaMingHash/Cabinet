package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.cannan.cabinet.room.bean.CrashBean
import com.cannan.cabinet.room.bean.TrackBean


/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface CrashDao {

    @Insert
    fun insert(bean: CrashBean)
}