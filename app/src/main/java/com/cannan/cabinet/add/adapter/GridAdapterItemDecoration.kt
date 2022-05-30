package com.cannan.cabinet.add.adapter

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

/**
 * @author Ming
 * 2022/5/29
 *
 */
class GridAdapterItemDecoration: RecyclerView.ItemDecoration() {

    override fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State) {
        super.getItemOffsets(outRect, view, parent, state)
        outRect.bottom = 0
        outRect.left = 0
        outRect.right = 0
        outRect.top = 0
    }
}