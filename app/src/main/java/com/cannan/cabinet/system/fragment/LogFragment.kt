package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.BaseAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.*
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.system.adapter.LogFragmentAdapter
import com.cannan.cabinet.view.LineItemDecoration
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_parameter.*

class LogFragment : BasePageFragment() {
    lateinit var mRecyclerView: RecyclerView
    var mLogAdapter: LogFragmentAdapter? = null
    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        val nav_view: View = view.findViewById(R.id.log_nav_container)
        nav_view.visibility = View.VISIBLE
        mRecyclerView = view.findViewById(R.id.params_rlv)
    }


    override fun initData() {
        pool {

            val dao = Bs.instance.getLogDao()
            mToalSize = dao.getLogCount()
            if (mToalSize > 0) {
                mMaxPageNum = getMaxPage(USER_LOG_PAGE_COUNT)
                AppLOG.printMessage("toalSzie__" + mToalSize + "__maxPageNum__" + mMaxPageNum)
                MainLooper.runOnUiThread {
                    if (isInit) {
                        isInit = false
                        mPageNum = 1
                    }
                    showPage(mPageNum)
                    initSwitchPage()
                }

            }


        }
    }

//    override fun initData() {
//        pool {
//            val list = Bs.instance.getLogDao().getAllLog()
//
//            MainLooper.runOnUiThread {
//                mRecyclerView.addItemDecoration(LineItemDecoration())
//                if (mLogAdapter == null) {
//                    mLogAdapter = LogFragmentAdapter(list)
//                    mRecyclerView.adapter = mLogAdapter
//                } else {
//                    mLogAdapter!!.updateItems(list)
//                }
//
//
//            }
//
//
//        }
//
//
//    }

    override fun showPage(pageNum: Int) {

        if (mMaxPageNum >= pageNum) {
            pool {
                val currentPageUsers = Bs.instance.getLogDao().getAllLogByPage(pageNum)
                MainLooper.runOnUiThread {
                    mRecyclerView.addItemDecoration(LineItemDecoration())
                    if (mLogAdapter == null) {
                        mLogAdapter = LogFragmentAdapter(currentPageUsers.toMutableList())
                        mRecyclerView.adapter = mLogAdapter
                    } else {
                        mLogAdapter!!.updateItems(currentPageUsers.toMutableList())
                    }
                }
            }

        }


    }
}