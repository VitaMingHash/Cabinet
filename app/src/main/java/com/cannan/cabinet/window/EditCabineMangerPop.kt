package com.cannan.cabinet.window

import android.content.Context
import android.widget.ImageView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.lib.framework.BaseActivity
import com.lxj.xpopup.core.AttachPopupView

class EditCabineMangerPop(context: Context, cabinetBean: CabinetBean) : AttachPopupView(context) {

    val mCabinetBean: CabinetBean

    init {
        mCabinetBean = cabinetBean
    }


    override fun getImplLayoutId(): Int {
        return R.layout.layout_pop_cabinet_manager
    }


    override fun onCreate() {
        super.onCreate()
        val edit_img: ImageView = findViewById(R.id.pop_item_edit)
        val delete_img: ImageView = findViewById(R.id.pop_item_delete)
        edit_img.setOnClickListener {

            PopManager.showEditPop(EditCabinetPopupView(context).apply {
                cabinetBean = mCabinetBean
            })


        }
        delete_img.setOnClickListener {
            (context as BaseActivity).pool {
                Bs.instance.getCabinetDao().delete(mCabinetBean)

            }


        }


    }


}