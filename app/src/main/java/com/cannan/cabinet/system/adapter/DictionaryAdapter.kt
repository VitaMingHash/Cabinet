package com.cannan.cabinet.system.adapter

import android.widget.CheckBox
import android.widget.ImageView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.event.UpdateDictionEvent
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.DictionTypeBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.view.multisteList.BaseSecondListAdapter
import com.cannan.cabinet.view.multisteList.ViewHolder
import com.cannan.cabinet.window.EditDictionaryPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper
import org.greenrobot.eventbus.EventBus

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
                holder.setText(R.id.dictionary_item_key, secondItemBean.key)
                holder.setText(R.id.dictionary_item_value, secondItemBean.v.toString())
                holder.setText(R.id.dictionary_item_mean, secondItemBean.descrip)
                holder.getView(R.id.dictionary_item_edit)?.clickSingle() {
                    PopManager.showEditPop(EditDictionaryPopupView(holder.getView(R.id.dictionary_item_edit)!!.context).apply {
                        mDictionaryConfig = secondItemBean
                    })
                }
                holder.getView(R.id.dictionary_item_delete)?.clickSingle {
                    AlertUtil.Builder(holder.getView(R.id.dictionary_item_delete)!!.context)
                        .setContent("字典信息将被删除，确认删除? ")
                        .setLeft("取消")
                        .setLeftClickListener {
                            it.dismiss()
                        }.setRight("确认")
                        .setRightClickListener {
                            it.dismiss()
                            (holder.getView(R.id.dictionary_item_delete)!!.context as BaseActivity).pool {
                                showList.remove(secondItemBean)
                                Bs.instance.getParameterDao().delete(secondItemBean)
                                EventBus.getDefault().post(UpdateDictionEvent(null))

                            }
                        }.build().show()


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