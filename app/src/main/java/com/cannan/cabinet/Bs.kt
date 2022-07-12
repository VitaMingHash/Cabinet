package com.cannan.cabinet

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.cannan.cabinet.room.bean.*
import com.cannan.cabinet.room.dao.*
import com.cannan.cabinet.room.test.Test
import com.cannan.cabinet.room.test.Test3
import com.cannan.lib.threadpool.Pool

/**
 * @author Ming
 * 2022/5/6
 *
 */
@Database(
    entities = [CrashBean::class, TrackBean::class, ForbiddenGridBean::class, CheckDrugBean::class, ArgumentBean::class, WarnBillBean::class, ParameterBean::class, UnPickBillBean::class, PickBillBean::class, PickDetailBean::class, PutMsgBean::class, Test::class, Test3::class, UnAddBillBean::class, CabinetBean::class, DrugBean::class, UserBean::class, DataBean::class, AddBillBean::class, AddDetailBean::class, LogBean::class],
    version = 1,
    exportSchema = false
)
abstract class Bs : RoomDatabase() {
    abstract fun getTestDao(): TestDao
    abstract fun getCabinetDao(): CabinetDao
    abstract fun getDrugDao(): DrugDao
    abstract fun getUserDao(): UserDao
    abstract fun getAddBillDao(): AddBillDao
    abstract fun getUnAddBillDao(): UnAddBillDao
    abstract fun getAddDetailDao(): AddDetailDao
    abstract fun getPickDetailDao(): PickDetailDao
    abstract fun getDataDao(): DataDao
    abstract fun getPutMsgDao(): PutMsgDao
    abstract fun getUnPickBillDao(): UnPickBillDao
    abstract fun getPickBillDao(): PickBillDao
    abstract fun getParameterDao(): ParameterDao
    abstract fun getWarningDao(): WarningDao
    abstract fun getArgumentDao(): ArgumentDao
    abstract fun getCheckDrugDao(): CheckDrugDao
    abstract fun getForbiddenGridDao(): ForbiddenGridDao
    abstract fun getLogDao(): LogDao
    abstract fun getTrackDao(): TrackDao
    abstract fun getCrashDao(): CrashDao

    companion object {
        val instance = getInstance.INSTANCE
    }

    private object getInstance {
        val INSTANCE: Bs = Room.databaseBuilder(
            MyApplication.instance,
            Bs::class.java,
            "DY.db"
        )
            .setTransactionExecutor(Pool.instance.initFixedPool())
            .setQueryExecutor(Pool.instance.initFixedPool())
            .build()
    }

}