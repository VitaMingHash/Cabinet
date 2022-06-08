package com.cannan.cabinet.system.adapter

import android.widget.CheckBox
import com.cannan.cabinet.R
import com.cannan.cabinet.room.bean.ArgumentBean
import com.cannan.cabinet.room.bean.DictionTypeBean
import com.cannan.cabinet.view.multisteList.BaseSecondListAdapter
import com.cannan.cabinet.view.multisteList.ViewHolder

class DictionaryAdapter : BaseSecondListAdapter<ArgumentBean>() {
    override fun setLayout(): Int {
        return R.layout.layout_dictionary_item
    }

    override fun setSecondLayout(): Int {
        return R.layout.layout_dictionary_extend_item
    }

    override fun setSecondTitleLayout(): Int {
        return 0
    }

    override fun onBind(holder: ViewHolder, position: Int, viewType: Int) {
        when (viewType) {
            FIRST -> {
                val firstItemBean = showList[position] as DictionTypeBean<ArgumentBean>
                holder.setText(R.id.dictionary_item_type, firstItemBean.type)
            }

            SECOND -> {
                val secondItemBean = showList[position] as ArgumentBean
//                holder.setText(R.id.dictionary_item_num,)
                holder.setText(R.id.dictionary_item_value, secondItemBean.value)
//                holder.setText(R.id.dictionary_item_mean,)
                (holder.getView(R.id.dictionary_item_cb) as CheckBox).isChecked = secondItemBean.status == 1

            }

        }


    }
}