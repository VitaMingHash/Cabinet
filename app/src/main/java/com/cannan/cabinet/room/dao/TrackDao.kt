package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.cannan.cabinet.room.bean.TrackBean


/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface TrackDao {
    @Insert
    fun insert(bean: TrackBean)

    @Insert
    fun insert(bean: MutableList<TrackBean>)

    @Query("select * from track")
    fun getTrack(): List<TrackBean>

    @Query("select * from track where time <= :time")
    fun getTrack(time: Long): List<TrackBean>

    @Delete
    fun delete(list: List<TrackBean>)
}