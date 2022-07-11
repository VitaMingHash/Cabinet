package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.add.activity.AddActivity
import com.cannan.cabinet.add.bean.AddBillMainBean
import com.cannan.cabinet.add.bean.DrawerCodeNum
import com.cannan.cabinet.add.bean.PutAddBean
import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.UnAddBillBean
import com.cannan.cabinet.vNotNull
import com.cannan.lib.framework.vp.BaseVPresenter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.view.dialog.ClickBean
import com.cannan.lib.view.dialog.ContentType
import com.cannan.lib.view.dialog.DialogTool


/**
 * @author Ming
 * 2022/5/10
 * 加药
 */
class AddVPresenter : BaseVPresenter<AddActivity>() {
    var putBeanList: MutableList<PutAddBean> = mutableListOf()

    fun measureDrawer(addBean: AddBillMainBean<UnAddBillBean>) {
        pool {
            putBeanList.clear()
            var drugCodeSet = mutableSetOf<String>()
            var drugMaps = mutableMapOf<String, UnAddBillBean>()
            addBean.list?.forEach {
                drugCodeSet.add(it.drugCode)
                drugMaps[it.drugCode] = it
            }
            var dataList = Bs.instance.getDataDao().getDataByDrugCode(drugCodeSet.toList())

            /**
             * k 药品code
             * v 抽屉code
             */
            var dataToDrawerMap: MutableMap<String, MutableList<DrawerCodeNum>> = mutableMapOf()

            var drawerSet = mutableSetOf<String>()
            dataList.forEach { dataBean ->
                drawerSet.add(dataBean.drawerCode)
                if (dataToDrawerMap[dataBean.drugCode] == null) {
                    var list: MutableList<DrawerCodeNum> = mutableListOf()
                    var drawerCodeNum = DrawerCodeNum()
                    drawerCodeNum.drawerCode = dataBean.drawerCode
                    list.add(drawerCodeNum)
                    dataToDrawerMap[dataBean.drugCode] = list
                } else {
                    var changeNum = false
                    dataToDrawerMap[dataBean.drugCode]?.forEach {
                        if (it.drawerCode == dataBean.drawerCode) {
                            changeNum = true
                            it.num++
                        }
                    }
                    if (!changeNum) {
                        var drawerCodeNum = DrawerCodeNum()
                        drawerCodeNum.drawerCode = dataBean.drawerCode
                        dataToDrawerMap[dataBean.drugCode]?.add(drawerCodeNum)
                    }
                }
            }


            /**
             * k 抽屉code
             * v 抽屉bean
             */
            var drawerMap = mutableMapOf<String, CabinetBean>()
            var drawerSets = mutableSetOf<String>()
            var drawList = Bs.instance.getCabinetDao().getAll(drawerSet.toList())
            drawList.forEach {
                drawerSets.add(it.paramCode)
                drawerMap[it.deviceCode] = it
            }

            var drawerMapToParams = mutableMapOf<String, CabinetBean>()
            var drawLists = Bs.instance.getCabinetDao().getAll(drawerSets.toList())
            drawerSets.forEach { paramsCode ->
                drawLists.forEach {
                    if (paramsCode == it.deviceCode) {
                        drawerMapToParams[paramsCode] = it
                    }
                }
            }


            var removeSet = mutableSetOf<String>()
            drugCodeSet.forEach { drugCode ->
                dataToDrawerMap[drugCode]?.forEach {
                    val drawerNum =
                        drawerMap[it.drawerCode]!!.width * drawerMap[it.drawerCode]!!.height
                    //当容量足够
                    if (drawerNum - it.num > drugMaps[drugCode]!!.num) {
                        LogUtil.e("111")
                        val putBean = PutAddBean()
                        putBean.cabinetCode =
                            drawerMapToParams[drawerMap[it.drawerCode]!!.paramCode]!!.deviceCode
                        putBean.cabinetName =
                            drawerMapToParams[drawerMap[it.drawerCode]!!.paramCode]!!.deviceName
                        putBean.drawerCode = it.drawerCode
                        putBean.drawerName = drawerMap[it.drawerCode]!!.deviceName
                        putBean.drugCode = drugCode
                        putBean.kind = drugMaps[drugCode]!!.kind
                        putBean.name = drugMaps[drugCode]!!.name
                        putBean.num = drugMaps[drugCode]!!.num
                        putBean.position =
                            drawerMapToParams[drawerMap[it.drawerCode]!!.paramCode]!!.deviceName + " " + drawerMap[it.drawerCode]!!.deviceName
                        putBean.unit = drugMaps[drugCode]!!.unit
                        putBean.cabinetBean = drawerMap[it.drawerCode]!!
                        if (drugMaps[drugCode]!!.status == 0) {
                            putBean.status = "未完成"
                        } else {
                            putBean.status = "已完成"
                        }
                        putBeanList.add(putBean)
                        removeSet.add(drugCode)

                    }
                }
            }
            drugCodeSet.removeAll(removeSet)
            if (drugCodeSet.isNotEmpty()) {
                addBean(drugCodeSet, drugMaps)
            }


            v?.showList(putBeanList)

//            /**
//             * 获取药品规格
//             */
//            var typeSet: MutableSet<Int> = mutableSetOf()
//            var typeMap: MutableMap<String, UnAddBillBean> = mutableMapOf()
//            typeSet.add(0)
//            typeSet.add(1)
//            addBean.list?.forEach {
//                typeMap[it.drugCode] = it
//                if (it.kind == 1 || it.kind == 2) {
//                    typeSet.add(2)
//                } else {
//                    typeSet.add(3)
//                }
//            }
//
//            /**
//             * 柜子code 柜子bean
//             */
//            var cabinetMap: MutableMap<String, CabinetBean> = mutableMapOf()
//
//            /**
//             * 柜子code 抽屉List
//             */
//            var drawMap: MutableMap<String, MutableList<CabinetBean>> = mutableMapOf()
//
//            /**
//             * 抽屉code 抽屉Bean
//             */
//            var drawDetailMap: MutableMap<String, CabinetBean> = mutableMapOf()
//
//
//            var drawerList = Bs.instance.getCabinetDao().getByType(typeSet.toList())
//            drawerList.forEach {
//                if (it.type == 0 || it.type == 1) {
//                    cabinetMap[it.drugCode] = it
//                } else if (it.type == 2 || it.type == 3) {
//                    if (drawMap[it.paramCode] == null) {
//                        var list: MutableList<CabinetBean> = mutableListOf()
//                        list.add(it)
//                        drawMap[it.paramCode] = list
//                    } else {
//                        drawMap[it.paramCode]?.add(it)
//                    }
//                }
//                drawDetailMap[it.drugCode] = it
//            }
//
//
//            /**
//             * 查询需要添加的药品的库存数据
//             */
//            var drugSet: MutableSet<String> = mutableSetOf()
//            addBean.list?.forEach {
//                drugSet.add(it.drugCode)
//            }
//
//            /**
//             * key 药品code  value 数据
//             */
//            var drugMap: MutableMap<String, MutableList<DataBean>> = mutableMapOf()
//            var drugDataList = Bs.instance.getDataDao().getDataByDrugCode(drugSet.toList())
//
//            /**
//             * k 抽屉  value 数据
//             */
//            var mp: MutableMap<String, MutableList<DataBean>> = mutableMapOf()
//
//            /**
//             * k 药 v 抽屉
//             */
//            var dudr: MutableMap<String, MutableList<String>> = mutableMapOf()
//            drugDataList.forEach {
//                if (drugMap[it.drugCode] == null) {
//                    var dl: MutableList<DataBean> = mutableListOf()
//                    dl.add(it)
//                    drugMap[it.drugCode] = dl
//                } else {
//                    drugMap[it.drugCode]?.add(it)
//                }
//                if (mp[it.drawerCode] == null) {
//                    var dl: MutableList<DataBean> = mutableListOf()
//                    dl.add(it)
//                    mp[it.drawerCode] = dl
//                } else {
//                    mp[it.drawerCode]?.add(it)
//                }
//                if (dudr[it.drugCode] == null) {
//                    var dl: MutableList<String> = mutableListOf()
//                    dl.add(it.drawerCode)
//                    dudr[it.drugCode] = dl
//                } else {
//                    dudr[it.drugCode]?.add(it.drawerCode)
//                }
//            }
//
//            addBean.list?.forEach { un ->
//                //没有库存
//                forDrawer(drawMap, cabinetMap, un)
//
////                if (drugMap[un.drugCode].isNullOrEmpty()) {
////                    forDrawer(drawMap, cabinetMap, un)
////                } else {
////                    //有库存，计算剩余空间
////                    dudr[un.drugCode]?.forEach {
////                        val width: Int = drawDetailMap[it]?.width!!
////                        val height: Int = drawDetailMap[it]?.height!!
////                        val draw: Int = width * height
////                        if ((draw - drugMap[un.drugCode]!!.size) >= typeMap[un.drugCode]!!.num) {
////                            val putBean = PutAddBean()
////                            putBean.cabinetCode = drawDetailMap[it]!!.paramCode
////                            putBean.drawerCode = drawDetailMap[it]!!.drugCode
////                            putBean.drugCode = un.drugCode
////                            putBean.kind = un.kind
////                            putBean.name = un.name
////                            putBean.num = un.num
////                            putBean.position = cabinetMap[drawDetailMap[it]!!.paramCode]?.drugName + " " + drawDetailMap[it]!!.drugName
////                            putBean.unit = un.unit
////                            putBeanList.add(putBean)
////                            return@forEach
////                        }
////                    }
////                    forDrawer(drawMap, cabinetMap, un)
////                }
//            }

//            LogUtil.e("计算数据", putBeanList.toString())
//            (v as AddActivity).showList(putBeanList)
        }

    }


