package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.UpdateConfigEvent
import com.cannan.cabinet.event.UpdateDictionEvent
import com.cannan.cabinet.event.UpdateDrugData
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.DictionTypeBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.system.adapter.DictionaryAdapter
import com.cannan.cabinet.view.LineItemDecoration
import com.cannan.cabinet.window.EditDictionaryPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import java.util.*

/**
 * 字典配置
 */
class DictionaryFragment : BaseFragment() {
    lateinit var dictionaryRLV: RecyclerView
    lateinit var queryEdit: TextView
    lateinit var queryBtn: TextView
    lateinit var addBtn: TextView

    var adapter: DictionaryAdapter? = null


    override fun getLayoutId(): Int {
        return R.layout.fragment_parameter
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        EventBus.getDefault().register(this)
        val nav_container: View = view.findViewById(R.id.dictionary_nav_container)
        nav_container.visibility = View.VISIBLE
        dictionaryRLV = view.findViewById(R.id.params_rlv)
        queryEdit = view.findViewById(R.id.params_query_edit)
        queryBtn = view.findViewById(R.id.params_query_btn)
        addBtn = view.findViewById(R.id.add_param_tv)
        addBtn.visibility = View.VISIBLE
        addBtn.setText("新增字典")
        addBtn.clickSingle {
            context?.let {
                PopManager.showEditPop(EditDictionaryPopupView(it))

            }

        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        EventBus.getDefault().unregister(this)
    }


    override fun initData() {

        pool {
            val paramMap = ParameterData().getKeyToParameterMapStringMap()
            val dictionList = mutableListOf<DictionTypeBean<ParameterBean>>()
            for ((k, v) in paramMap) {
                val item = DictionTypeBean<ParameterBean>()
                item.list = v.asReversed()
                item.type = k
                dictionList.add(item)
            }
            MainLooper.runOnUiThread {
                if (adapter == null) {
                    adapter = DictionaryAdapter()
                    dictionaryRLV.addItemDecoration(LineItemDecoration())
                    dictionaryRLV.adapter = adapter
                }
                adapter?.setData(dictionList.toMutableList())
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun updateItem(event: UpdateDictionEvent) {
        initData()
        EventBus.getDefault().post(UpdateConfigEvent(null))
//        EventBus.getDefault().post(UpdateDrugData())
    }


}