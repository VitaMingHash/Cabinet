package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.widget.EditText
import android.widget.TextView
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.data.DatatFactory
import com.cannan.cabinet.event.UpdateCabinetEvent
import com.cannan.cabinet.room.bean.CabinetBean
import org.greenrobot.eventbus.EventBus

class EditCabinetPopupView(context: Context) : BaseEditPopupView(context) {

    lateinit var numTv: TextView
    lateinit var nameEdit: EditText
    var cabinetBean: CabinetBean? = null
    var cabinetNum = "01"


    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_cabinet
    }

    override fun getTitle(): String {
        return if (cabinetBean != null) "编辑药柜" else "新增药柜"
    }

    override fun initView() {
        numTv = findViewById(R.id.edit_cabinet_number)
        nameEdit = findViewById(R.id.edit_cabinet_name)
        numTv.addTextChangedListener(this)
        nameEdit.addTextChangedListener(this)
        if (cabinetBean == null) {
            numTv.text = cabinetNum
        } else {
            numTv.text = cabinetBean?.deviceCode
            nameEdit.setText(cabinetBean?.deviceName)
        }

    }

    override fun saveEditInfo() {
        dialog.dismiss()
        submit {
            val cabinetDao = Bs.instance.getCabinetDao()
            if (cabinetBean == null) {
                cabinetDao.insert(
                    DatatFactory.createCabinet(
                        numTv.text.toString(),
                        nameEdit.text.toString()
                    )
                )
            } else {
                cabinetBean?.apply {
                    deviceName = nameEdit.text.toString()
                }?.let { cabinetDao.update(it) }
            }
            EventBus.getDefault().post(UpdateCabinetEvent(false))
        }

    }

    override fun isSaveEnable(): Boolean {
        return !TextUtils.isEmpty(numTv.text.toString()) && !TextUtils.isEmpty(nameEdit.text.toString())
    }
}