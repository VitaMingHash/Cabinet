package com.cannan.cabinet.room.test

import androidx.room.Embedded
import androidx.room.Relation

/**
 * @author Ming
 * 2022/5/9
 *
 */
class TAll(
        @Embedded val t1: Test,
        @Relation(
                parentColumn = "name",
                entityColumn = "name"
        )
        val test3: List<Test3>
) {
    override fun toString(): String {
        return "TAll(t1=$t1, test3=$test3)"
    }
}

