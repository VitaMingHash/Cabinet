package com.cannan.cabinet.window

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.TypedValue
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.cannan.cabinet.R
import com.cannan.lib.clickSingle
import com.lxj.xpopup.core.AttachPopupView
import com.lxj.xpopup.interfaces.OnSelectListener

class OptionListView(context: Context, optionList: Array<String>, onSelectListener: OnSelectListener?) : AttachPopupView(context) {


    val mOptionList: Array<String>
    val mOnSelectListener: OnSelectListener?

    init {
        mOptionList = optionList
        mOnSelectListener = onSelectListener
    }


    override fun getImplLayoutId(): Int {
        return R.layout.layout_option_list
    }

    lateinit var mRecyclerView: RecyclerView
    override fun onCreate() {
        super.onCreate()
        mRecyclerView = findViewById(R.id.option_list_rlv)
        mRecyclerView.addItemDecoration(DividerItemDecoration())
        mRecyclerView.adapter = OptionListAdater()
    }


    class DividerItemDecoration : RecyclerView.ItemDecoration() {
        val linePaint = Paint()
        val lineHeight = 1

        init {
            linePaint.setColor(Color.parseColor("#CBCFD6"))
            linePaint.setStyle(Paint.Style.FILL);

        }

        override fun onDraw(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {


            for (i in 0 until parent.childCount) {
                val child = parent.getChildAt(i)
                val position = parent.getChildAdapterPosition(child)
                if (position>0){
                    c.drawRect(child.left.toFloat(), child.top.toFloat(), child.right.toFloat(), (child.top + lineHeight).toFloat(), linePaint)
                }

            }
        }


    }


    class OptionListHolder(itemView: View) : RecyclerView.ViewHolder(itemView)
    inner class OptionListAdater : RecyclerView.Adapter<OptionListHolder>() {


        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OptionListHolder {
            val textView = TextView(parent.context)
            textView.setTextSize(TypedValue.COMPLEX_UNIT_PX, 20f)
            textView.setTextColor(Color.parseColor("#262A30"))
            textView.layoutParams = RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    48
            )
            textView.setPadding(14, 0, 0, 0)
            textView.gravity = Gravity.CENTER_VERTICAL
            return OptionListHolder(textView);
        }

        override fun onBindViewHolder(holder: OptionListHolder, position: Int) {
            (holder.itemView as TextView).setText(mOptionList[position])
            holder.itemView.clickSingle {
                mOnSelectListener?.onSelect(position, mOptionList[position])
                dialog.dismiss()
            }


        }

        override fun getItemCount(): Int {
            return mOptionList.size
        }


    }


}