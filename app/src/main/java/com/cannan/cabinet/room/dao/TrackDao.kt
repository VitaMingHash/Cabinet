package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.cannan.cabinet.room.bean.TrackBean
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.room.test.Test
import com.cannan.cabinet.utils.aop.track.Track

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


    @Track
    @Query("select * from track")
    fun getTrack(): List<TrackBean>
}