    fun forDrawer(
        drawMap: MutableMap<String, MutableList<CabinetBean>>,
        cabinetMap: MutableMap<String, CabinetBean>,
        un: UnAddBillBean
    ) {

        /**
         * 遍历获取合适的抽屉
         */
        cabinetMap.forEach { (str, bean) ->
            drawMap[bean.deviceCode]?.forEach { cabinetBean ->
                val dataList = Bs.instance.getDataDao().getDataByDrawerCode(cabinetBean.deviceCode)
                if (dataList.isNullOrEmpty()) {
                    val putBean = PutAddBean()
                    putBean.cabinetCode = cabinetBean.paramCode
                    putBean.cabinetName = cabinetMap[cabinetBean.paramCode]?.deviceName.toString()
                    putBean.drawerCode = cabinetBean.deviceCode
                    putBean.drawerName = cabinetBean.deviceName
                    putBean.drugCode = un.drugCode
                    putBean.kind = un.kind
                    putBean.name = un.name
                    putBean.num = un.num
                    putBean.position =
                        cabinetMap[cabinetBean.paramCode]?.deviceName + " " + cabinetBean.deviceName
                    putBean.unit = un.unit
                    putBean.cabinetBean = cabinetBean
                    putBeanList.add(putBean)
                    return
                }


//                //判断是否是同一种药品
//                if (dataList.isNotEmpty()) {
//                    addBean.list?.forEach {
//                        //药品相同
//                        if (it.drugCode == dataList[0].drugCode) {
//                            //判断数量
//                            val gridNum = cabinetBean.height * cabinetBean.width
//                            val alstNum = gridNum - dataList.size
//                            //剩余足够
//                            if (alstNum >= it.num) {
//                                val putBean = PutAddBean()
//                                putBean.cabinetCode = cabinetBean.paramCode
//                                putBean.drawerCode = cabinetBean.drugCode
//                                putBean.drugCode = it.drugCode
//                                putBean.kind = it.kind
//                                putBean.name = it.name
//                                putBean.num = it.num
//                                putBean.position = cabinetMap[cabinetBean.paramCode]?.drugName + " " + cabinetBean.drugName
//                                putBean.unit = it.unit
//                                putBeanList.add(putBean)
//                                return@forEach
//                            }
//                        }
//                    }
//                } else {
//                    //这个药当前没有
//                }
            }
        }
    }

