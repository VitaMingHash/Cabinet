package com.cannan.cabinet.main

import android.content.Intent
import android.util.Base64
import com.cannan.cabinet.*
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.framework.BaseActivity
import com.zkteco.android.biometric.module.fingerprintreader.ZKFingerService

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
        var list = mutableListOf<String>().apply {
            this.add("支")
            this.add("盒")
            this.add("西林")
            this.add("安瓿")
            this.add("管理员")
            this.add("用户")
        }
        var parameters = Bs.instance.getParameterDao().getFind(list)
        if (parameters.size == 6) {
            return
        } else {
            initDa()
            var bean1 = ParameterBean("支", 1, "支", 3, 1, true)
            var bean2 = ParameterBean("盒", 2, "盒", 3, 2, true)

            var bean3 = ParameterBean("西林", 1, "盒", 2, 1, true)
            var bean4 = ParameterBean("安瓿", 2, "盒", 2, 2, true)

            var bean5 = ParameterBean("管理员", 1, "管理员", 1, 1, true)
            var bean6 = ParameterBean("用户", 2, "用户", 1, 2, true)
            var beanlist = mutableListOf<ParameterBean>().apply {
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
//            var user = UserBean("zhangsan", "张三", 1, 1, "11", true, "123", "123", System.currentTimeMillis(), System.currentTimeMillis(), "123", "123")
//            user.codeName = "001"
//            var userDao = Bs.instance.getUserDao()
//            userDao.insert(user)

            //添加药品
            var drugBean1 = DrugBean("0001", "芬太尼", 1, 1, 25.236f, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三", 1)
            var drugBean2 = DrugBean("0002", "芬太尼", 2, 1, 3.825f, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三", 1)
            var drugBean3 = DrugBean("0003", "芬太尼", 1, 2, 13.9f, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三", 1)
            var drugBean4 = DrugBean("0004", "芬太尼", 2, 2, 13.9f, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三", 1)
            var drugDao = Bs.instance.getDrugDao()
            var drugList = mutableListOf<DrugBean>().apply {
                this.add(drugBean1)
                this.add(drugBean2)
                this.add(drugBean3)
                this.add(drugBean4)
            }
            drugDao.insert(drugList)


            var cabinetBean1 = CabinetBean("01", "1号柜子", 0, "", "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean2 = CabinetBean("02", "2号柜子", 1, "", "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")

            var cabinetBean3 = CabinetBean("0101", "1号抽屉", 2, "0004", "01", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean4 = CabinetBean("0102", "2号抽屉", 2, "0002", "01", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean5 = CabinetBean("0103", "3号抽屉", 2, "0003", "01", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean6 = CabinetBean("0104", "4号抽屉", 2, "0004", "01", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean7 = CabinetBean("0105", "5号抽屉", 2, "0001", "01", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean8 = CabinetBean("0106", "6号抽屉", 4, "0004", "01", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")

//            var cabinetBean9 = CabinetBean("0201", "1号抽屉", 2, "0001", "02", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean10 = CabinetBean("0202", "2号抽屉", 2, "0002", "02", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean11 = CabinetBean("0203", "3号抽屉", 2, "0003", "02", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean12 = CabinetBean("0204", "4号抽屉", 2, "0004", "02", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean13 = CabinetBean("0205", "5号抽屉", 2, "0001", "02", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean14 = CabinetBean("0206", "6号抽屉", 2, "0001", "02", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")

            var cabinetDao = Bs.instance.getCabinetDao()
            var cabinetList = mutableListOf<CabinetBean>().apply {
                this.add(cabinetBean1)
                this.add(cabinetBean3)
                this.add(cabinetBean4)
                this.add(cabinetBean5)
                this.add(cabinetBean6)
                this.add(cabinetBean7)
                this.add(cabinetBean8)

//                this.add(cabinetBean2)
//                this.add(cabinetBean9)
//                this.add(cabinetBean10)
//                this.add(cabinetBean11)
//                this.add(cabinetBean12)
//                this.add(cabinetBean13)
//                this.add(cabinetBean14)
            }
            cabinetDao.insert(cabinetList)


            var addBillBean = AddBillBean("202205100001", "001", "张三", "李四", System.currentTimeMillis(), System.currentTimeMillis(), System.currentTimeMillis(), 1, 1)
            var addBillDao = Bs.instance.getAddBillDao()
            addBillDao.insert(addBillBean)


            var unaddBillBean1 = UnAddBillBean("202205100001", "001", "0001", "芬太尼", 1, 1, 2, 0)
            var unaddBillBean2 = UnAddBillBean("202205100001", "002", "0001", "芬太尼", 1, 1, 2, 0)
            var unaddBillDao = Bs.instance.getUnAddBillDao()
            var unaddBillDaoList = mutableListOf<UnAddBillBean>().apply {
                this.add(unaddBillBean1)
                this.add(unaddBillBean2)
            }
            unaddBillDao.insert(unaddBillDaoList)

            var detail1 = AddDetailBean("202205100001", "01", "1号柜子", "0101", "1号抽屉", "0101001", "1号抽屉", "0001", System.currentTimeMillis(), 1, "001", "2022/5/13", "万孚生物")
            var detail2 = AddDetailBean("202205100001", "01", "1号柜子", "0101", "1号抽屉", "0101002", "1号抽屉", "0001", System.currentTimeMillis(), 1, "001", "2022/5/13", "万孚生物")
            var addDetailDao = Bs.instance.getAddDetailDao()
            var addDetailList = mutableListOf<AddDetailBean>().apply {
                this.add(detail1)
                this.add(detail2)
            }
            addDetailDao.insertList(addDetailList)

        }
    }
}