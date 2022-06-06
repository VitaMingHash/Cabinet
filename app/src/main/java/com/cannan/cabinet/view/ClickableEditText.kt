package com.cannan.cabinet.view

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent

class ClickableEditText(
        context: Context, attrs: AttributeSet?, defStyleAttr: Int) : androidx.appcompat.widget.AppCompatEditText(
        context, attrs, defStyleAttr) {

    constructor(context: Context) : this(context, null, 0)
    constructor(context: Context, attrs: AttributeSet?) : this(context, attrs, 0)


    override fun onTouchEvent(event: MotionEvent?): Boolean {
        if (!isEnabled) {
            return false
        }
        return super.onTouchEvent(event)
    }


}