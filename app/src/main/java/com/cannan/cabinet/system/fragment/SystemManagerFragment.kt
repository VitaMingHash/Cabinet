package com.cannan.cabinet.system.fragment

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.cannan.cabinet.*
import com.cannan.cabinet.camera.CameraManager
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.InfoRecordEvent
import com.cannan.cabinet.event.UpdateConfigEvent
import com.cannan.cabinet.login.activity.FaceRegisterActivity
import com.cannan.cabinet.login.activity.FingerRegisterActivity
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.window.EditDrugPopupView
import com.cannan.cabinet.window.EditPersonPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.fragment_system_manager.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe

class SystemManagerFragment : BaseFragment() {

    companion object {
        val MENU_ITEMS = arrayOf(
            "人员管理",
            "药品管理",
            "药柜管理",
            "字典管理",
            "参数配置",
            "报警管理",
            "系统日志",
            "关于系统"
        )
        val MENU_ICONS = arrayOf(
            R.mipmap.ic_system_menu_person,
            R.mipmap.ic_system_menu_drug,
            R.mipmap.ic_system_menu_cabinet,
            R.mipmap.ic_system_menu_dictionary,
            R.mipmap.ic_system_menu_param,
            R.mipmap.ic_system_menu_warn,
            R.mipmap.ic_system_menu_log,
            R.mipmap.ic_system_menu_about
        )


    }

    var mFragmentList = arrayListOf<Fragment>()
    var mLastSelectedMenu: View? = null
    var mPageIndex = 0
    var mParameterData = ParameterData()
    var mPersonEditPopView: EditPersonPopupView? = null


    override fun getLayoutId(): Int {


        return R.layout.fragment_system_manager

    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        EventBus.getDefault().register(this)
        initToolBar()
        initFragments();
        initMenu()


    }

    override fun onDestroyView() {
        EventBus.getDefault().unregister(this)
        super.onDestroyView()
    }

    private fun initToolBar() {
        back_img.clickSingle() {
            parentFragmentManager.popBackStack()
        }
        add_param_tv.clickSingle {

            context?.let {
                when (mPageIndex) {
                    0 -> {
                        //新增人员
                        PopManager.showEditPop(EditPersonPopupView(it, null))
                    }
                    1 -> {
                        PopManager.showEditPop(EditDrugPopupView(it, null))

                    }
                    7 -> {
                        CameraManager().login(activity as MainActivity)
                    }
                }


            }


        }
    }

    private fun initFragments() {
        if (mFragmentList.size > 0) {
            mFragmentList.clear()
        }
        mFragmentList.add(PersonFragment())
        mFragmentList.add(DrugFragment())
        mFragmentList.add(CabinetFragment())
        mFragmentList.add(DictionaryFragment())
        mFragmentList.add(ParameterFragment())
        mFragmentList.add(WarnFragment())
        mFragmentList.add(LogFragment())
        mFragmentList.add(AboutFragment())
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun initMenu() {
        val iconWidth = 24
        val iconPad = 10
        for (item in MENU_ITEMS.withIndex()) {
            val menuView = TextView(context)
            menuView.setText(item.value)
            val leftIcon = resources.getDrawable(MENU_ICONS[item.index], null)
            leftIcon.setBounds(0, 0, iconWidth, iconWidth)
            menuView.compoundDrawablePadding = iconPad
            menuView.setCompoundDrawables(
                leftIcon,
                null,
                null,
                null
            )
            menuView.tag = item.index
            menuView.clickSingle {
                menuView?.tag?.let {
                    it as Int
                    mPageIndex = it
                    setMenuSelect(menuView)
                    showChildFragment(mFragmentList[it])

                }
            }
            menuView.gravity = Gravity.CENTER_VERTICAL
            menuView.setPadding(
                15,
                0,
                0,
                0
            )
            menuView.setTextSize(TypedValue.COMPLEX_UNIT_PX, 16f)
            val param = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                50
            )
            system_manager_menu_container.addView(menuView, param)
        }
        system_manager_menu_container.post {
            system_manager_menu_container.getChildAt(0).callOnClick()
        }
    }

