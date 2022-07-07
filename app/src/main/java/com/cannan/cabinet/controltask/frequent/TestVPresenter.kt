package com.cannan.cabinet.controltask.frequent

import com.cannan.lib.framework.BaseMVPresenter
import com.cannan.lib.framework.BaseVPresenter

/**
 * @author Ming
 * 2022/7/7
 *
 */
class TestVPresenter: BaseMVPresenter<TestModel>() {


    fun test():String{
       return model?.returnTest().toString()
    }
}