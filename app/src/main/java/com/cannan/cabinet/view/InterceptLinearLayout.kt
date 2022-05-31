package com.cannan.cabinet.view

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.widget.LinearLayout

/**
 * @author Ming
 * 2022/5/31
 *
 */
class InterceptLinearLayout(context: Context, attrs: AttributeSet) : LinearLayout(context, attrs) {

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        return true
    }
}