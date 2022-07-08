package com.cannan.cabinet.system.activity

import com.cannan.cabinet.R
import com.cannan.cabinet.system.fragment.*
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseActivity
import kotlinx.android.synthetic.main.activity_system_main.*

/**
 * @author Ming
 * 2022/5/18
 *
 */
class SystemMainActivity : BaseActivity() {
    override fun getLayoutId(): Int {
        return R.layout.activity_system_main
    }

    override fun initView() {
        person.clickSingle {
            supportFragmentManager.beginTransaction().replace(R.id.fragmentRL, PersonFragment()).commit()
        }
        drug.clickSingle {
            supportFragmentManager.beginTransaction().replace(R.id.fragmentRL, DrugFragment()).commit()
        }
        cabinet.clickSingle {
            supportFragmentManager.beginTransaction().replace(R.id.fragmentRL, CabinetFragment()).commit()
        }
        parameter.clickSingle {
            supportFragmentManager.beginTransaction().replace(R.id.fragmentRL, ParameterFragment()).commit()
        }
        system.clickSingle() {
            supportFragmentManager.beginTransaction().replace(R.id.fragmentRL, SystemFragment()).commit()
        }

    }

    override fun initData() {
        supportFragmentManager.beginTransaction().replace(R.id.fragmentRL, ParameterFragment()).commit()
    }

    private fun removeAll() {

    }
}