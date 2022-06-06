package com.cannan.cabinet.room.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.cannan.cabinet.room.bean.UserBean

/**
 * @author Ming
 * 2022/5/9
 *
 */
@Dao
interface UserDao {
    @Insert
    fun insert(bean: UserBean)

    @Update
    fun update(bean: UserBean)

    @Query("select * from user")
    fun getAllUser(): List<UserBean>

    @Query("select * from user where userName = 'test'")
    fun getUser(): UserBean


    @Query("select * from user where userName = 'test'")
    fun getUserBy(): UserBean

    @Query("select * from user where userName = :userName and pwd = :pwd")
    fun getUser(userName: String, pwd: String): UserBean

    @Query("select * from user where codeName = :code")
    fun getUser(code: String): UserBean

    @Update
    fun updateUser(bean: UserBean)

    @Query("select * from user where fingerToken = :b")
    fun getUserByFinger(b: ByteArray): List<UserBean>


}