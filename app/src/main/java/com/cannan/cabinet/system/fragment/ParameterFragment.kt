package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.*
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.system.adapter.ParameterFragmentAdapter
import com.cannan.cabinet.system.adapter.WarnFragmentAdapter
import com.cannan.cabinet.view.LineItemDecoration
import com.cannan.cabinet.window.ParamQueryPopupView
import com.cannan.lib.clickSingle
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
            pool {
                val currentPageUsers = Bs.instance.getArgumentDao().getAllParamByPage(pageNum)
                MainLooper.runOnUiThread {
                    if (mParamAdapter == null) {
                        params_rlv.addItemDecoration(LineItemDecoration())
                        mParamAdapter = ParameterFragmentAdapter()
                        params_rlv.adapter = mParamAdapter
                    }
                    mParamAdapter?.setData(currentPageUsers.toMutableList())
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