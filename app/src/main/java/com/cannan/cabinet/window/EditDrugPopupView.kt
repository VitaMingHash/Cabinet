package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import com.cannan.cabinet.*
import com.cannan.cabinet.Constant.Companion.CONTAIN_SPECS
import com.cannan.cabinet.Constant.Companion.CONTAIN_SPECS_MAP
import com.cannan.cabinet.Constant.Companion.KIND_MAP
import com.cannan.cabinet.Constant.Companion.KIND_TYPES
import com.cannan.cabinet.Constant.Companion.UNIT_MAP
import com.cannan.cabinet.Constant.Companion.UNIT_TYPES
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.event.UpdateDrugEvent
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.utils.aop.AlertCheckUtil
import com.cannan.lib.fa
import com.cannan.lib.fc
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.threadpool.Pool
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.view.alert.AlertToastUtil
import kotlinx.android.synthetic.main.drug_fragment_item.view.*
import kotlinx.android.synthetic.main.layout_edit_drug.view.*
import org.greenrobot.eventbus.EventBus

class EditDrugPopupView(context: Context, drugBean: DrugBean?) :
    BaseEditPopupView(context), View.OnClickListener {
    lateinit var codeEdit: EditText
    lateinit var classNameEdit: EditText
    lateinit var specificationEdit: EditText
    lateinit var specificationContainer: View
    lateinit var unitEdit: EditText
    lateinit var unitContainer: View
    lateinit var containSpecContainer: View
    lateinit var containSpecEdit: EditText//选择数量单位
    lateinit var countEdit: EditText
    lateinit var safeCountEdit: EditText
    lateinit var cotainContainer: View
    lateinit var descriptionAlert: AlertCheckUtil
    var mParameterData: ParameterData
    var wrapSpecificationDialog: AlertCheckUtil? = null
    var wrapUnitDialog: AlertCheckUtil? = null
    var childSpecDialog: AlertCheckUtil? = null
    var mDrugBean: DrugBean? = null
    var parameterData: ParameterData? = null


    init {
        mDrugBean = drugBean
        mParameterData = ParameterData()
    }


    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_drug
    }

    override fun getTitle(): String {
        return if (mDrugBean == null) "新增药品" else "编辑药品"
    }

    override fun initView() {
        cotainContainer = findViewById(R.id.drug_contain_container)
        codeEdit = findViewById(R.id.edit_drug_code)
        classNameEdit = findViewById(R.id.edit_drug_classnmae)
        specificationEdit = findViewById(R.id.edit_drug_specification)
        specificationContainer = findViewById(R.id.edit_drug_specification_container)
        unitContainer = findViewById(R.id.edit_drug_unit_container)
        unitEdit = findViewById(R.id.edit_drug_unit)
        countEdit = findViewById(R.id.edit_dug_count)
        safeCountEdit = findViewById(R.id.edit_dug_safecount)
        containSpecEdit = findViewById(R.id.edit_dug_contain_spec)
        containSpecContainer = findViewById(R.id.edit_dug_contain_spec_container)
        unitContainer.setOnClickListener(this)
        specificationContainer.setOnClickListener(this)
        containSpecContainer.setOnClickListener(this)
        unitEdit.addTextChangedListener(this)
        codeEdit.addTextChangedListener(this)
        classNameEdit.addTextChangedListener(this)
        specificationEdit.addTextChangedListener(this)
        countEdit.addTextChangedListener(this)
        containSpecEdit.addTextChangedListener(this)
        safeCountEdit.addTextChangedListener(this)
        mDrugBean?.let {
            codeEdit.setText(it.drugCode)
            classNameEdit.setText(it.name)
            safeCountEdit.setText(it.safeStockCount.toString())
            if (it.containCount > 0) {
                countEdit.setText(it.containCount.toString())
                containSpecEdit.setText(it.containSpec)
            }
            submit {
                if (parameterData == null) {
                    parameterData = ParameterData()
                }
                val intMap = parameterData!!.getValueToParameterMapIntMap()
                val s1 = intMap[KIND]?.get(it.kind)?.key
                val s2 = intMap[UNIT]?.get(it.unit)?.key
                MainLooper.runOnUiThread {
                    specificationEdit.setText(s1)
                    unitEdit.setText(s2)
                }
                initParamConfig()

            }
        }

        Pool.instance.schedule {
            var map = ParameterData().getKeyToParameterMapStringMap()
            val list = map[DESCRIPTION]
            MainLooper.runOnUiThread {
                descriptionAlert =
                    AlertCheckUtil.Builder(context)
//                        .apply {
//                            list?.forEachIndexed { index, parameterBean ->
//                                if (parameterBean.key == edit_drug_classnmae.text.toString()) {
//                                    this.setCheckedPosition(index)
//                                    return@forEachIndexed
//                                }
//                            }
//                        }
                        .apply {
                            list?.forEach {
                                this.addItem(it.key)
                            }
                        }
                        .setOnItemClickListener { s, i, alert ->
                            edit_drug_classnmae.setText(s)
                            alert.dismiss()
                        }
                        .build(select_drug)
            }
        }



        select_drug.setOnClickListener {
            descriptionAlert.show()
        }

    }


    override fun saveEditInfo() {
        if (!TextUtils.isEmpty(countEdit.text)) {
            val editCount = countEdit.text.toString().toInt()
            if (editCount > 0) {
                if (TextUtils.isEmpty(containSpecEdit.text)) {
                    AlertToastUtil().shortToast(context, "含有数量大于0，请选择含有规格")
                    return
                }
            }
        }
        dialog.dismiss()
        AppLOG.printMessage("dialog dismiss ")
        (context as BaseActivity).pool {
            AppLOG.printMessage("pool run ")
            val wrapKind = KIND_MAP.get(specificationEdit.text.toString()) ?: 0
            val wrapUnit = UNIT_MAP.get(unitEdit.text.toString()) ?: 0
            val conversionCode = CONTAIN_SPECS_MAP[containSpecEdit.text.toString()] ?: ""
            val drugCode = codeEdit.text.toString()
            val className = classNameEdit.text.toString()
            val safeCount = safeCountEdit.text.toString().toInt()
            var count = 0
            var spec = ""
            if (!TextUtils.isEmpty(countEdit.text)) {
                count = countEdit.text.toString().toInt()
                if (!TextUtils.isEmpty(containSpecEdit.text)) {
                    spec = containSpecEdit.text.toString()
                }
            }
            var drugBean = Bs.instance.getDrugDao().getDrugBean(drugCode)
            if (mDrugBean == null) {
                var isInsert = true
                if (drugBean == null) {
                    drugBean = DrugBean(
                        drugCode,
                        0,
                        conversionCode,
                        className,
                        wrapKind,
                        wrapUnit,
                        5.236f,
                        System.currentTimeMillis(),
                        System.currentTimeMillis(),
                        "张名",
                        "张名",
                        1
                    )
                } else {
                    isInsert = false
                }
                drugBean.safeStockCount = safeCount
                drugBean.containCount = count
                drugBean.containSpec = spec
                if (isInsert) {
                    Bs.instance.getDrugDao().insert(drugBean)
                } else {
                    drugBean.deleted = 0
                    Bs.instance.getDrugDao().update(drugBean)
                }
            } else {
                AppLOG.printMessage("edit__" + mDrugBean)
                if (!TextUtils.equals(mDrugBean?.drugCode, drugCode)) {

                    if (drugBean != null) {
                        drugBean.apply {
                            this.conversionCode = conversionCode
                            this.drugCode = drugCode
                            this.name = className
                            this.kind = wrapKind
                            this.unit = wrapUnit
                            this.safeStockCount = safeCount
                            this.containCount = count
                            this.containSpec = spec
                        }
                        drugBean.deleted = 0
                        mDrugBean?.deleted = 1
                        Bs.instance.getDrugDao().update(drugBean)
                        Bs.instance.getDrugDao().update(mDrugBean!!)
//                        Bs.instance.getDrugDao().(mDrugBean!!)
                    } else {
                        mDrugBean?.apply {
                            this.conversionCode = conversionCode
                            this.drugCode = drugCode
                            this.name = className
                            this.kind = wrapKind
                            this.unit = wrapUnit
                            this.safeStockCount = safeCount
                            this.containCount = count
                            this.containSpec = spec
                        }
                        Bs.instance.getDrugDao().update(mDrugBean!!)
                    }
                } else {
                    mDrugBean?.apply {
                        this.conversionCode = conversionCode
                        this.drugCode = drugCode
                        this.name = className
                        this.kind = wrapKind
                        this.unit = wrapUnit
                        this.safeStockCount = safeCount
                        this.containCount = count
                        this.containSpec = spec
                    }
                    Bs.instance.getDrugDao().update(mDrugBean!!)
                }


            }

            EventBus.getDefault().post(UpdateDrugEvent(null))
        }


    }

    private fun initParamConfig() {
        val drugList = Bs.instance.getDrugDao().getAllDrugs()
        if (drugList == null || drugList.size == 0) {
            return
        }
        CONTAIN_SPECS.clear()
        if (parameterData == null) {
            parameterData = ParameterData()
        }
        parameterData?.let {
            val map = it.getValueToParameterMapIntMap()
            val kindMap = map[KIND]
            val unitMap = map[UNIT]
            drugList.forEach {
                if (it.status == 1) {
                    if (kindMap?.size!! > 0 && unitMap?.size!! > 0) {
                        val kindValue = kindMap[it.kind]!!.key
                        if (!CONTAIN_SPECS.contains(kindValue)) {
                            CONTAIN_SPECS_MAP.put(kindValue, it.drugCode)
                            CONTAIN_SPECS.add(kindValue)
                        }
                    }
                }

            }

        }

    }


    override fun isSaveEnable(): Boolean {

        return !TextUtils.isEmpty(codeEdit.text)
                && !TextUtils.isEmpty(classNameEdit.text)
                && !TextUtils.isEmpty(specificationEdit.text)
                && !TextUtils.isEmpty(unitEdit.text)
                && !TextUtils.isEmpty(safeCountEdit.text)
    }

    override fun onClick(v: View?) {
        when (v) {
            unitContainer -> {
                if (UNIT_TYPES.size > 0) {
                    if (KIND_TYPES.size > 0) {
                        if (wrapUnitDialog == null) {
                            val checkPosition = getCheckPosition(UNIT_TYPES, unitEdit)
                            wrapUnitDialog = AlertCheckUtil.Builder(context)
                                .addItems(UNIT_TYPES)
                                .setSize(v.measuredWidth)
                                .hideDimAmount(true)
                                .setOnItemClickListener { s, i, dialog ->
                                    unitEdit.setText(s)
                                    dialog.dismiss()
                                }
                                .setCheckedPosition(checkPosition)
                                .build(v)
                        }
                        wrapUnitDialog?.show()
                    }
                }


            }

            specificationContainer -> {
                if (KIND_TYPES.size > 0) {
                    if (wrapSpecificationDialog == null) {
                        val checkPosition = getCheckPosition(KIND_TYPES, specificationEdit)
                        wrapSpecificationDialog = AlertCheckUtil.Builder(context)
                            .addItems(KIND_TYPES)
                            .setSize(v.measuredWidth)
                            .hideDimAmount(true)
                            .setOnItemClickListener { s, i, dialog ->
                                specificationEdit.setText(s)
                                dialog.dismiss()
                            }
                            .setCheckedPosition(checkPosition)
                            .build(v)
                    }
                    wrapSpecificationDialog?.show()
                }
            }

            containSpecContainer -> {
                if (CONTAIN_SPECS.size > 0) {
                    if (childSpecDialog == null) {
                        val checkPosition = getCheckPosition(CONTAIN_SPECS, containSpecEdit)
                        childSpecDialog = AlertCheckUtil.Builder(context)
                            .addItems(CONTAIN_SPECS)
                            .setSize(v.measuredWidth)
                            .hideDimAmount(true)
                            .setOnItemClickListener { s, i, dialog ->
                                containSpecEdit.setText(s)
                                dialog.dismiss()
                            }
                            .setCheckedPosition(checkPosition)
                            .build(v)
                    }
                    childSpecDialog?.show()
                }


            }


        }
    }


}