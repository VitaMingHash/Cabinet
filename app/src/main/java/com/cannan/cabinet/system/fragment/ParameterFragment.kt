package com.cannan.cabinet.system.fragment

import android.app.AlertDialog
import android.os.Bundle
import android.text.Html
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.Constant
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.system.adapter.ParameterFragmentAdapter
import com.cannan.cabinet.view.LineItemDecoration
import com.cannan.cabinet.window.EditParamPopupView
import com.cannan.cabinet.window.ParamQueryPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.px
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.view.bubblewindow.BubbleWindow
import com.cannan.lib.view.bubblewindow.Direction
import com.cannan.lib.view.bubblewindow.itemview.TextItemView
import com.lxj.xpopup.XPopup
import com.lxj.xpopup.enums.PopupPosition
import kotlinx.android.synthetic.main.fragment_parameter.*
import kotlinx.android.synthetic.main.layout_system_param_nav.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

/**
 * @author Ming
 * 2022/5/18
 *
 */
class ParameterFragment : BaseFragment() {
    lateinit var adapter: ParameterFragmentAdapter
    var clicked = ""
    var queryPopupView: ParamQueryPopupView? = null

    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        add_param_tv.visibility = View.VISIBLE
        add_param_tv.setOnClickListener {
            PopManager.showEditPop(EditParamPopupView(it.context).apply {
                setArgumentBean(null)
            })
        }
        parameter_nav_container.visibility = View.VISIBLE
        params_query_edit.setOnClickListener {
            if (queryPopupView == null) {
                queryPopupView = ParamQueryPopupView(it.context)
                XPopup.Builder(it.context).atView(it)
                        .popupPosition(PopupPosition.Bottom)
                        .asCustom(queryPopupView)
                        .show()
            } else {
                queryPopupView?.show()
            }

        }
    }

    override fun initData() {
        adapter = ParameterFragmentAdapter()
        params_rlv.addItemDecoration(LineItemDecoration())
        params_rlv.adapter = adapter
        getData()
    }


    private fun getData() {
        pool {
            val paramList = Bs.instance.getArgumentDao().getAll().toMutableList()
            MainLooper.runOnUiThread {
                adapter.setData(paramList)
            }
        }
    }


}