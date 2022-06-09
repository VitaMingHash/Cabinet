package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.View
import android.widget.EditText
import android.widget.TextView
import com.cannan.cabinet.*
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.UpdateDrawerEvent
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.lib.utils.MainLooper
import org.greenrobot.eventbus.EventBus

class EditDrawerPoupView(context: Context, cabinetBean: CabinetBean, drugBean: DrugBean?) : BaseEditPopupView(context), View.OnClickListener {

    val mCabinetBean: CabinetBean
    var mDrugBean: DrugBean? = null

    init {
        mCabinetBean = cabinetBean
        mDrugBean = drugBean
    }

    lateinit var mCodeEdit: EditText

    lateinit var mCodeWrap: View
    lateinit var mClassTv: TextView
    lateinit var mSpecTv: TextView
    lateinit var mLayoutEdit: EditText
    lateinit var mLayoutWrap: View
    lateinit var mSaveTv: TextView
    lateinit var mClearTv: TextView
    var mDrugCode: String = ""
    var mWidth: Int = 0
    var mHeight: Int = 0
    var mDrugCodeList = arrayListOf<String>()


    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_drawer
    }

    override fun getTitle(): String {

        return mCabinetBean.deviceName
    }

    override fun initView() {
        mCodeEdit = findViewById(R.id.edit_drawer_code)
        mCodeWrap = findViewById(R.id.edit_drawer_code_container)
        mClassTv = findViewById(R.id.edit_drawer_classname)
        mSpecTv = findViewById(R.id.edit_drawer_specification)
        mLayoutEdit = findViewById(R.id.edit_drawer_layout)
        mLayoutWrap = findViewById(R.id.edit_drawer_layout_container)
        mSaveTv = findViewById(R.id.edit_drawer_save)
        mClearTv = findViewById(R.id.edit_drawer_clear)
        mCodeWrap.setOnClickListener(this)
        mLayoutWrap.setOnClickListener(this)
        mCodeEdit.setText(mCabinetBean.drugCode)
        mLayoutEdit.setText(mCabinetBean.width.toString() + "*" + mCabinetBean.height.toString())
        mDrugBean?.let {
            mClassTv.setText(it.name)
            submit {
                val drugList = Bs.instance.getDrugDao().getAllDrug()
                mDrugCodeList.clear()
                drugList.value?.forEach {
                    if (!mDrugCodeList.contains(it.drugCode)) {
                        mDrugCodeList.add(it.drugCode)
                    }
                }
                val intMap = ParameterData().getValueToParameterMapIntMap()
                MainLooper.runOnUiThread {
                    mSpecTv.setText(intMap[KIND]?.get(it.kind)?.key)
                }

            }
        }

        mSaveTv.setOnClickListener {

            submit {
                val dao = Bs.instance.getCabinetDao()
                mCabinetBean.apply {
                    drugCode = mDrugCode
                    width = mWidth
                    height = mHeight
                }
                dao.update(mCabinetBean)
                EventBus.getDefault().post(UpdateDrawerEvent(mCabinetBean))
            }


        }
        mClearTv.setOnClickListener {

            AlertUtil.Builder(it.context)
                    .setTitle("清空确认")
                    .setContent("「" + mCabinetBean.deviceName + "」的药品「" + mClassTv.text.toString() + "」信息将被清空，请确定是否清空？")
                    .setLeft("取消")
                    .setLeftClickListener { l ->
                        l.dismiss()
                    }
                    .setRight("确认")
                    .setRightClickListener { r ->
                        mCodeEdit.setText(null)
                        mClassTv.setText(null)
                        mSpecTv.setText(null)
                        mDrugCode = ""
                        r.dismiss()
                    }
                    .build()


        }

    }


    override fun onClick(v: View?) {
        when (v) {
            mCodeWrap -> {

                PopManager.showOption(
                        context,
                        v,
                        mDrugCodeList,
                        object : PopManager.OnItemSelectListener {
                            override fun onItemSelected(position: Int, content: String) {
                                mDrugCode = content
                            }

                        }
                )


            }
            mLayoutWrap -> {

                PopManager.showOption(
                        context,
                        v,
                        Constant.LAYOUT_TYPES,
                        object : PopManager.OnItemSelectListener {
                            override fun onItemSelected(position: Int, content: String) {
                                val layoutArray = content.split("*")
                                if (layoutArray.size >= 2) {
                                    mWidth = layoutArray[0].toInt()
                                    mHeight = layoutArray[1].toInt()
                                }

                            }

                        }
                )

            }

        }

    }
}