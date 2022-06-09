package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.lib.framework.BaseFragment
import kotlinx.android.synthetic.main.layout_page_switch.*

abstract class BasePageFragment : BaseFragment() {
    var mPageNum = 1
    var mMaxPageNum = mPageNum
    var mToalSize = 0

    override fun initView(view: View, savedInstanceState: Bundle?) {
        switch_page_pre.setOnClickListener(switchPageListener)
        switch_page_next.setOnClickListener(switchPageListener)


    }

    private val switchPageListener = View.OnClickListener { v ->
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
            switch_page_pre.visibility = View.INVISIBLE
        }
        if (mPageNum == mMaxPageNum) {
            switch_page_next.visibility = View.INVISIBLE
        } else {
            switch_page_next.visibility = View.VISIBLE
        }
    }

    fun initSwitchPage() {
        switch_page_pre.visibility = View.INVISIBLE
        switch_page_next.visibility = if (mMaxPageNum > 1) View.VISIBLE else View.INVISIBLE
    }

    abstract fun showPage(pageNum: Int)

    fun getMaxPage(count: Int) =
            if (mToalSize % count > 0) mToalSize / count + 1 else mToalSize / count

}