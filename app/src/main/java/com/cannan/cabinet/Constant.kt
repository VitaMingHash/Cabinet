package com.cannan.cabinet


const val DATA = "data"
const val DATA2 = "data2"
const val DATA3 = "data3"
const val DATA4 = "data4"
const val DATA5 = "data5"
const val DATA6 = "data6"
const val FINGER_CODE = 102
const val OPEN_DRAWER = 101
const val RES = 106
const val PUT = 104
const val PUTSCAN = 1040
const val FACE_CODE = 103
const val CHECK_CODE = 105
const val KIND = "规格"
const val UNIT = "单位"
const val POSITION = "岗位"
const val ROLE = "角色"
const val LAYOUT = "布局"
const val FACTORY = "厂家"
const val DESCRIPTION = "品名"
const val WARNING_MOVE = 0//微动
const val WARNING_LIGHT = 1
const val WARNING_TEM_OVER = 2//温度过高
const val WARNING_TEM_LOW = 3//温度过低
const val WARNING_HUM_OVER = 4//湿度过高
const val WARNING_HUM_LOW = 6//湿度过低
const val WARNING_TIME_OVER = 7//药品过期
const val WARNING_SAFESTOCKCOUNT = 8//药品库存
const val WARNING_VALIDITY = 9//药品效期
const val WARNING_OPEN_DOOR = 10//大门未关闭
const val RECYCLE_OVER = 11//回收抽屉超上线
const val LOGINTYPE = "login_type"
const val BlueToothIntent = 999

const val LOGIN = "登录"
const val ADDDRUG = "加药"
const val PICKDRUG = "取药"
const val BACKDRUG = "退药"
const val RECYCLEDRUG = "回收"
const val CHECKDRUG = "盘点"
const val SEARCH = "查询"


/**
 * 红外感应时间间隔
 */
const val WARNING_INTERVAL = 300L

/**
 * 温湿度设置
 */
const val SYSTEM_TEM = "system_tem"
const val SYSTEM_HUM = "system_hum"
const val SYSTEM_TEM_HUM_OPEN = "system_tem_hum_open"

/**
 * 柜子门未关报警时长
 */
const val CABINET_DOOR_OPEN_TIME = "cabinet_door_open_time"

/**
 * 回收抽屉到达上限
 */
const val RECYCLE_MUN_WARNING = "recycle_num_warning"

/**
 *  温度上下限
 */
const val WARNING_TEM_UP = "temup"
const val WARNING_TEM_DOWN = "temdown"
const val WARNING_TEM_TIME = "temtime"
const val WARNING_TEM = "tem"

const val WARNING_HUM_UP = "humup"
const val WARNING_HUM_DOWN = "humdown"
const val WARNING_HUM_TIME = "humtime"
const val WARNING_HUM = "hum"

const val TIME_POINT = "time_point"//时间点
const val TIME_AHEAD = "time_ahead"//效期天数
const val POINT_AHEAD = "point_ahead"//效期时间点
const val AHEAD = "ahead"//效期是否开启
const val TIME_OVER = "over_time"//过期报警时间点
const val OVER = "over"//过期报警是否开启


const val COMPANAY = "compny"//公司
const val AFTER_SALE_CALL = "after_sale_call"//售后电话

/**
 * 摄像头信息
 */
const val CAMERA_NAME = "camera_name"//摄像头名称
const val CAMERA_IP = "camera_ip"//摄像头IP
const val CAMERA_PORT = "camera_port"//摄像头端口号
const val CAMERA_USERNAME = "camera_username"//摄像头用户名
const val CAMERA_PWD = "camera_pwd"//摄像头密码

/**
 * 操作超时
 */
const val WARNING_FUNCTION_TIMEOVER = "function_timeover"
const val WARNING_FUNCTION = "function"


class Constant {
    companion object {
        fun getPostType(): MutableMap<String, Int> {
            return mutableMapOf<String, Int>().apply {
                this[POSITION] = 1
                this[KIND] = 2
                this[UNIT] = 3
                this[ROLE] = 4
                this[LAYOUT] = 5
                this[FACTORY] = 6
                this[DESCRIPTION] = 7
            }
        }

        fun getPostKey(): MutableMap<Int, String> {
            return mutableMapOf<Int, String>().apply {
                this[1] = POSITION
                this[2] = KIND
                this[3] = UNIT
                this[4] = ROLE
                this[5] = LAYOUT
                this[6] = FACTORY
                this[7] = DESCRIPTION
            }
        }

        fun getArgument(argument: String): String {
            when (argument) {
                WARNING_TEM_UP -> {
                    return "温度上限"
                }
                WARNING_TEM_DOWN -> {
                    return "温度下限"
                }
                WARNING_TEM_TIME -> {
                    return "温度检测间隔"
                }
                WARNING_TEM -> {
                    return "温度检测开关"
                }

                WARNING_HUM_UP -> {
                    return "湿度上限"
                }
                WARNING_HUM_DOWN -> {
                    return "湿度下限"
                }
                WARNING_HUM_TIME -> {
                    return "湿度检测间隔"
                }
                WARNING_HUM -> {
                    return "湿度检测开关"
                }
                TIME_POINT -> {
                    return "报警时间点"
                }
                TIME_AHEAD -> {
                    return "效期提前天数"
                }
                COMPANAY -> {
                    return "公司名称"
                }
                AFTER_SALE_CALL -> {
                    return "联系电话"
                }
                WARNING_FUNCTION_TIMEOVER -> {
                    return "操作超时"
                }
                WARNING_FUNCTION_TIMEOVER -> {
                    return "回收抽屉超过上限"
                }
            }
            return ""
        }

        fun getWarningType(type: Int): String {
            when (type) {
                0 -> {
                    return "微动感应"
                }
                1 -> {
                    return "红外感应"
                }
                2 -> {
                    return "温度过高"
                }
                3 -> {
                    return "温度过低"
                }
                4 -> {
                    return "湿度过高"
                }
                5 -> {
                    return "湿度过低"
                }
                10 -> {
                    return "大门未关闭"
                }
                11 -> {
                    return "回收抽屉超过上限"
                }
            }
            return ""
        }

        val KIND_TYPES = arrayListOf<String>()
        val UNIT_TYPES = arrayListOf<String>()
        val KIND_MAP = mutableMapOf<String, Int>()
        val UNIT_MAP = mutableMapOf<String, Int>()

        //        val WRAP_SPECIFICATIONS_POSITION = arrayListOf<Pair<Int, Int>>()
//        val WRAP_SPECIFICATIONS = arrayListOf<String>()
        val CONTAIN_SPECS = arrayListOf<String>()
        val CONTAIN_SPECS_MAP = mutableMapOf<String, String>()

        //        val CHILD_SPECIFICATIONS_POSITION = arrayListOf<String>()
        val LAYOUT_TYPES = arrayListOf<String>()
//        val LAYOUT_V_MAP = mutableMapOf<String, String>()

    }


}

const val USER_PER_PAGE_COUNT = 6
const val USER_LOG_PAGE_COUNT = 7

const val DRUG_PER_PAGE_COUNT = 10