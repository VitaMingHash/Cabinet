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
class UnPickBillAll (
        @Embedded
        val billBean: PickBillBean,

        @Relation(
                parentColumn = "pickBillCode",
                entityColumn = "pickBillCode"
        )
        val detailList: List<UnPickBillBean>,
):Serializable{
        override fun toString(): String {
                return "PickBillBean(billBean=$billBean, detailList=$detailList)"
        }
}