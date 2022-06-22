package com.cannan.cabinet.window

import android.content.Context
import android.text.TextUtils
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.core.content.ContextCompat
import com.cannan.cabinet.*
import com.cannan.cabinet.data.CabinetData
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.event.UpdateDrawerEvent
import com.cannan.cabinet.room.bean.CabinetBean
import com.cannan.cabinet.room.bean.DrugBean
import com.cannan.cabinet.room.bean.ParameterBean
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.utils.MainLooper
import org.greenrobot.eventbus.EventBus

class EditDrawerPoupView(
    context: Context,
    cabinetBean: CabinetBean,
    drugBean: DrugBean?,
    var cabinetData: CabinetData
) :
    BaseEditPopupView(context), View.OnClickListener {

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
    lateinit var mLayoutWrap: ViewGroup
    lateinit var isRecyclerDrawer: LinearLayout
    lateinit var fl: FrameLayout
    lateinit var img: ImageView
    var isRecycler = false

    //    lateinit var mSaveTv: TextView
//    lateinit var mClearTv: TextView
    var mDrugCode: String = ""
    var mDrugCodeList = arrayListOf<String>()
    var intMap: MutableMap<String, MutableMap<Int, ParameterBean>>? = null

    override fun isSaveEnable(): Boolean {
        return !TextUtils.isEmpty(mCodeEdit.text) && !TextUtils.isEmpty(mLayoutEdit.text)
    }

    override fun getImplLayoutId(): Int {
        return R.layout.layout_edit_drawer
    }

    override fun getTitle(): String {

        return mCabinetBean.deviceName
    }

    override fun initView() {
        var recyclerAble = true
        cabinetData.cabinetToDrawerListMap[mCabinetBean.paramCode]?.forEach {
            if (it.type == 4) {
                recyclerAble = false
                return@forEach
            }
        }
        mCodeEdit = findViewById(R.id.edit_drawer_code)
        mCodeWrap = findViewById(R.id.edit_drawer_code_container)
        mClassTv = findViewById(R.id.edit_drawer_classname)
        mSpecTv = findViewById(R.id.edit_drawer_specification)
        mLayoutEdit = findViewById(R.id.edit_drawer_layout)
        mLayoutWrap = findViewById(R.id.edit_drawer_layout_container)
        isRecyclerDrawer = findViewById(R.id.isRecyclerDrawer)
        img = findViewById(R.id.img)
        fl = findViewById(R.id.fl)
        mCodeEdit.addTextChangedListener(this)
        mLayoutEdit.addTextChangedListener(this)
//        mSaveTv = findViewById(R.id.edit_drawer_save)
//        mClearTv = findViewById(R.id.edit_drawer_clear)
        mCodeWrap.setOnClickListener(this)
        mLayoutWrap.setOnClickListener(this)
        val child = mLayoutWrap.getChildAt(1)
        child.visibility = if (Constant.LAYOUT_TYPES.size > 0) View.VISIBLE else View.INVISIBLE
        mDrugCode = mCabinetBean.drugCode
        mCodeEdit.setText(mCabinetBean.drugCode)
        mLayoutEdit.setText(mCabinetBean.layout)
        if (mDrugBean != null) {
            mClassTv.setText(mDrugBean?.name)
        }

        if (mCabinetBean.type == 4) {
            isRecycler = true
            fl.visibility = View.VISIBLE
            mCodeEdit.isClickable = false
            mClassTv.isClickable = false
            mSpecTv.isClickable = false
            mLayoutEdit.isClickable = false
            mLayoutWrap.isClickable = false
            mCodeWrap.isClickable = false
            save_tv?.isEnabled = true
            img.setImageDrawable(ContextCompat.getDrawable(context, R.mipmap.checked))
        }
        submit {
            val drugList = Bs.instance.getDrugDao().getAllDrugs()
            mDrugCodeList.clear()
            drugList.forEach {
                if (it.deleted == 0 && it.status == 1 && !mDrugCodeList.contains(it.drugCode)) {
                    mDrugCodeList.add(it.drugCode)
                }
            }
            AppLOG.printMessage("submit ___code__" + mDrugCodeList.size)
            intMap = ParameterData().getValueToParameterMapIntMap()
            AppLOG.printMessage(
                "initMap__" + intMap?.size
            )
            if (mDrugBean != null) {
                MainLooper.runOnUiThread {
                    mSpecTv.setText(
                        intMap!![KIND]?.get(mDrugBean?.kind)?.key + "(" + intMap!![UNIT]?.get(
                            mDrugBean?.unit
                        )?.key + ")"
                    )
                }
            }
        }

        isRecyclerDrawer.clickSingle {
            if (!recyclerAble) {
                ToastUtil.create(ToastType.FALSE, "已有回收抽屉", context)
                return@clickSingle
            }
            isRecycler = !isRecycler
            if (isRecycler) {
                fl.visibility = View.VISIBLE
                mCodeEdit.isClickable = false
                mClassTv.isClickable = false
                mSpecTv.isClickable = false
                mLayoutEdit.isClickable = false
                mLayoutWrap.isClickable = false
                mCodeWrap.isClickable = false
                save_tv?.isEnabled = true
                img.setImageDrawable(ContextCompat.getDrawable(context, R.mipmap.checked))
            } else {
                fl.visibility = View.GONE
                mCodeEdit.isClickable = true
                mClassTv.isClickable = true
                mSpecTv.isClickable = true
                mLayoutEdit.isClickable = true
                mLayoutWrap.isClickable = true
                mCodeWrap.isClickable = true
                save_tv?.isEnabled = isSaveEnable()
                img.setImageDrawable(ContextCompat.getDrawable(context, R.mipmap.uncheck))
            }
        }

//        mSaveTv.setOnClickListener {
//
//
//        }
//        mClearTv.setOnClickListener {
//
//            AlertUtil.Builder(it.context)
//                .setTitle("清空确认")
//                .setContent("「" + mCabinetBean.deviceName + "」的药品「" + mClassTv.text.toString() + "」信息将被清空，请确定是否清空？")
//                .setLeft("取消")
//                .setLeftClickListener { l ->
//                    l.dismiss()
//                }
//                .setRight("确认")
//                .setRightClickListener { r ->
//                    mCodeEdit.setText(null)
//                    mClassTv.setText(null)
//                    mSpecTv.setText(null)
//                    dialog.dismiss()
//                    r.dismiss()
//                    submit {
//                        val dao = Bs.instance.getCabinetDao()
//                        mDrugCode = ""
//                        mCabinetBean.apply {
//                            drugCode = mDrugCode
//                        }
//                        dao.update(mCabinetBean)
//                        EventBus.getDefault().post(UpdateDrawerEvent(mCabinetBean))
//                    }
//
//                }
//                .build()
//                .show()
//
//
//        }
        save_tv?.isEnabled = isSaveEnable()
    }

    override fun saveEditInfo() {
        dialog.dismiss()
        val layoutStr = mLayoutEdit.text.toString()
        submit {
            val dao = Bs.instance.getCabinetDao()
            if (isRecycler) {
                mCabinetBean
            }
            mCabinetBean.apply {
                if (isRecycler) {
                    mCabinetBean.type = 4
                    drugCode = ""
                } else {
                    mCabinetBean.type = 2
                    drugCode = mDrugCode
                    layout = layoutStr
                    if (layoutStr.isNotEmpty()) {
                        width = layoutStr.split("*")[0].toInt()
                        height = layoutStr.split("*")[1].toInt()
                    }
                }
            }
            AppLOG.printMessage("code__" + mCabinetBean.drugCode + "__layout__" + mCabinetBean.layout)
            dao.update(mCabinetBean)
            EventBus.getDefault().post(UpdateDrawerEvent(mCabinetBean))
        }


    }


    override fun onClick(v: View?) {
        when (v) {
            mCodeWrap -> {
                val position = getCheckPosition(mDrugCodeList, mCodeEdit)
                PopManager.showOption(position, context, v,
                    mDrugCodeList,
                    object : PopManager.OnItemSelectListener {
                        override fun onItemSelected(position: Int, content: String) {
                            mDrugCode = content
                            mCodeEdit.setText(content)
                            submit {
                                val drugBean = Bs.instance.getDrugDao().getDrugBean(mDrugCode)
                                MainLooper.runOnUiThread {
                                    mClassTv.setText(drugBean.name)
                                    mSpecTv.setText(
                                        intMap!![KIND]?.get(drugBean?.kind)?.key + "(" + intMap!![UNIT]?.get(
                                            drugBean?.unit
                                        )?.key + ")"
                                    )
                                }


                            }
                        }

                    }
                )


            }
            mLayoutWrap -> {
                if (Constant.LAYOUT_TYPES.size <= 0) {
                    return
                }
                val position = getCheckPosition(Constant.LAYOUT_TYPES, mLayoutEdit)
                PopManager.showOption(
                    position,
                    context,
                    v,
                    Constant.LAYOUT_TYPES,
                    object : PopManager.OnItemSelectListener {
                        override fun onItemSelected(position: Int, content: String) {
                            mLayoutEdit.setText(content)
                        }

                    }
                )

            }

        }

    }
}