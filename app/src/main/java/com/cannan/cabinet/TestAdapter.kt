package com.cannan.cabinet

import com.cannan.cabinet.view.multisteList.BaseSecondListAdapter
import com.cannan.cabinet.view.multisteList.ViewHolder

/**
 * @author Ming
 * 2022/5/9
 *
 */
class TestAdapter : BaseSecondListAdapter<ChildBean>() {
    override fun setLayout(): Int {
        return R.layout.item1
    }

    override fun setSecondLayout(): Int {
        return R.layout.item2
    }

    override fun setSecondTitleLayout(): Int {
        return 0
    }

    override fun onBind(holder: ViewHolder, position: Int, viewType: Int) {
        when (viewType) {
            FIRST -> {
                var bean = showList[position] as TestBean<ChildBean>
                holder.setText(R.id.name, bean.name)
                holder.setText(R.id.age, bean.age.toString())
            }

            SECOND -> {
                var bean = showList[position] as ChildBean
                holder.setText(R.id.address, bean.address)
                holder.setText(R.id.city, bean.city)

            }
        }
    }


}