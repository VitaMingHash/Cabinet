package com.cannan.cabinet.system.fragment

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import com.cannan.cabinet.*
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.UpdateUserListEvent
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.system.adapter.PersonFragmentAdapter
import com.cannan.cabinet.window.EditPersonPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.framework.BaseFragment
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_person.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import java.util.*

/**
 * @author Ming
 * 2022/5/18
 *
 */
class PersonFragment : BasePageFragment() {
    lateinit var adapter: PersonFragmentAdapter
    var parameterData = ParameterData()
    private var allPersonList: List<UserBean>? = null
    private val pagePersonSize = 6//一页6条数据

    override fun getLayoutId(): Int {
        return R.layout.fragment_person
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        super.initView(view, savedInstanceState)
        EventBus.getDefault().register(this)
//        person_manager_next.setOnClickListener(switchPageListener)
//        person_manager_pre.setOnClickListener(switchPageListener)
//        view.postDelayed(Runnable {
//            PopManager.showEditPop(EditPersonPopupView(view.context, null))
//
//        }, 2000)
    }

    override fun onDestroyView() {
        EventBus.getDefault().unregister(this)
        super.onDestroyView()
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun updateData(event: UpdateUserListEvent) {
        getPersonData()
    }


    override fun initData() {
        adapter = PersonFragmentAdapter()
        person_manager_rlv.adapter = adapter
        getPersonData()
    }


    private fun getPersonData() {
        pool {
            allPersonList = Bs.instance.getUserDao().getAllUser()
            if (allPersonList != null && allPersonList?.size!! > 0) {

                mToalSize = allPersonList?.size!!
                mMaxPageNum = (mToalSize / pagePersonSize) + 1
                MainLooper.runOnUiThread {
                    mPageNum = 1
                    showPage(mPageNum)
                    initSwitchPage()
                }
            }


        }
    }

    override fun showPage(pageNum: Int) {
        allPersonList?.let {
            if (mMaxPageNum >= pageNum) {
                val startIndex = (pageNum - 1) * pagePersonSize
                if (mToalSize > startIndex) {
                    val endIndex = Math.min(pageNum * pagePersonSize, mToalSize);
                    val currentPageItems = it.subList(startIndex, endIndex).toMutableList()
                    adapter.setData(currentPageItems)
                }

            }
        }


    }


    private fun createDialog() {
        var builder = AlertDialog.Builder(activity, R.style.dialog_style)
        var dialog: AlertDialog = builder.create()
        var view = View.inflate(activity, R.layout.dialog_system_person_add, null)
        var ll = view?.findViewById<LinearLayout>(R.id.dialog_ll)

        var codeName = view?.findViewById<EditText>(R.id.codeName)
        var pwd = view?.findViewById<EditText>(R.id.pwd)
        var role = view?.findViewById<TextView>(R.id.role)
        var name = view?.findViewById<EditText>(R.id.name)
        var position = view?.findViewById<TextView>(R.id.position)

        var dialog_first_btn = view?.findViewById<TextView>(R.id.dialog_first_btn)
        var dialog_second_btn = view?.findViewById<TextView>(R.id.dialog_second_btn)
        role?.setOnClickListener {
            createRoleBubble(role)
        }
        position?.setOnClickListener {
            createPositionBubble(position)
        }

        dialog_first_btn?.setOnClickListener {
            dialog.dismiss()
        }

//
//
//        dialog_second_btn?.setOnClickListener {
//            var user = UserBean(name?.text.toString(), codeName?.text.toString(), parameterData.valueToParameterMapStringMap[POSITION]?.get(position?.text.toString())?.v!!.toInt(),parameterData.valueToParameterMapStringMap[ROLE]?.get(role?.text.toString())?.v!!.toInt(),"",true,"","",0,0,"","")
//            dialog.dismiss()
//            pool {
//                Bs.instance.getUserDao().insert(user)
//                getData()
//            }
//        }
//        dialog?.setView(view)
//        dialog.show()
//        var lp = ll?.layoutParams as FrameLayout.LayoutParams
//        lp.width = 500.px
//        lp.height = 260.px
//        ll.layoutParams = lp
    }

    private fun createRoleBubble(v: TextView) {
//        BubbleWindow.Builder(activity)
//                .apply {
//                    parameterData.valueToParameterMapList[ROLE]?.forEach {
//                        this.setItemView(TextItemView(activity, it.key, it.key))
//                    }
//                }
//                .setOnItemClick { tag, i, bubbleWindow ->
//                    v.text = tag
//                    bubbleWindow.dismiss()
//                }
//                .setDirection(Direction.TOP)
//                .build()
//                .show(v)
    }

    private fun createPositionBubble(v: TextView) {
//        BubbleWindow.Builder(activity)
//                .apply {
//                    parameterData.valueToParameterMapList[POSITION]?.forEach {
//                        this.setItemView(TextItemView(activity, it.key, it.key))
//                    }
//                }
//                .setOnItemClick { tag, i, bubbleWindow ->
//                    v.text = tag
//                    bubbleWindow.dismiss()
//                }
//                .setDirection(Direction.TOP)
//                .build()
//                .show(v)
    }


}