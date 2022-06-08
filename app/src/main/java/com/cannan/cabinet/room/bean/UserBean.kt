package com.cannan.cabinet.room.bean

import androidx.room.*

/**
 * @author Ming
 * 2022/5/9
 * 用户表
 */

@Entity(tableName = "user", indices = [Index(value = ["code"], unique = false)])
class UserBean(
        /**
         * 用户名
         */
        var userName: String,


        /**
         * 姓名
         */
        var name: String,

        /**
         * 岗位
         */
        var post: Int,

        /**
         * 角色
         */
        var role: Int,

        /**
         * 密码
         */
        var pwd: String,

        /**
         * 使用
         */
        var status: Boolean,

        /**
         * 人脸token
         */
        var faceToken: String,

        /**
         * 指纹token
         */
        var fingerToken: String,

        /**
         * 创建时间
         */
        var createTime: Long,

        /**
         * 更新时间
         */
        var updateTime: Long = System.currentTimeMillis(),

        /**
         * 创建人
         */
        var createPerson: String,

        /**
         * 更新人
         */
        var updatePerson: String,

        /**
         * 头像
         */
        var headImg: String,


) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "code")
    var code: Int = 0

    /**
     * 是否 1删除 0未删除
     */
    @ColumnInfo(name = "isDeleted")
    var delete: Int = 0

    var codeName: String = ""
    override fun toString(): String {
        return "UserBean(userName='$userName', codeName='$codeName', name='$name', post=$post, role=$role, pwd='$pwd', status=$status, faceToken='$faceToken', fingerToken='$fingerToken', createTime=$createTime, updateTime=$updateTime, createPerson='$createPerson', updatePerson='$updatePerson', code=$code)"
    }


}