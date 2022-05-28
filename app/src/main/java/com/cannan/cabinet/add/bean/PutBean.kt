package com.cannan.cabinet.add.bean

import java.io.Serializable

/**
 * @author Ming
 * 2022/5/12
 *
 */
class PutBean(gridCode: String) :Serializable{
    /**
     * 格子
     */
    var gridCode: String = gridCode

    /**
     * 批号
     */
    var batch: String = ""

    /**
     * 效期
     */
    var validity: String = ""

    /**
     * 生产厂家
     */
    var factory: String = ""


    var clicked: Boolean = false


    /**
     * 添加数据标识
     */
    var added :Boolean = false


    var num = 1
    override fun toString(): String {
        return "batch='$batch', validity='$validity', factory='$factory'"
    }


}