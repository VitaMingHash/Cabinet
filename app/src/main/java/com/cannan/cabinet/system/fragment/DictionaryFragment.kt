package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.system.adapter.DictionaryAdapter
import com.cannan.cabinet.system.adapter.DictionaryFragmentAdapter
import com.cannan.cabinet.view.multisteList.BaseSecondListAdapter
import com.cannan.lib.framework.BaseFragment

/**
 * 字典配置
 */
class DictionaryFragment : BaseFragment() {
    lateinit var dictionaryRLV: RecyclerView
    lateinit var queryEdit: TextView
    lateinit var queryBtn: TextView
    lateinit var addBtn: TextView


    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        val nav_container: View = view.findViewById(R.id.dictionary_nav_container)
        nav_container.visibility = View.VISIBLE
        dictionaryRLV = view.findViewById(R.id.params_rlv)
        queryEdit = view.findViewById(R.id.params_query_edit)
        queryBtn = view.findViewById(R.id.params_query_btn)
        addBtn = view.findViewById(R.id.add_param_tv)
        addBtn.visibility = View.VISIBLE
        addBtn.setText("新增字典")

    }

    override fun initData() {


    }
}