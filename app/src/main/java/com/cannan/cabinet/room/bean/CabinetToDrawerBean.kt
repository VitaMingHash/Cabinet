package com.cannan.cabinet.room.bean

import android.os.Parcelable
import androidx.room.Embedded
import androidx.room.Relation
import com.cannan.cabinet.room.test.Test
import com.cannan.cabinet.room.test.Test3
import java.io.Serializable

/**
 * @author Ming
 * 2022/5/10
 *
 */
class CabinetToDrawerBean (
        @Embedded
        val cabinetBean: CabinetBean,

        @Relation(
                parentColumn = "deviceCode",
                entityColumn = "paramCode"
        )
        val drawerList: List<CabinetBean>,
):Serializable{
        override fun toString(): String {
                return "CabinetToDrawerBean(cabinetBean=$cabinetBean, drawerBean=$drawerList)"
        }
}