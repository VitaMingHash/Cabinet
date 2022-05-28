package com.cannan.cabinet.system.fragment

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.system.adapter.DrugFragmentAdapter
import com.cannan.cabinet.system.adapter.ParameterFragmentAdapter
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.px
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.view.bubblewindow.BubbleWindow
import com.cannan.lib.view.bubblewindow.Direction
import com.cannan.lib.view.bubblewindow.itemview.TextItemView
import kotlinx.android.synthetic.main.fragment_parameter.*

/**
 * @author Ming
 * 2022/5/18
 *
 */
class DrugFragment : BaseFragment() {
    lateinit var adapter: DrugFragmentAdapter
    var parameterData = ParameterData()

    override fun getLayoutId(): Int {
        return R.layout.fragment_drug
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        add.setOnClickListener {
            createDialog()
        }
    }

    override fun initData() {
        recyclerview.layoutManager = LinearLayoutManager(activity)
        adapter = DrugFragmentAdapter()
        recyclerview.adapter = adapter

        getData()
    }

    private fun createDialog() {
        var builder = AlertDialog.Builder(activity, R.style.dialog_style)
        var dialog: AlertDialog = builder.create()
        var view = View.inflate(activity, R.layout.dialog_drug_add, null)
        var ll = view?.findViewById<LinearLayout>(R.id.dialog_ll)
        var key = view?.findViewById<EditText>(R.id.key)
        var code = view?.findViewById<EditText>(R.id.code)
        var name = view?.findViewById<EditText>(R.id.name)
        var kind = view?.findViewById<TextView>(R.id.kind)
        var weight = view?.findViewById<EditText>(R.id.weight)
        var unit = view?.findViewById<TextView>(R.id.unit)
        var dialog_first_btn = view?.findViewById<TextView>(R.id.dialog_first_btn)
        var dialog_second_btn = view?.findViewById<TextView>(R.id.dialog_second_btn)
        kind?.setOnClickListener {
            createKindBubble(kind)
        }
        unit?.setOnClickListener {
            createUnitBubble(unit)
        }

        dialog_first_btn?.setOnClickListener {
            dialog.dismiss()
        }
//        dialog_second_btn?.setOnClickListener {
//            LogUtil.e(parameterData.valueToParameterMapStringMap)
//            parameterData.valueToParameterMapStringMap[KIND]?.get(kind?.text.toString())?.keyValue!!.toInt()
//
//            var drug = DrugBean(code?.text.toString(), name?.text.toString(), parameterData.valueToParameterMapStringMap[KIND]?.get(kind?.text.toString())?.v!!.toInt(), parameterData.valueToParameterMapStringMap[UNIT]?.get(unit?.text.toString())?.v!!.toInt(), weight?.text.toString().toFloat(), 0, 0, "1", "1", true)
//            dialog.dismiss()
//            pool {
//                Bs.instance.getDrugDao().insert(drug)
//                getData()
//            }
//        }
        dialog?.setView(view)
        dialog.show()
        var lp = ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = 300.px
        lp.height = 260.px
        ll.layoutParams = lp
    }

    private fun createKindBubble(v: TextView) {
//        BubbleWindow.Builder(activity)
//                .apply {
//                    parameterData.valueToParameterMapList[KIND]?.forEach {
//                        this.setItemView(TextItemView(activity, it.key, it.key))
//                    }
//                }
//                .setOnItemClick { tag, i, bubbleWindow ->
//                    v.text = tag
//                    bubbleWindow.dismiss()
//                }
//                .setDirection(Direction.TOP)
//                .build()
//                .show(v)
    }

    private fun createUnitBubble(v: TextView) {
//        BubbleWindow.Builder(activity)
//                .apply {
//                    parameterData.valueToParameterMapList[UNIT]?.forEach {
//                        this.setItemView(TextItemView(activity, it.key, it.key))
//                    }
//                }
//                .setOnItemClick { tag, i, bubbleWindow ->
//                    v.text = tag
//                    bubbleWindow.dismiss()
//                }
//                .setDirection(Direction.TOP)
//                .build()
//                .show(v)
    }

    private fun getData() {
        pool {
            var drugList = Bs.instance.getDrugDao().getDrugAll()

            MainLooper.runOnUiThread {
                adapter.setData(drugList.toMutableList())
            }
        }
    }
}