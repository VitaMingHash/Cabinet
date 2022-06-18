package com.cannan.cabinet.system.fragment

import android.os.Bundle
import android.view.View
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.USER_PER_PAGE_COUNT
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.event.AppLOG
import com.cannan.cabinet.event.UpdateUserListEvent
import com.cannan.cabinet.pool
import com.cannan.cabinet.system.adapter.PersonFragmentAdapter
import com.cannan.lib.utils.LogUtil
import com.cannan.lib.utils.MainLooper
import kotlinx.android.synthetic.main.fragment_person.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

/**
 * @author Ming
 * 2022/5/18
 *
 */
class PersonFragment : BasePageFragment() {
    lateinit var adapter: PersonFragmentAdapter
    var parameterData = ParameterData()

    override fun getLayoutId(): Int {
        return R.layout.fragment_person
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        super.initView(view, savedInstanceState)
        EventBus.getDefault().register(this)
    }

    override fun onDestroyView() {
        EventBus.getDefault().unregister(this)
        super.onDestroyView()
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun updateData(event: UpdateUserListEvent) {
        if (event.isNewPerson) {
            initUsers()
        } else {
            showPage(mPageNum)
        }

    }


    override fun initData() {
        adapter = PersonFragmentAdapter()
        person_manager_rlv.adapter = adapter
        initUsers()

    }


    private fun initUsers() {
        pool {

            val dao = Bs.instance.getUserDao()
            mToalSize = dao.getUserCount()
            if (mToalSize > 0) {
                mMaxPageNum = getMaxPage(USER_PER_PAGE_COUNT)
                AppLOG.printMessage("toalSzie__" + mToalSize + "__maxPageNum__" + mMaxPageNum)
                MainLooper.runOnUiThread {
                    if (isInit) {
                        isInit = false
                        mPageNum = 1
                    }
                    showPage(mPageNum)
                    initSwitchPage()
                }

            }


        }
    }

    override fun showPage(pageNum: Int) {
        LogUtil.e("展示页数", pageNum)
        if (mMaxPageNum >= pageNum) {
            pool {
                val currentPageUsers = Bs.instance.getUserDao().getAllUserByPage(pageNum)
                MainLooper.runOnUiThread {
                    adapter.setData(currentPageUsers.toMutableList())
                }
            }

        }


    }

    override fun onHiddenChanged(hidden: Boolean) {
        if (!hidden) {
            initUsers()
        }
    }


}