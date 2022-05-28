package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.room.test.TAll

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface PutMsgDao {
    @Insert
    fun insert(bean: PutMsgBean)

    @Transaction
    @Query("SELECT * FROM putMsg where personCode = :personCode order by createTime desc")
    fun getPutMsgByPersonCode(personCode: String): List<PutMsgBean>


    @Transaction
    @Query("SELECT * FROM putMsg where personCode = :personCode and batch = :batch and validity = :validity and factory = :factory")
    fun getPutMsgByPutMsg(personCode: String, batch: String, validity: String, factory: String): List<PutMsgBean>
}