package com.cannan.cabinet.view

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import androidx.recyclerview.widget.RecyclerView

class LineItemDecoration : RecyclerView.ItemDecoration() {
    private var mPaint: Paint

    init {
        mPaint = Paint()
        mPaint.setColor(Color.parseColor("#10297FF9"))

    }


    override fun onDrawOver(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {

        for (i in 0 until parent.childCount) {
            val child = parent.getChildAt(i)
            c.drawRect(parent.left.toFloat(), (child.bottom - 1).toFloat(), parent.right.toFloat(), child.bottom.toFloat(), mPaint)


        }

    }


}