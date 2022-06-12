package com.cannan.cabinet.main

import android.content.Intent
import com.cannan.cabinet.*
import com.cannan.cabinet.data.DatatFactory
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.framework.BaseActivity

class SplashActivity : BaseActivity() {
    override fun getLayoutId(): Int? {
        return null
    }

    override fun initView() {

    }

    override fun initData() {
        /**
         * 耗时操作
         */
        poolMain(1000) {
            startActivity(Intent(this, MainActivity::class.java))
        }
        pool {
            initDatabase()
        }
    }


    private fun initDatabase() {
        //规格 单位
        val list = mutableListOf<String>().apply {
            this.add("支")
            this.add("盒")
            this.add("西林")
            this.add("安瓿")
            this.add("管理员")
            this.add("用户")
        }
        val parameters = Bs.instance.getParameterDao().getFind(list)
        if (parameters.size == 6) {
            return
        } else {
            initDa()
            val bean1 = ParameterBean("支", 1, "支", 3, 1, true)
            val bean2 = ParameterBean("盒", 2, "盒", 3, 2, true)

            val bean3 = ParameterBean("西林", 1, "盒", 2, 1, true)
            val bean4 = ParameterBean("安瓿", 2, "盒", 2, 2, true)

            val bean5 = ParameterBean("管理员", 1, "管理员", 1, 1, true)
            val bean6 = ParameterBean("用户", 2, "用户", 1, 2, true)
            val beanlist = mutableListOf<ParameterBean>().apply {
                this.add(bean1)
                this.add(bean2)
                this.add(bean3)
                this.add(bean4)
                this.add(bean5)
                this.add(bean6)
            }
            Bs.instance.getParameterDao().insert(beanlist)
        }
    }


