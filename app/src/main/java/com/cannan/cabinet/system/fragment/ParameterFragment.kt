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
        EventBus.getDefault().register(this)
        add_param_tv.visibility = View.VISIBLE
        add_param_tv.setOnClickListener {
            PopManager.showEditPop(EditParamPopupView(it.context, null))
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
//        params_query_edit.setText(Html.fromHtml("已经选择<font color='#297FF9'>"+12 + "</font>项条件", Html.FROM_HTML_MODE_LEGACY))
    }


    override fun onDestroyView() {
        EventBus.getDefault().unregister(this)
        super.onDestroyView()
    }


    override fun initData() {
        adapter = ParameterFragmentAdapter()
        params_rlv.adapter = adapter
        getData()
    }


    private fun getData() {
        pool {
            val personList = Bs.instance.getParameterDao().getAll()

            MainLooper.runOnUiThread {
                adapter.setData(personList.toMutableList())
            }
        }
    }


}