package com.cannan.cabinet.window

import android.content.Context
import android.widget.EditText
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.event.UpdateCabinetEvent
import com.cannan.cabinet.room.bean.CabinetBean
import org.greenrobot.eventbus.EventBus

class EditCabinetPopupView(context: Context) : BaseEditPopupView(context) {

    lateinit var numTv: TextView
    lateinit var nameEdit: EditText
    var cabinetBean: CabinetBean? = null
    var cabinetSize = 1


    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_cabinet
    }

    override fun getTitle(): String {
        return if (cabinetBean != null) "编辑药柜" else "新增药柜"
    }

    override fun initView() {
        numTv = findViewById(R.id.edit_cabinet_number)
        nameEdit = findViewById(R.id.edit_cabinet_name)
        if (cabinetBean == null) {
            numTv.text = if (cabinetSize < 10) "0$cabinetSize" else cabinetSize.toString()
        } else {
            numTv.text = cabinetBean?.deviceCode
            nameEdit.setText(cabinetBean?.deviceName)
        }

    }

    override fun saveEditInfo() {
        submit {
            val cabinetDao = Bs.instance.getCabinetDao()
            if (cabinetBean == null) {
                cabinetDao.insert(
                        CabinetBean(numTv.text.toString(),
                                nameEdit.text.toString(), 0, "", "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
                )
            } else {
                cabinetBean?.apply {
                    deviceName = nameEdit.text.toString()
                }?.let { cabinetDao.update(it) }
            }
            EventBus.getDefault().post(UpdateCabinetEvent())
        }

    }

    override fun isSaveEnable(): Boolean {
        return true
    }
}