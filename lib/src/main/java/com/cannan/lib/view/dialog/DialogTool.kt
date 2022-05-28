package com.cannan.lib.view.dialog

import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.*
import com.cannan.lib.R
import com.cannan.lib.dp
import com.cannan.lib.log
import com.cannan.lib.px
import com.cannan.lib.utils.LogUtil

/**
 * @author Ming
 * 2022/5/9
 *
 */
class DialogTool {
    private var activity: Context? = null
    private var dialog: AlertDialog? = null
    private var type: Type = Type.COMMON
    private var contentType = ContentType.STR
    private var view: View? = null
    private var width = 0
    private var height = 0
    private var leftBtn: ClickBean? = null
    private var centerBtn: ClickBean? = null
    private var rightBtn: ClickBean? = null
    var dialog_edittext: EditText? = null
    private var titleStr = "提示"
    private var contentStr = "内容"

    companion object {

    }

    class Build(activity: Context) {
        private var dialogTool: DialogTool? = null

        init {
            dialogTool = DialogTool()
            dialogTool?.activity = activity
        }

        /**
         * 弹窗宽高 单位dp
         */
        fun setSize(width: Int, height: Int): Build {
            dialogTool?.width = width
            dialogTool?.height = height
            return this
        }

        fun setType(type: Type): Build {
            dialogTool?.type = type
            return this
        }

        fun setContentType(contentType: ContentType): Build {
            dialogTool?.contentType = contentType
            return this
        }


        fun setTitleStr(titleStr: String): Build {
            dialogTool?.titleStr = titleStr
            return this
        }

        fun setContentStr(contentStr: String): Build {
            dialogTool?.contentStr = contentStr
            return this
        }

        fun setLeftButtonMsg(clickBean: ClickBean): Build {
            dialogTool?.leftBtn = clickBean
            return this
        }


        fun setCenterButtonMsg(clickBean: ClickBean): Build {
            dialogTool?.centerBtn = clickBean
            return this
        }

        fun setRightButtonMsg(clickBean: ClickBean): Build {
            dialogTool?.rightBtn = clickBean
            return this
        }

        fun build(): DialogTool? {
            dialogTool?.create()
            return dialogTool
        }

    }

    private fun create() {
        var builder = AlertDialog.Builder(activity, R.style.dialog_style)
        dialog = builder.create()
        when (type) {
            Type.COMMON -> {
                view = View.inflate(activity, R.layout.dialog_common, null)
                var dialog_title = view?.findViewById<TextView>(R.id.dialog_title)
                dialog_title?.text = titleStr
                var dialog_singlebottom_ll = view?.findViewById<LinearLayout>(R.id.dialog_singlebottom_ll)
                var dialog_bottom_ll = view?.findViewById<LinearLayout>(R.id.dialog_bottom_ll)
                if (leftBtn != null) {
                    dialog_singlebottom_ll?.visibility = View.GONE
                    dialog_bottom_ll?.visibility = View.VISIBLE

                    var dialog_first_btn = view?.findViewById<TextView>(R.id.dialog_first_btn)
                    dialog_first_btn?.text = leftBtn?.content
                    dialog_first_btn?.setOnClickListener {
                        leftBtn?.dialogClick?.invoke(DialogTool@ this)
                    }

                    var dialog_second_btn = view?.findViewById<TextView>(R.id.dialog_second_btn)
                    dialog_second_btn?.text = rightBtn?.content
                    dialog_second_btn?.setOnClickListener {
                        rightBtn?.dialogClick?.invoke(DialogTool@ this)
                    }
                } else {
                    dialog_bottom_ll?.visibility = View.GONE
                    dialog_singlebottom_ll?.visibility = View.VISIBLE

                    var dialog_single_btn = view?.findViewById<TextView>(R.id.dialog_single_btn)
                    dialog_single_btn?.text = centerBtn?.content
                    dialog_single_btn?.setOnClickListener {
                        centerBtn?.dialogClick?.invoke(DialogTool@ this)
                    }
                }

                when (contentType) {
                    ContentType.EDIT -> {
                        var dialog_content = view?.findViewById<TextView>(R.id.dialog_content)
                        dialog_content?.visibility = View.GONE
                        dialog_edittext = view?.findViewById(R.id.dialog_edittext)
                    }
                    ContentType.STR -> {
                        var dialog_content = view?.findViewById<TextView>(R.id.dialog_content)
                        dialog_content?.visibility = View.VISIBLE
                        dialog_content?.text = contentStr
                        dialog_edittext = view?.findViewById(R.id.dialog_edittext)
                        dialog_edittext?.visibility = View.GONE
                    }
                }

            }

            Type.LIST -> {

            }

            Type.CUSTOMT -> {

            }
        }


        dialog?.setView(view)

    }

    fun show() {
        if (dialog?.isShowing!!) dialog?.dismiss()
        dialog?.show()
        changeSize()
    }

    fun dismiss(){
        LogUtil.e("123123")
        dialog?.dismiss()
    }

    /**
     * 更改弹窗尺寸
     */
    fun changeSize() {
        if (height == 0 || width == 0) return
        var ll = view?.findViewById<LinearLayout>(R.id.dialog_ll)
        var lp = ll?.layoutParams as FrameLayout.LayoutParams
        lp.width = width.px
        lp.height = height.px
        ll.layoutParams = lp
    }

}