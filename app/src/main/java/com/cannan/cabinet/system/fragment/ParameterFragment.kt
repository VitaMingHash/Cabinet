package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.util.Log
import android.view.View
import com.cannan.cabinet.*
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.room.bean.ArgumentBean
import com.cannan.cabinet.system.adapter.ParameterFragmentAdapter
import com.cannan.cabinet.system.adapter.WarnFragmentAdapter
import com.cannan.cabinet.view.LineItemDecoration
import com.cannan.cabinet.window.ParamQueryPopupView
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.enums.PopupPosition
import kotlinx.android.synthetic.main.fragment_parameter.*
import kotlinx.android.synthetic.main.layout_system_param_nav.*

/**
 * @author Ming
 * 2022/5/18
 *
 */
class ParameterFragment : BasePageFragment() {
    var adapterList = mutableListOf<String>()
    var mParamAdapter: ParameterFragmentAdapter? = null
    var clicked = ""
    var queryPopupView: ParamQueryPopupView? = null

    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        parameter_nav_container.visibility = View.VISIBLE
        params_query_edit.clickSingle {
            if (queryPopupView == null) {
                queryPopupView = ParamQueryPopupView(params_query_edit.context)
                XPopup.Builder(params_query_edit.context).atView(params_query_edit)
                    .popupPosition(PopupPosition.Bottom)
                    .asCustom(queryPopupView)
                    .show()
            } else {
                queryPopupView?.show()
            }
        }
    }

//    override fun initData() {
//        mParamAdapter = ParameterFragmentAdapter()
//        params_rlv.addItemDecoration(LineItemDecoration())
//        params_rlv.adapter = mParamAdapter
//        getData()
//    }


//    private fun getData() {
//        pool {
//            val paramList = Bs.instance.getArgumentDao().getAll().toMutableList()
//            MainLooper.runOnUiThread {
//                mParamAdapter.setData(paramList)
//            }
//        }
//    }

    override fun showPage(pageNum: Int) {
        if (mMaxPageNum >= pageNum) {
            adapterList.add("温度控制")
            adapterList.add("大门未关报警(秒)")
            adapterList.add("温度监控")
            adapterList.add("湿度监控")
            adapterList.add("操作超时")
            adapterList.add("药品效期报警")
            adapterList.add("药品过期报警")
            adapterList.add("公司名称")
            adapterList.add("售后电话")
            adapterList.add("视频信息")
            adapterList.add("回收上限")
            Bs.instance.getArgumentDao().getAllLive().observe(this) {
                var map = mutableMapOf<String, ArgumentBean>()
                it.forEach {
                    map[it.key] = it
                }
                MainLooper.runOnUiThread {
                    if (mParamAdapter == null) {
                        params_rlv.addItemDecoration(LineItemDecoration())
                        mParamAdapter = ParameterFragmentAdapter(activity as MainActivity, map)
                        params_rlv.adapter = mParamAdapter
                    }
                    mParamAdapter?.setData(adapterList)
                }
            }
        }
    }

    override fun initData() {
        pool {
            mToalSize = Bs.instance.getArgumentDao().getParamCount()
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

}