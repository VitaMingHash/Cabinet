package com.cannan.cabinet.room.bean

import androidx.room.Embedded
import androidx.room.Relation
import com.cannan.cabinet.room.test.Test
import com.cannan.cabinet.room.test.Test3

/**
 * @author Ming
 * 2022/5/10
 *
 */
class AddBillAll2(
        @Embedded
        val billDetail: AddDetailBean,

        @Relation(
                parentColumn = "drugCode",
                entityColumn = "drugCode"
        )
        val drugBean: DrugBean


)