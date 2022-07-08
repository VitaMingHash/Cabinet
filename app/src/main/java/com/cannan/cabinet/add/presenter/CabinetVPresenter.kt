package com.cannan.cabinet.add.presenter

import com.cannan.cabinet.pool
import com.cannan.cabinet.Bs
import com.cannan.cabinet.room.bean.*
import com.cannan.lib.framework.vp.BaseVPresenter


/**
 * @author Ming
 * 2022/5/10
 * 计算药柜Presenter
 */
class CabinetVPresenter : BaseVPresenter() {

    fun measureDrawer() {
        pool {
            val dao = Bs.instance.getPutMsgDao()
            val bean1 = PutMsgBean("00101", "2022/5/11", "万孚生物", "00001", System.currentTimeMillis())
            val bean2 = PutMsgBean("00222", "2022/5/12", "万孚生物", "00001", System.currentTimeMillis())
            val bean3 = PutMsgBean("00303", "2022/5/13", "万孚生物", "00001", System.currentTimeMillis())
            dao.insert(bean1)
            dao.insert(bean2)
            dao.insert(bean3)
        }
    }

    fun initDa() {
        pool {
            //添加用户
            var user = UserBean("zhangsan", "张三", 1, 1, "11", true, "123", "123", System.currentTimeMillis(), System.currentTimeMillis(), "123", "123","")
            var userDao = Bs.instance.getUserDao()
            userDao.insert(user)

            //添加药品
            var drugBean1 = DrugBean("0001", 0, "", "芬太尼", 1, 1, 25.236f, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三", 1)
            var drugBean2 = DrugBean("0002", 0, "", "芬太尼", 2, 1, 3.825f, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三", 1)
            var drugBean3 = DrugBean("0003", 0, "", "芬太尼", 1, 2, 13.9f, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三", 1)
            var drugBean4 = DrugBean("0004", 0, "", "芬太尼", 2, 2, 13.9f, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三", 1)
            var drugDao = Bs.instance.getDrugDao()
            var drugList = mutableListOf<DrugBean>().apply {
                this.add(drugBean1)
                this.add(drugBean2)
                this.add(drugBean3)
                this.add(drugBean4)
            }
            drugDao.insert(drugList)


            var cabinetBean1 = CabinetBean("01", "1号柜子", 0, "", "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean2 = CabinetBean("02", "2号柜子", 1, "", "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")

            var cabinetBean3 = CabinetBean("0101", "1号抽屉", 2, "0001", "01", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean4 = CabinetBean("0102", "2号抽屉", 2, "0002", "01", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean5 = CabinetBean("0103", "3号抽屉", 2, "0003", "01", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean6 = CabinetBean("0104", "4号抽屉", 2, "0004", "01", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean7 = CabinetBean("0105", "5号抽屉", 2, "0001", "01", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean8 = CabinetBean("0106", "6号抽屉", 2, "0002", "01", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")

            var cabinetBean9 = CabinetBean("0201", "1号抽屉", 2, "0001", "02", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean10 = CabinetBean("0202", "2号抽屉", 2, "0002", "02", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean11 = CabinetBean("0203", "3号抽屉", 2, "0003", "02", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean12 = CabinetBean("0204", "4号抽屉", 2, "0004", "02", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean13 = CabinetBean("0205", "5号抽屉", 2, "0001", "02", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            var cabinetBean14 = CabinetBean("0206", "6号抽屉", 2, "0002", "02", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")

            var cabinetDao = Bs.instance.getCabinetDao()
            var cabinetList = mutableListOf<CabinetBean>().apply {
                this.add(cabinetBean1)
                this.add(cabinetBean2)
                this.add(cabinetBean3)
                this.add(cabinetBean4)
                this.add(cabinetBean5)
                this.add(cabinetBean6)
                this.add(cabinetBean7)
                this.add(cabinetBean8)
                this.add(cabinetBean9)
                this.add(cabinetBean10)
                this.add(cabinetBean11)
                this.add(cabinetBean12)
                this.add(cabinetBean13)
                this.add(cabinetBean14)
            }
            cabinetDao.insert(cabinetList)
        }
    }

    fun addUser() {
        pool {
//            var user = UserBean("zhangsan", "张三", "00001", 1, 1, "123", "123", "123", System.currentTimeMillis(), System.currentTimeMillis(), "123", "123")
//            var dao = Bs.instance.getUserDao()
//            dao.insert(user)
        }
    }

    /**
     * 西林瓶
     * 安瓿瓶
     * 盒装
     */
    fun addDrug() {
        pool {

        }
    }

    /**
     * 1个主柜 2个光感 2个称重 1个回收
     * 1个副柜
     */
    fun addCabinet() {
        pool {
//            var cabinetBean1 = CabinetBean("01", "1号柜子", 0, "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean2 = CabinetBean("02", "2号柜子", 1, "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean3 = CabinetBean("0101", "1号抽屉", 2, "01", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean4 = CabinetBean("0102", "2号抽屉", 2, "01", 1, 1, 3, 5, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean5 = CabinetBean("0103", "3号抽屉", 2, "01", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean6 = CabinetBean("0104", "4号抽屉", 2, "01", 1, 1, 2, 7, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//            var cabinetBean7 = CabinetBean("0201", "1号抽屉", 3, "02", 1, 1, 2, 4, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
//
//            var dao = Bs.instance.getCabinetDao()
//            dao.insert(cabinetBean1)
//            dao.insert(cabinetBean2)
//            dao.insert(cabinetBean3)
//            dao.insert(cabinetBean4)
//            dao.insert(cabinetBean5)
//            dao.insert(cabinetBean6)
//            dao.insert(cabinetBean7)
        }
    }


    /**
     * 增加加药记录
     */
    fun addBill() {
        pool {
            var bean1 = AddBillBean("202205100001", "00001", "张三", "李四", System.currentTimeMillis(), System.currentTimeMillis(), System.currentTimeMillis(), 1, 1)
            var bean2 = AddBillBean("202205100002", "00001", "张三", "李四", System.currentTimeMillis(), System.currentTimeMillis(), System.currentTimeMillis(), 1, 1)
            var dao = Bs.instance.getAddBillDao()
            dao.insert(bean1)
            dao.insert(bean2)
        }
    }

    fun addBillDetail() {
        pool {
            var bean1 = AddDetailBean("202205100001", "01", "1号柜子", "0101", "1号抽屉", "0101001", "1号抽屉", "0001", System.currentTimeMillis(), 1, "001", "2022/5/13", "万孚生物")
            var bean2 = AddDetailBean("202205100001", "01", "1号柜子", "0101", "1号抽屉", "0101002", "2号抽屉", "0001", System.currentTimeMillis(), 1, "001", "2022/5/13", "万孚生物")
            var bean3 = AddDetailBean("202205100002", "01", "1号柜子", "0101", "1号抽屉", "0101003", "3号抽屉", "0001", System.currentTimeMillis(), 1, "001", "2022/5/13", "万孚生物")
            var bean4 = AddDetailBean("202205100002", "01", "1号柜子", "0101", "1号抽屉", "0101004", "4号抽屉", "0001", System.currentTimeMillis(), 1, "001", "2022/5/13", "万孚生物")
            var bean5 = AddDetailBean("202205100002", "01", "1号柜子", "0101", "1号抽屉", "0101005", "5号抽屉", "0001", System.currentTimeMillis(), 1, "001", "2022/5/13", "万孚生物")
            var dao = Bs.instance.getAddDetailDao()
            dao.insert(bean1)
            dao.insert(bean2)
            dao.insert(bean3)
            dao.insert(bean4)
            dao.insert(bean5)
        }
    }
}