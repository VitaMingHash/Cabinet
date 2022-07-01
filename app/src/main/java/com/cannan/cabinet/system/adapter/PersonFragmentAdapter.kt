package com.cannan.cabinet.system.adapter

import android.content.Context
import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Environment
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.cannan.cabinet.Bs
import com.cannan.cabinet.R
import com.cannan.cabinet.data.ParameterData
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.pool
import com.cannan.cabinet.room.bean.UserBean
import com.cannan.cabinet.utils.aop.AlertUtil
import com.cannan.cabinet.utils.aop.toast.ToastType
import com.cannan.cabinet.utils.aop.toast.ToastUtil
import com.cannan.cabinet.window.EditPersonPopupView
import com.cannan.cabinet.window.PopManager
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import com.cannan.lib.utils.MainLooper
import com.cannan.lib.view.alert.AlertToastUtil
import java.io.File

/**
 * @author Ming
 * 2022/5/10
 *
 */
class PersonFragmentAdapter : RecyclerView.Adapter<PersonFragmentAdapter.Holder>() {
    var list: MutableList<UserBean> = mutableListOf()
    var parameterData = ParameterData()
    lateinit var mContext: Context

    fun setData(list: MutableList<UserBean>) {
        this.list.clear()
        this.list.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        mContext = parent.context
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.person_fragment_item, parent, false)
        )
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {

        list[position].let {
            holder.username_tv.text = "用户名 " + it.userName
            holder.name_tv.text = it.name
            if (!TextUtils.isEmpty(it.headImg)) {
                holder.avatar_img.visibility = View.VISIBLE
                val appDir = File(
                    holder.avatar_img.context.getExternalFilesDir(Environment.DIRECTORY_PICTURES)
                        .toString() + "/" + it.headImg
                )
                if (appDir.exists()) {
                    Glide.with(holder.avatar_img.context).load(appDir).into(holder.avatar_img)
                }
                holder.unrecord_tv.visibility = View.INVISIBLE
            } else {
                holder.avatar_img.visibility = View.INVISIBLE
                holder.unrecord_tv.visibility = View.VISIBLE
            }
            holder.role_img.setImageResource(
                if (it.role == 1)
                    R.mipmap.ic_tag_manager
                else
                    R.mipmap.ic_tag_user
            )

            val fingerEnable = !TextUtils.isEmpty(it.fingerToken)
            if (fingerEnable) {
                holder.figger_img.setImageResource(
                    R.mipmap.ic_finger_enable
                )
                holder.figger_tv.setTextColor(Color.parseColor("#297FF9"))
                holder.figger_tv.setText("指纹已录入")
            } else {
                holder.figger_img.setImageResource(
                    R.mipmap.ic_finger_disable
                )
                holder.figger_tv.setTextColor(Color.parseColor("#959BA3"))
                holder.figger_tv.setText("指纹未录入")
            }
            holder.switch_cb.isChecked = it.status
            holder.edit_img.setTag(it)
            holder.edit_img.clickSingle() {

                PopManager.showEditPop(EditPersonPopupView(mContext, list[position]))

            }
            holder.switch_cb.setOnCheckedChangeListener { _, isChecked ->
                updateStatus(it, isChecked)
            }

            if (it.role == 1 && it.userName == "admin") {
                holder.delete_img.visibility = View.INVISIBLE
            } else {
                holder.delete_img.visibility = View.VISIBLE
            }

            holder.delete_img.clickSingle {
                val user = list[position]
                if (user.userName == "admin") {
                    ToastUtil.create(ToastType.FALSE, "管理员无法删除", mContext)
                    return@clickSingle
                }
                AlertUtil.Builder(mContext)
                    .setTitle("删除确认")
                    .setContent("用户「" + user.name + "」的信息将被删除，删除后该用户将无法使用使用系统，是否确定删除？")
                    .setLeft("取消")
                    .setRight("确定")
                    .setLeftClickListener {
                        it.dismiss()
                    }
                    .setRightClickListener {
                        it.dismiss()
                        deleteUserData(user);
                    }.build().show()

            }
        }
    }

    private fun updateStatus(user: UserBean, isChecked: Boolean) {
        (mContext as BaseActivity).pool {
            val userDao = Bs.instance.getUserDao()
            user.status = isChecked
            userDao.updateUser(user)
            refreshData()
        }
    }

    private fun refreshData() {
        MainLooper.runOnUiThread {
            notifyDataSetChanged()
        }

    }

    private fun deleteUserData(user: UserBean) {
        (mContext as BaseActivity).pool {
            val userDao = Bs.instance.getUserDao()
            user.delete = 1
            userDao.updateUser(user)
            list.remove(user)
            refreshData()
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var username_tv = itemView.findViewById<TextView>(R.id.person_item_username)
        var name_tv = itemView.findViewById<TextView>(R.id.person_item_name)
        var role_img = itemView.findViewById<ImageView>(R.id.person_item_role)
        var figger_img = itemView.findViewById<ImageView>(R.id.person_item_finger_img)
        var figger_tv = itemView.findViewById<TextView>(R.id.person_item_finger_tv)
        var avatar_img = itemView.findViewById<ImageView>(R.id.person_item_avatar)
        var unrecord_tv = itemView.findViewById<TextView>(R.id.person_item_avatar_unrecord)
        var switch_cb = itemView.findViewById<CheckBox>(R.id.person_item_switch)
        var edit_img = itemView.findViewById<ImageView>(R.id.person_item_edit)
        var delete_img = itemView.findViewById<ImageView>(R.id.person_item_delete)
    }
}