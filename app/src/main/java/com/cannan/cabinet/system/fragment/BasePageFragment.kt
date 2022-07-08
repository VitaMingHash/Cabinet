package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseFragment
import kotlinx.android.synthetic.main.layout_page_switch.*

abstract class BasePageFragment : BaseFragment() {
    var mPageNum = 1
    var mMaxPageNum = mPageNum
    var mToalSize = 0
    var isInit = true

    override fun initView(view: View, savedInstanceState: Bundle?) {
        switch_page_pre.clickSingle{
            listener(switch_page_pre)
        }
        switch_page_next.clickSingle{
            listener(switch_page_next)
        }
    }

    private fun listener(v: View){
        if (v == switch_page_next) {
            mPageNum++

            showPage(mPageNum)
        } else {
            mPageNum--
            showPage(mPageNum)

        }
        if (mPageNum > 1) {
            switch_page_pre.visibility = View.VISIBLE
        } else {
            switch_page_pre.visibility = View.GONE
        }
        if (mPageNum == mMaxPageNum) {
            switch_page_next.visibility = View.GONE
        } else {
            switch_page_next.visibility = View.VISIBLE
        }
    }

    fun initSwitchPage() {
        switch_page_pre.visibility = if (mPageNum > 1) View.VISIBLE else View.GONE
        switch_page_next.visibility = if (mPageNum < mMaxPageNum) View.VISIBLE else View.GONE
    }

    abstract fun showPage(pageNum: Int)

    fun getMaxPage(count: Int) =
        if (mToalSize % count > 0) mToalSize / count + 1 else mToalSize / count

}