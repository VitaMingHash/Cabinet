package com.cannan.cabinet.window

import android.content.Context
import android.graphics.Color
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.cannan.cabinet.R
import com.lxj.xpopup.core.AttachPopupView
import com.zhy.view.flowlayout.FlowLayout
import com.zhy.view.flowlayout.TagAdapter
import com.zhy.view.flowlayout.TagFlowLayout

class ParamQueryPopupView(context: Context) : AttachPopupView(context) {

    lateinit var keyTagWrap: TagFlowLayout
    lateinit var valueTagWrap: TagFlowLayout
    lateinit var configTagWrap: TagFlowLayout
    lateinit var remarkTagWrap: TagFlowLayout

    override fun getImplLayoutId(): Int {
        return R.layout.layout_pop_param_query
    }

    override fun onCreate() {
        super.onCreate()
        keyTagWrap = findViewById(
                R.id.params_query_key_tag
        )
        valueTagWrap = findViewById(
                R.id.params_query_value_tag
        )
        configTagWrap = findViewById(R.id.params_query_config_tag)
        remarkTagWrap = findViewById(R.id.params_query_remark_tag)
        configTagWrap.setOnSelectListener {

        }
        configTagWrap.selectedList
        keyTagWrap.adapter = ParamTagAdapter(arrayListOf(""))
//        valueTagWrap.adapter=ParamTagAdapter()


    }


    class ParamTagAdapter(datas: MutableList<String>?) : TagAdapter<String>(datas) {
        override fun getView(parent: FlowLayout?, position: Int, t: String?): View {
            val textView = TextView(parent?.context)
            val lp = MarginLayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    28
            )
            lp.bottomMargin = 16
            lp.rightMargin = 2
            textView.layoutParams = lp
            textView.setPadding(10, 0, 10, 0)
            textView.setTextColor(Color.parseColor("#297FF9"))
            textView.setTextSize(TypedValue.COMPLEX_UNIT_PX, 14f)
            textView.gravity = Gravity.CENTER
            textView.setText(t)
            textView.background = parent?.context?.resources?.getDrawable(
                    R.drawable.bg_param_tag, null
            )
            return textView
        }

    }


}