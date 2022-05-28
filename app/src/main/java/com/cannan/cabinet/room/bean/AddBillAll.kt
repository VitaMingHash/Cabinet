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
class AddBillAll (
        @Embedded
        val billBean: AddBillBean,

        @Relation(
                parentColumn = "addBillCode",
                entityColumn = "addBillCode"
        )
        val detailList: List<AddDetailBean>,
):Serializable{
        override fun toString(): String {
                return "AddBillAll(billBean=$billBean, detailList=$detailList)"
        }
}