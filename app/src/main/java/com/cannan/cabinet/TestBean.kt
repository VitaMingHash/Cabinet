package com.cannan.cabinet

import com.cannan.cabinet.view.multisteList.BaseMultisteBean

/**
 * @author Ming
 * 2022/5/7
 *
 */
class TestBean<ChildBean>(name:String, age:Int) : BaseMultisteBean<ChildBean>() {
    val name = name
    val age = age
}