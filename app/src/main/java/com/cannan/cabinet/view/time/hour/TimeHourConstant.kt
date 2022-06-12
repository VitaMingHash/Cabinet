package com.cannan.cabinet.view.time.hour

/**
 * @author Ming
 * 2022/6/10
 *
 */



object TimeHourConstant {
    var list1 = mutableListOf<String>()
    var list2 = mutableListOf<String>()

    init {
        for (index in 1..23) {
            var time = ""
            time = if (index < 10) {
                "0${index}"
            } else {
                index.toString()
            }
            list1.add(time)
        }
        list1.add("")
        list1.add("")
        for (index in 1..59) {
            var time = ""
            time = if (index < 10) {
                "0${index}"
            } else {
                index.toString()
            }
            list2.add(time)
        }
        list2.add("")
        list2.add("")
    }

}