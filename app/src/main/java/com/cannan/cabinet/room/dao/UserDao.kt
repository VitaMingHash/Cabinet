package com.cannan.cabinet.room.dao

import androidx.room.*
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

    @Insert
    fun insert(bean: List<UserBean>)


    @Query("select * from user")
    fun getAllUser(): List<UserBean>

    @Query("select * from user where userName = 'test'")
    fun getUser(): UserBean

    @Query("select max(code) from user")
    fun getMaxCode(): Int

    @Query("select * from user where userName = 'test'")
    fun getUserBy(): UserBean

    @Query("select * from user where userName = :userName and pwd = :pwd")
    fun getUser(userName: String, pwd: String): UserBean

    @Query("select * from user where codeName = :code")
    fun getUser(code: String): UserBean

    @Query("select * from user where codeName = :codeName")
    fun getUserByCodeName(codeName: String): UserBean

    @Update
    fun updateUser(bean: UserBean)

    @Delete
    fun deleteUser(bean: UserBean)


    @Query("select * from user where fingerToken = :b")
    fun getUserByFinger(b: ByteArray): List<UserBean>


    @Query("select * from user where isDeleted = 0 limit 6 offset :pageNum*6-6")
    fun getAllUserByPage(pageNum: Int): List<UserBean>

    @Query("select count(*) from user where isDeleted = 0")
    fun getUserCount(): Int

}