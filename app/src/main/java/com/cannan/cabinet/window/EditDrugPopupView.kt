package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import com.cannan.cabinet.Bs
import com.cannan.cabinet.Constant.Companion.CHILD_SPECIFICATIONS
import com.cannan.cabinet.Constant.Companion.CHILD_SPECIFICATIONS_POSITION
import com.cannan.cabinet.Constant.Companion.WRAP_SPECIFICATIONS
import com.cannan.cabinet.Constant.Companion.WRAP_SPECIFICATIONS_POSITION
import com.cannan.cabinet.R
import com.cannan.cabinet.data.DrugData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.UpdateDrugEvent
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.lib.framework.BaseActivity
import org.greenrobot.eventbus.EventBus

class EditDrugPopupView(context: Context, drugBean: DrugBean?, spec: String?) : BaseEditPopupView(context), View.OnClickListener {
    lateinit var codeEdit: EditText
    lateinit var classNameEdit: EditText
    lateinit var specificationEdit: EditText
    lateinit var specificationContainer: View
    lateinit var unitContainer: View
    lateinit var unitEdit: EditText//选择数量单位
    lateinit var countEdit: EditText
    lateinit var safeCountEdit: EditText
    var mParameterData: ParameterData
    var wrapSpecificationDialog: AlertCheckUtil? = null
    var childSpecDialog: AlertCheckUtil? = null

    var mDrugBean: DrugBean? = null
    var mWrapSpecPosition = 0
    var mChildSpecPosition = 0
    var mWrapSepc: String? = null


    init {
        mDrugBean = drugBean
        mParameterData = ParameterData()
        mWrapSepc = spec
    }


    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_drug
    }

    override fun getTitle(): String {
        return if (mDrugBean == null) "新增药品" else "编辑药品"
    }

    override fun initView() {
        codeEdit = findViewById(R.id.edit_drug_code)
        classNameEdit = findViewById(R.id.edit_drug_classnmae)
        specificationEdit = findViewById(R.id.edit_drug_specification)
        specificationContainer = findViewById(R.id.edit_drug_specification_container)
        countEdit = findViewById(R.id.edit_dug_count)
        safeCountEdit = findViewById(R.id.edit_dug_safecount)
        unitEdit = findViewById(R.id.edit_dug_unit)
        unitContainer = findViewById(R.id.edit_dug_unit_container)
        specificationContainer.setOnClickListener(this)
        unitContainer.setOnClickListener(this)
        codeEdit.addTextChangedListener(this)
        classNameEdit.addTextChangedListener(this)
        specificationEdit.addTextChangedListener(this)
        countEdit.addTextChangedListener(this)
        unitEdit.addTextChangedListener(this)
        safeCountEdit.addTextChangedListener(this)
        mDrugBean?.let {
            codeEdit.setText(it.drugCode)
            classNameEdit.setText(it.name)
            specificationEdit.setText(mWrapSepc)
            mWrapSpecPosition = WRAP_SPECIFICATIONS.indexOf(mWrapSepc)
        }


    }


    override fun saveEditInfo() {
        dialog.dismiss()
        (context as BaseActivity).pool {
            val wrapPair = WRAP_SPECIFICATIONS_POSITION[mWrapSpecPosition]
            val wrapKind = wrapPair.first
            val wrapUnit = wrapPair.second
            val conversionCode = CHILD_SPECIFICATIONS_POSITION[mChildSpecPosition]
            var drugBean = DrugData().getDrugMap().get(mDrugBean?.drugCode)
            val drugCode = codeEdit.text.toString()
            val className = classNameEdit.text.toString()
            if (drugBean == null) {
                drugBean = DrugBean(drugCode, 0, conversionCode,
                        className, wrapKind, wrapUnit,
                        5.236f, System.currentTimeMillis(), System.currentTimeMillis(), "张名", "张名", 1)
                Bs.instance.getDrugDao().insert(drugBean)
                EventBus.getDefault().post(UpdateDrugEvent(drugBean))
            } else {
                drugBean.conversionCode = conversionCode
                drugBean.drugCode = drugCode
                drugBean.name = className
                drugBean.kind = wrapKind
                drugBean.unit = wrapUnit
                Bs.instance.getDrugDao().update(drugBean)
                EventBus.getDefault().post(UpdateDrugEvent(null))

            }


        }


    }

    override fun isSaveEnable(): Boolean {

        return !TextUtils.isEmpty(codeEdit.text)
                && !TextUtils.isEmpty(classNameEdit.text)
                && !TextUtils.isEmpty(specificationEdit.text)
                && !TextUtils.isEmpty(countEdit.text)
                && !TextUtils.isEmpty(unitEdit.text)
                && !TextUtils.isEmpty(safeCountEdit.text)
    }

    override fun onClick(v: View?) {
        when (v) {
            specificationContainer -> {
                if (WRAP_SPECIFICATIONS.size > 0) {
                    if (wrapSpecificationDialog == null) {
                        wrapSpecificationDialog = AlertCheckUtil.Builder(context)
                                .addItems(WRAP_SPECIFICATIONS)
                                .setSize(v.measuredWidth)
                                .hideDimAmount(true)
                                .setOnItemClickListener { s, i, dialog ->
                                    mWrapSpecPosition = i
                                    specificationEdit.setText(s)
                                    dialog.dismiss()
                                }
                                .setCheckedPosition(mWrapSpecPosition)
                                .build(v)
                    }
                    wrapSpecificationDialog?.show()
                }
            }

            unitContainer -> {
                if (CHILD_SPECIFICATIONS.size > 0) {
                    if (childSpecDialog == null) {
                        childSpecDialog = AlertCheckUtil.Builder(context)
                                .addItems(CHILD_SPECIFICATIONS)
                                .setSize(v.measuredWidth)
                                .hideDimAmount(true)
                                .setOnItemClickListener { s, i, dialog ->
                                    mChildSpecPosition = i
                                    unitEdit.setText(s)
                                    dialog.dismiss()
                                }
                                .setCheckedPosition(mChildSpecPosition)
                                .build(v)
                    }
                    childSpecDialog?.show()
                }


            }


        }
    }
}