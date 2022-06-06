package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.system.adapter.DictionaryFragmentAdapter
import com.cannan.lib.framework.BaseFragment

/**
 * 字典配置
 */
class DictionaryFragment : BaseFragment() {
    lateinit var dictionaryRLV: RecyclerView
    lateinit var queryEdit: EditText
    lateinit var queryBtn: TextView
    lateinit var addBtn: TextView

    override fun getLayoutId(): Int {
        return R.layout.fragment_dictionary
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        dictionaryRLV = view.findViewById(R.id.dictionary_rlv)
        queryEdit = view.findViewById(R.id.dictionary_query_edit)
        queryBtn = view.findViewById(R.id.dictionary_query_tv)
        addBtn = view.findViewById(R.id.add_param_tv)
//        dictionaryRLV.adapter=DictionaryFragmentAdapter
    }

    override fun initData() {



    }
}