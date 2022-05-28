package com.cannan.cabinet.room.test

import androidx.room.*

/**
 * @author Ming
 * 2022/5/6
 *
 */
@Entity(tableName = "Test", indices = [Index(value = ["name"], unique = false)])
data class Test(
        @ColumnInfo(name = "age")
        var age: Int,
        @ColumnInfo(name = "name")
        var name: String?,
        @Embedded(prefix = "address")
        var address: T2
) {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    var id: Int = 0

    override fun toString(): String {
        return "Test(age=$age, name=$name, address=$address, id=$id)"
    }

}