    fun initDa() {
        pool {
            //添加用户
//            var user = UserBean("admin", "管理员", 1, 1, "123456", true, "123", "123", System.currentTimeMillis(), System.currentTimeMillis(), "123", "123", "")
//            user.codeName = "001"
//            var userDao = Bs.instance.getUserDao()
//            userDao.insert(user)

            //添加药品
            val drugBean1 = DrugBean(
                "0001",
                0,
                "",
                "芬太尼",
                1,
                1,
                25.236f,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三",
                1
            )
            val drugBean2 = DrugBean(
                "0002",
                0,
                "",
                "芬太尼",
                2,
                1,
                3.825f,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三",
                1
            )
            val drugBean3 = DrugBean(
                "0003",
                0,
                "",
                "芬太尼",
                1,
                2,
                13.9f,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三",
                1
            )
            val drugBean4 = DrugBean(
                "0004",
                0,
                "",
                "芬太尼",
                2,
                2,
                13.9f,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                "张三",
                "张三",
                1
            )
            val drugDao = Bs.instance.getDrugDao()
            val drugList = mutableListOf<DrugBean>().apply {
                this.add(drugBean1)
                this.add(drugBean2)
                this.add(drugBean3)
                this.add(drugBean4)
            }
            drugDao.insert(drugList)
            val cabinetDao = Bs.instance.getCabinetDao()
            cabinetDao.insert(DatatFactory.createCabinet("01", "1号柜子"))
//            for (i in 1..3) {
//                DatatFactory.createCabinet(
//                    "0" + i,
//                    i.toString() + "号柜子"
//                )
//
//            }

//            val cabinetBean1 = CabinetBean(
//                "01",
//                "1号柜子",
//                0,
//                "",
//                "",
//                1,
//                1,
//                0,
//                0,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean9 = CabinetBean(
//                "02",
//                "2号柜子",
//                0,
//                "",
//                "",
//                1,
//                1,
//                0,
//                0,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean10 = CabinetBean(
//                "03",
//                "3号柜子",
//                0,
//                "",
//                "",
//                1,
//                1,
//                0,
//                0,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean11 = CabinetBean(
//                "04",
//                "4号柜子",
//                0,
//                "",
//                "",
//                1,
//                1,
//                0,
//                0,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean12 = CabinetBean(
//                "05",
//                "5号柜子",
//                0,
//                "",
//                "",
//                1,
//                1,
//                0,
//                0,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )


//            var cabinetBean2 = CabinetBean("02", "2号柜子", 1, "", "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")

//            val cabinetBean3 = CabinetBean(
//                "0101",
//                "1号抽屉",
//                2,
//                "0001",
//                "01",
//                1,
//                1,
//                9,
//                7,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean4 = CabinetBean(
//                "0102",
//                "2号抽屉",
//                2,
//                "0002",
//                "01",
//                1,
//                1,
//                9,
//                7,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean5 = CabinetBean(
//                "0103",
//                "3号抽屉",
//                2,
//                "0003",
//                "01",
//                1,
//                1,
//                9,
//                7,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean6 = CabinetBean(
//                "0104",
//                "4号抽屉",
//                2,
//                "0004",
//                "01",
//                1,
//                1,
//                9,
//                7,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean7 = CabinetBean(
//                "0105",
//                "5号抽屉",
//                2,
//                "0001",
//                "01",
//                1,
//                1,
//                9,
//                7,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            val cabinetBean8 = CabinetBean(
//                "0106",
//                "6号抽屉",
//                4,
//                "",
//                "01",
//                1,
//                1,
//                0,
//                0,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//
//            var cabinetBean9 = CabinetBean(
//                "0201",
//                "1号抽屉",
//                2,
//                "0001",
//                "02",
//                1,
//                1,
//                3,
//                5,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            var cabinetBean10 = CabinetBean(
//                "0202",
//                "2号抽屉",
//                2,
//                "0002",
//                "02",
//                1,
//                1,
//                3,
//                5,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            var cabinetBean11 = CabinetBean(
//                "0203",
//                "3号抽屉",
//                2,
//                "0003",
//                "02",
//                1,
//                1,
//                2,
//                7,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            var cabinetBean12 = CabinetBean(
//                "0204",
//                "4号抽屉",
//                2,
//                "0004",
//                "02",
//                1,
//                1,
//                2,
//                7,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            var cabinetBean13 = CabinetBean(
//                "0205",
//                "5号抽屉",
//                2,
//                "0001",
//                "02",
//                1,
//                1,
//                2,
//                4,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//            var cabinetBean14 = CabinetBean(
//                "0206",
//                "6号抽屉",
//                2,
//                "0001",
//                "02",
//                1,
//                1,
//                2,
//                4,
//                System.currentTimeMillis(),
//                System.currentTimeMillis(),
//                "张三",
//                "张三"
//            )
//
//            val cabinetDao = Bs.instance.getCabinetDao()
//            val cabinetList = mutableListOf<CabinetBean>().apply {
//                this.add(cabinetBean1)
//                this.add(cabinetBean3)
//                this.add(cabinetBean4)
//                this.add(cabinetBean5)
//                this.add(cabinetBean6)
//                this.add(cabinetBean7)
//                this.add(cabinetBean8)
//                this.add(cabinetBean9)
//                this.add(cabinetBean10)
//                this.add(cabinetBean11)
//                this.add(cabinetBean12)
////                this.add(cabinetBean2)
////                this.add(cabinetBean9)
////                this.add(cabinetBean10)
////                this.add(cabinetBean11)
////                this.add(cabinetBean12)
////                this.add(cabinetBean13)
////                this.add(cabinetBean14)
//            }
//            cabinetDao.insert(cabinetList)
            val count = cabinetDao.getCabinetCount()
            AppLOG.printMessage("list size____count__" + count)

            val addBillBean = AddBillBean(
                "202205100001",
                "001",
                "张三",
                "李四",
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                System.currentTimeMillis(),
                1,
                1
            )
            val addBillDao = Bs.instance.getAddBillDao()
            addBillDao.insert(addBillBean)


            val unaddBillBean1 = UnAddBillBean("202205100001", "001", "0001", "芬太尼", 1, 1, 2, 0)
            val unaddBillBean2 = UnAddBillBean("202205100001", "002", "0001", "芬太尼", 1, 1, 2, 0)
            val unaddBillDao = Bs.instance.getUnAddBillDao()
            val unaddBillDaoList = mutableListOf<UnAddBillBean>().apply {
                this.add(unaddBillBean1)
                this.add(unaddBillBean2)
            }
            unaddBillDao.insert(unaddBillDaoList)

            val detail1 = AddDetailBean(
                "202205100001",
                "01",
                "1号柜子",
                "0101",
                "1号抽屉",
                "0101001",
                "1号抽屉",
                "0001",
                System.currentTimeMillis(),
                1,
                "001",
                "2022/5/13",
                "万孚生物"
            )
            val detail2 = AddDetailBean(
                "202205100001",
                "01",
                "1号柜子",
                "0101",
                "1号抽屉",
                "0101002",
                "1号抽屉",
                "0001",
                System.currentTimeMillis(),
                1,
                "001",
                "2022/5/13",
                "万孚生物"
            )
            val addDetailDao = Bs.instance.getAddDetailDao()
            val addDetailList = mutableListOf<AddDetailBean>().apply {
                this.add(detail1)
                this.add(detail2)
            }
            addDetailDao.insertList(addDetailList)

            val data1 = DataBean(
                "11",
                "01",
                "0101",
                1,
                "0001",
                "1",
                1,
                "",
                "22",
                "22",
                "11",
                System.currentTimeMillis(),
                "1"
            )
            val data2 = DataBean(
                "11",
                "01",
                "0101",
                2,
                "0001",
                "1",
                1,
                "",
                "22",
                "22",
                "11",
                System.currentTimeMillis(),
                "1"
            )
            val data3 = DataBean(
                "11",
                "01",
                "0101",
                3,
                "0001",
                "1",
                1,
                "",
                "22",
                "22",
                "11",
                System.currentTimeMillis(),
                "1"
            )
            Bs.instance.getDataDao().insert(data1)
            Bs.instance.getDataDao().insert(data2)
            Bs.instance.getDataDao().insert(data3)

            var argumentList = mutableListOf<ArgumentBean>()
            val ar1 = ArgumentBean(WARNING_TEM_UP, 1, "10")
            val ar2 = ArgumentBean(WARNING_TEM_DOWN, 1, "30")
            val ar3 = ArgumentBean(WARNING_HUM_UP, 1, "20")
            val ar4 = ArgumentBean(WARNING_HUM_DOWN, 1, "50")
            val ar5 = ArgumentBean(WARNING_FUNCTION_TIMEOVER, 1, "300")
            argumentList.add(ar1)
            argumentList.add(ar2)
            argumentList.add(ar3)
            argumentList.add(ar4)
            argumentList.add(ar5)
            Bs.instance.getArgumentDao().insert(argumentList)
            val log1 = LogBean(0, "l1", "l1_conent", 1)
            val log2 = LogBean(1, "l2", "l1_conent", 1)
            Bs.instance.getLogDao().insert(log1)
            Bs.instance.getLogDao().insert(log2)
            val warningBean1 =
                WarnBillBean("", "", WARNING_TEM_LOW, "保持关注", 0, System.currentTimeMillis()).apply {
                    name = "李华"
                }
            val warningBean2 =
                WarnBillBean(
                    "",
                    "",
                    WARNING_TEM_OVER,
                    "定期巡查",
                    0,
                    System.currentTimeMillis()
                ).apply {
                    name = "李华"
                }
            Bs.instance.getWarningDao().insert(warningBean1)
            Bs.instance.getWarningDao().insert(warningBean2)

        }
    }

    fun createCabinetBean(cabinetCode: String, number: Int): CabinetBean {
        return CabinetBean(
            "010" + number,
            number.toString() + "号抽屉",
            4,
            "",
            cabinetCode,
            1,
            1,
            0,
            0,
            System.currentTimeMillis(),
            System.currentTimeMillis(),
            "张三",
            "张三"
        )
    }
}