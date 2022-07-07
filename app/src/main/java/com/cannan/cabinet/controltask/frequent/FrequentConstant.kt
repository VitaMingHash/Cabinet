package com.cannan.cabinet.controltask.frequent

/**
 * @author Ming
 * 2022/7/5
 * 控制类常量
 */


/**
 * 注册
 * 首次连接、重新连接都会调用
 */
const val REGISTER = "register"

/**
 * 心跳
 */
const val HEARTBEAT = "heartbeat"


/**
 * 掉线
 */
const val REMOVED = "removed"


/**
 * 锁控制(暂时未使用)
 */
const val LOCKCONTROL = "lockcontrol"

/**
 * 锁在位
 * 0~5 六个抽屉 6 大门锁
 */
const val GETLOCKSTATE = "getlockstate"

/**
 * 格子在位
 * 0~63
 */
const val GETSTORESTATE = "getstorestate"

/**
 * 灯控制
 * 根据接口对应
 */
const val LIGHTCONTROL = "lightcontrol"

/**
 * 回收(主动推送)
 */
const val GETRECYCLECOUNT = "getrecyclecount"

/**
 * 获取温湿度
 */
const val GETTEMHUM = "gettemhum"

/**
 * 控制感应(主动推送)
 * 微动
 */
const val GETWARNING = "getwarning"

/**
 * 获取冷藏柜温度
 */
const val GETBOXTEM = "getboxtem"
