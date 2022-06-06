package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.TextureView
import android.view.View
import android.widget.EditText
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.dao.DrugDao
import com.cannan.lib.framework.BaseFragment
import com.lxj.xpopup.interfaces.OnSelectListener
import io.fotoapparat.view.Preview

class EditDrugPopupView(context: Context) : BaseEditPopupView(context), View.OnClickListener {
    lateinit var numEdit: EditText
    lateinit var codeEdit: EditText
    lateinit var classNameEdit: EditText
    lateinit var specificationEdit: EditText
    lateinit var unitContainer: View
    lateinit var unitEdit: EditText//选择数量单位
    lateinit var countEdit: EditText
    lateinit var safeCountEdit: EditText


    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_drug
    }

    override fun initView() {
        numEdit = findViewById(R.id.edit_drug_number)
        codeEdit = findViewById(R.id.edit_drug_code)
        classNameEdit = findViewById(R.id.edit_drug_classnmae)
        specificationEdit = findViewById(R.id.edit_drug_specification)
        countEdit = findViewById(R.id.edit_dug_count)
        safeCountEdit = findViewById(R.id.edit_dug_safecount)
        unitEdit = findViewById(R.id.edit_dug_unit)
        unitContainer = findViewById(R.id.edit_dug_unit_container)
        specificationEdit.setOnClickListener(this)
    }

    override fun saveEditInfo() {

        (context as BaseFragment).pool(
                {

//                    val dugBean=DrugBean(
//                            codeEdit.text.toString(),
//                            classNameEdit.text.toString(),
//                            specificationEdit.text.toString(),
//                            unitEdit.text.toString(),
//
//
//
//
//                    )

//                    Bs.instance.getDrugDao().insert()


                }
        )


    }

    override fun isSaveEnable(): Boolean {

        return !TextUtils.isEmpty(numEdit.text)
                && !TextUtils.isEmpty(codeEdit.text)
                && !TextUtils.isEmpty(classNameEdit.text)
                && !TextUtils.isEmpty(specificationEdit.text)
                && !TextUtils.isEmpty(countEdit.text)
                && !TextUtils.isEmpty(unitEdit.text)
                && !TextUtils.isEmpty(safeCountEdit.text)
    }

    override fun onClick(v: View?) {
        when (v) {
            specificationEdit ->
                PopManager.showOptionsPop(v, arrayOf("盒装", "瓶装")) { position, text -> }

            unitContainer ->
                PopManager.showOptionsPop(v, arrayOf("只")) { position, text -> }


        }
    }
}