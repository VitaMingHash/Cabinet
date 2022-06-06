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
            PopManager.showEditPop(EditParamPopupView(it.context))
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
        params_query_edit.setText(Html.fromHtml("已经选择<font color='#297FF9'>" + "</font>项条件", Html.FROM_HTML_MODE_LEGACY))
    }

    override fun initData() {
        adapter = ParameterFragmentAdapter()
        params_rlv.adapter = adapter
        getData()
    }


    private fun createDialog() {
        var builder = AlertDialog.Builder(activity, R.style.dialog_style)
        var dialog: AlertDialog = builder.create()
        var view = View.inflate(activity, R.layout.dialog_system_parameter_add, null)
        var ll = view?.findViewById<LinearLayout>(R.id.dialog_ll)
        var key = view?.findViewById<EditText>(R.id.key)
        var order = view?.findViewById<EditText>(R.id.order)
        var value = view?.findViewById<EditText>(R.id.value)
        var remark = view?.findViewById<EditText>(R.id.remark)
        var type = view?.findViewById<TextView>(R.id.type)
        var dialog_first_btn = view?.findViewById<TextView>(R.id.dialog_first_btn)
        var dialog_second_btn = view?.findViewById<TextView>(R.id.dialog_second_btn)
        type?.setOnClickListener {
            createBubble(type)
        }
        dialog_first_btn?.setOnClickListener {
            dialog.dismiss()
        }
        dialog_second_btn?.setOnClickListener {
            var parameterBean = ParameterBean(key?.text.toString(), value?.text.toString().toInt(), remark?.text.toString(), Constant.getPostType().get(type?.text.toString())!!, order?.text.toString().toInt(), true)
            dialog.dismiss()
            pool {
                Bs.instance.getParameterDao().insert(parameterBean)
                getData()
            }
        }
        dialog?.setView(view)
        dialog.show()
        var lp = ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = 300.px
        lp.height = 260.px
        ll.layoutParams = lp
    }

    private fun createBubble(v: TextView) {
        BubbleWindow.Builder(activity)
                .apply {
                    Constant.getPostType().forEach {
                        this.setItemView(TextItemView(activity, it.key, it.key))
                    }
                }
                .setOnItemClick { tag, i, bubbleWindow ->
                    clicked = tag
                    v.text = tag
                    bubbleWindow.dismiss()
                }
                .setDirection(Direction.TOP)
                .build()
                .show(v)
    }

    private fun getData() {
        pool {
            var personList = Bs.instance.getParameterDao().getAll()

            MainLooper.runOnUiThread {
                adapter.setData(personList.toMutableList())
            }
        }
    }


}