    private fun addBean(drugCodeSet: Set<String>, drugMaps: MutableMap<String, UnAddBillBean>) {
        //找到空抽屉
        var drawerSet = mutableSetOf<String>()
        var drawerMap = mutableMapOf<String, CabinetBean>()
        var drawerList = Bs.instance.getCabinetDao().getAllDrawer()
        drawerList.forEach {
            if (it.type == 2) {
                drawerSet.add(it.deviceCode)
            }
            drawerMap[it.deviceCode] = it
        }

        var dataList = Bs.instance.getDataDao().getDataByDrawerList(drawerSet.toList())
        var removeSet = mutableSetOf<String>()
        dataList.forEach {
            removeSet.add(it.drawerCode)
        }
        drawerSet.removeAll(removeSet)


        if (drugCodeSet.size > drawerSet.size) {
            DialogTool.Build(v as AddActivity)
                .setContentType(ContentType.STR)
                .setContentStr("空间不足")
                .setCenterButtonMsg(ClickBean("确认") {
                    DialogTool@ it.dismiss()
                })
                .setSize(300, 150)
                .build()
                ?.show()
        } else {
            drugCodeSet.forEachIndexed { index, s ->
                val putBean = PutAddBean()
                putBean.cabinetCode =
                    drawerMap[drawerMap[drawerSet.toList()[index]]!!.paramCode]!!.deviceCode
                putBean.cabinetName =
                    drawerMap[drawerMap[drawerSet.toList()[index]]!!.paramCode]!!.deviceName
                putBean.drawerCode = drawerSet.toList()[index]
                putBean.drawerName = drawerMap[drawerSet.toList()[index]]!!.deviceName
                putBean.drugCode = s
                putBean.kind = drugMaps[s]!!.kind
                putBean.name = drugMaps[s]!!.name
                putBean.num = drugMaps[s]!!.num
                putBean.position =
                    drawerMap[drawerMap[drawerSet.toList()[index]]!!.paramCode]!!.deviceName + " " + drawerMap[drawerSet.toList()[index]]!!.deviceName
                putBean.unit = drugMaps[s]!!.unit
                putBean.cabinetBean = drawerMap[drawerSet.toList()[index]]!!
                if (drugMaps[s]!!.status == 0) {
                    putBean.status = "未完成"
                } else {
                    putBean.status = "已完成"
                }
                putBeanList.add(putBean)
            }
        }
    }

