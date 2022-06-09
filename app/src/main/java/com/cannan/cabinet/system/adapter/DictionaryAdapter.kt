package com.cannan.cabinet.system.adapter

import android.content.Context
import android.widget.CheckBox
import android.widget.ImageView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.ArgumentBean
import com.cannan.cabinet.room.bean.DictionTypeBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.view.multisteList.BaseSecondListAdapter
import com.cannan.cabinet.view.multisteList.ViewHolder
import com.cannan.cabinet.window.EditParamPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper

class DictionaryAdapter : BaseSecondListAdapter<ParameterBean>() {
    override fun setLayout(): Int {
        return R.layout.layout_dictionary_item
    }

    override fun setSecondLayout(): Int {
        return R.layout.layout_dictionary_extend_item
    }

    override fun setSecondTitleLayout(): Int {
        return R.layout.layout_dictionary_extend_title
    }

    override fun onBind(holder: ViewHolder, position: Int, viewType: Int) {
        when (viewType) {
            FIRST -> {
                val firstItemBean = showList[position] as DictionTypeBean<ParameterBean>
                (holder.getView(R.id.dictionary_item_arrow) as ImageView).setImageResource(
                        if (firstItemBean.status == 1) R.mipmap.ic_dic_arrow_up else R.mipmap.ic_dic_arrow_down
                )
                holder.setText(R.id.dictionary_item_type, firstItemBean.type)
            }
            SECOND -> {
                val secondItemBean = showList[position] as ParameterBean
                holder.setText(R.id.dictionary_item_num, secondItemBean.orderNum.toString())
                holder.setText(R.id.dictionary_item_value, secondItemBean.key)
                holder.setText(R.id.dictionary_item_mean, secondItemBean.descrip)
                holder.getView(R.id.dictionary_item_edit)?.setOnClickListener {

                    PopManager.showEditPop(EditParamPopupView(it.context).apply {
                        setDictionary(secondItemBean)
                    })
                }
                holder.getView(R.id.dictionary_item_delete)?.setOnClickListener {

                    (it.context as BaseActivity).pool {
                        showList.remove(secondItemBean)
                        Bs.instance.getParameterDao().delete(secondItemBean)
                        MainLooper.runOnUiThread {
                            notifyDataSetChanged()
                        }

                    }

                }
                (holder.getView(R.id.dictionary_item_cb) as CheckBox).let {

                    it.isChecked = secondItemBean.status
                    it.setOnCheckedChangeListener { buttonView, isChecked ->
                        secondItemBean.status = isChecked
                        (buttonView.context as BaseActivity).pool {
                            Bs.instance.getParameterDao().update(secondItemBean)
                        }

                    }
                }


            }

        }


    }
}