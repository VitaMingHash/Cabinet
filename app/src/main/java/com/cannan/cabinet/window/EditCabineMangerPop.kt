package com.cannan.cabinet.window

import android.content.Context
import android.widget.ImageView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.event.UpdateCabinetEvent
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseActivity
import com.lxj.xpopup.core.AttachPopupView
import org.greenrobot.eventbus.EventBus

class EditCabineMangerPop(context: Context, cabinetBean: CabinetBean, selectItem: Boolean) :
    AttachPopupView(context) {

    val mCabinetBean: CabinetBean
    var mSelectItem: Boolean

    init {
        mCabinetBean = cabinetBean
        mSelectItem = selectItem
    }


    override fun getImplLayoutId(): Int {
        return R.layout.layout_pop_cabinet_manager
    }


    override fun onCreate() {
        super.onCreate()
        val edit_img: ImageView = findViewById(R.id.pop_item_edit)
        val delete_img: ImageView = findViewById(R.id.pop_item_delete)
        edit_img.clickSingle() {
            dialog.dismiss()
            PopManager.showEditPop(EditCabinetPopupView(context).apply {
                cabinetBean = mCabinetBean
            })


        }
        delete_img.clickSingle {
            (context as BaseActivity).pool {
                dialog.dismiss()
                val dao = Bs.instance.getCabinetDao()
                dao.deleteDrawers(mCabinetBean.deviceCode)
                dao.delete(mCabinetBean)
                AppLOG.printMessage("删除柜子成功——")
                EventBus.getDefault().post(UpdateCabinetEvent(mSelectItem))
            }


        }


    }


}