    fun reload() {
        pool {
            var list = Bs.instance.getUnAddBillDao()
                .getAddBillCode((v as AddActivity).checkBean.addBillCode)
            v?.checkBean?.list = list.toMutableList()
            LogUtil.e("33sh", (v as AddActivity).checkBean)
            v?.checkBean?.let { measureDrawer(it) }
        }
    }


    /**
     * 最新选药柜逻辑
     * 如果有一个柜子满足所有条件 就是这个
     * 如果不能就分开选择
     */
    fun create(addBean: AddBillMainBean<UnAddBillBean>) {
        pool {
            //满足条件的柜子
            var cabSet = mutableSetOf<String>()
            //满足条件的柜子 key 柜子Code value 药品列表
            var cabMap = mutableMapOf<String, MutableList<String>>()

            //设备数据
            val cabinetData = CabinetData()
            //药品数据
            val drugData = DrugData()

            var drugCodeSet = mutableSetOf<String>()
            var drugMaps = mutableMapOf<String, UnAddBillBean>()
            addBean.list?.forEach {
                drugCodeSet.add(it.drugCode)
                drugMaps[it.drugCode] = it
            }
            var dataList = Bs.instance.getDataDao().getDataByDrugCode(drugCodeSet.toList())

            //key 数据 value 抽屉列表
            var dataToDrawerMap: MutableMap<String, MutableList<DrawerCodeNum>> = mutableMapOf()
            //key 抽屉code value 药品code
            var drawerCodeToDrugCodeMap = mutableMapOf<String, String>()
            //抽屉
            var drawerCodeSet = mutableSetOf<String>()

            dataList.forEach { dataBean ->
                drawerCodeToDrugCodeMap[dataBean.drawerCode] = dataBean.drugCode
                drawerCodeSet.add(dataBean.drawerCode)
                if (dataToDrawerMap[dataBean.drugCode] == null) {
                    var list: MutableList<DrawerCodeNum> = mutableListOf()
                    var drawerCodeNum = DrawerCodeNum()
                    drawerCodeNum.drawerCode = dataBean.drawerCode
                    list.add(drawerCodeNum)
                    dataToDrawerMap[dataBean.drugCode] = list
                } else {
                    var changeNum = false
                    dataToDrawerMap[dataBean.drugCode]?.forEach {
                        if (it.drawerCode == dataBean.drawerCode) {
                            changeNum = true
                            it.num++
                        }
                    }
                    if (!changeNum) {
                        var drawerCodeNum = DrawerCodeNum()
                        drawerCodeNum.drawerCode = dataBean.drawerCode
                        dataToDrawerMap[dataBean.drugCode]?.add(drawerCodeNum)
                    }
                }
            }


        }
    }
}