    override fun initData() {
        initParamKey(null)
    }

    private fun showChildFragment(childFragment: Fragment) {
        val transaction = childFragmentManager.beginTransaction()

        for (f in mFragmentList) {
            if (f == childFragment) {
                if (f.isAdded) {
                    transaction.show(childFragment)
                } else {
                    transaction.add(R.id.system_manager_content_container, childFragment)

                }
            } else {
                if (f.isVisible) {
                    transaction.hide(f)
                }
            }
        }

        transaction.commit()


    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun setMenuSelect(view: View) {
        mLastSelectedMenu?.apply {
            background = null
        }
        view.background = resources.getDrawable(R.drawable.menu_btn_bg, null)
        mLastSelectedMenu = view
        when (mPageIndex) {
            0, 1, 7 -> {
                add_param_tv.visibility = View.VISIBLE
                if (mPageIndex == 0) {
                    add_param_tv.setText("新增人员")
                } else if (mPageIndex == 1) {
                    add_param_tv.setText("新增药品")
                } else if (mPageIndex == 7) {
                    add_param_tv.setText("视频调试")
                }
                if (mPageIndex == 1) {
                    initParamKey(null)
                }
            }


            else -> add_param_tv.visibility = View.GONE

        }
    }

    @Subscribe
    fun initParamKey(paramEvent: UpdateConfigEvent?) {
        Constant.KIND_TYPES.clear()
        Constant.UNIT_TYPES.clear()
        Constant.KIND_MAP.clear()
        Constant.UNIT_MAP.clear()
        Constant.LAYOUT_TYPES.clear()
        (context as BaseActivity).pool {
            val paramsList = mParameterData.initData()
            paramsList.forEach {
                if (it.status) {
                    when (it.keyValue) {
                        Constant.getPostType()[KIND] -> {
                            if (!Constant.KIND_TYPES.contains(it.key)) {
                                Constant.KIND_TYPES.add(it.key)
                                Constant.KIND_MAP.put(it.key, it.v)
                            }
                        }
                        Constant.getPostType()[UNIT] -> {
                            if (!Constant.UNIT_TYPES.contains(it.key)) {
                                Constant.UNIT_TYPES.add(it.key)
                                Constant.UNIT_MAP.put(it.key, it.v)
                            }

                        }
                        Constant.getPostType()[LAYOUT] -> {
                            if (!Constant.LAYOUT_TYPES.contains(it.key)) {
                                Constant.LAYOUT_TYPES.add(it.key)
                            }

                        }
                    }
                }
            }
        }


    }

    @Subscribe
    fun startRecord(event: InfoRecordEvent) {
        mPersonEditPopView = event.window
        if (event.isFinger) {
            recordFinger(event.codeName)
        } else {
            recordFace(event.codeName)
        }
    }

    fun recordFinger(codeName: String) {
        val intent = Intent(context, FingerRegisterActivity::class.java)
        intent.putExtra(DATA, codeName)
        fingerLauncher.launch(intent)
    }

    fun recordFace(codeName: String) {
        val intent = Intent(context, FaceRegisterActivity::class.java)
        intent.putExtra(DATA, codeName)
        faceLauncher.launch(intent)


    }

    private val faceLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == FACE_CODE) {
                val faceTokenStr = result.data?.getStringExtra(DATA) ?: ""
                val headerUrl = result.data?.getStringExtra(DATA2) ?: ""
                LogUtil.e("1111", faceTokenStr)
                LogUtil.e("2222", headerUrl)
                mPersonEditPopView?.setFaceInfo(faceTokenStr, headerUrl)
            }
        }

    private val fingerLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == FINGER_CODE) {
                val fingerTokenStr = result.data?.getStringExtra(DATA) ?: ""
                mPersonEditPopView?.setFingerInfo(fingerTokenStr)
            }
        }


}