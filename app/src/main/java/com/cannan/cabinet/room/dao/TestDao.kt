package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.cannan.cabinet.room.test.TAll
import com.cannan.cabinet.room.test.Test
import com.cannan.cabinet.room.test.Test3

/**
 * @author Ming
 * 2022/5/6
 *
 */
@Dao
interface TestDao {
    @Insert
    fun insertAll(test: Test)

    @Insert
    fun insertAll3(test3: Test3)

    @Query("select * from test where id = 1")
    fun getTest(): LiveData<List<Test>>

    @Transaction
    @Query("SELECT * FROM test")
    fun getCpm():LiveData<List<TAll>>
}