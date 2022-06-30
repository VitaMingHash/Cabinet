package com.cannan.cabinet.view.time.day

/**
 * @author Ming
 * 2022/6/10
 *
 */



object TimeDayConstant {
    var list1 = mutableListOf<String>()
    var list2 = mutableListOf<String>()
    var list3 = mutableListOf<String>()

    init {
        list1.add("")
        list1.add("")
        list2.add("")
        list2.add("")
        list3.add("")
        list3.add("")
        for (index in 2020..2121) {
            list1.add(index.toString())
        }

        for (index in 1..12) {
            var time = ""
            time = if (index < 10) {
                "0${index}"
            } else {
                index.toString()
            }
            list2.add(time)
        }

        for (index in 1..31) {
            var time = ""
            time = if (index < 10) {
                "0${index}"
            } else {
                index.toString()
            }
            list3.add(time)
        }
        list1.add("")
        list1.add("")
        list2.add("")
        list2.add("")
        list3.add("")
        list3.add("")
    }

}