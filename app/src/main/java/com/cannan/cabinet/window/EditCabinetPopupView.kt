package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.widget.EditText
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.room.bean.CabinetBean

class EditCabinetPopupView(context: Context) : BaseEditPopupView(context) {

    lateinit var numEdit: EditText
    lateinit var nameEdit: EditText
    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_cabinet
    }

    override fun getTitle(): String {
        return "新增药柜"
    }

    override fun initView() {
        numEdit = findViewById(R.id.edit_cabinet_number)
        nameEdit = findViewById(R.id.edit_cabinet_name)
    }

    override fun saveEditInfo() {
        submit {
            val cabinentDao = Bs.instance.getCabinetDao()
            cabinentDao.insert(
                    CabinetBean(numEdit.text.toString(),
                            nameEdit.text.toString(), 0, "", "", 1, 1, 0, 0, System.currentTimeMillis(), System.currentTimeMillis(), "张三", "张三")
            )

        }


    }

    override fun isSaveEnable(): Boolean {
        return !TextUtils.isEmpty(numEdit.text)
                && !TextUtils.isEmpty(nameEdit.text)
    }
}