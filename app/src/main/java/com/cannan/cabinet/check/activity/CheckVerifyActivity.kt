package com.cannan.cabinet.check.activity

import android.content.Intent
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import androidx.core.content.ContextCompat
import com.cannan.cabinet.*
import com.cannan.cabinet.check.bean.ChangeGridBean
import com.cannan.cabinet.view.time.day.TimeDayAlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.mvc.BaseActivity
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_check_verify.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode


/**
 * 无药
 */
const val WITHOUT = 0

/**
 * 光感异常
 */
const val ERR = 2

/**
 * 光感异常 转移
 */
const val ERR_MOVE = 3

/**
 * 有药
 */
const val HAS = 1


class CheckVerifyActivity : BaseActivity() {
    var clickPosition = 0
    var position: Int = 0
    var result: Int? = 0
    var code = 0
    var year = ""
    var month = ""
    var day = ""

    override fun getLayoutId(): Int {
        return R.layout.activity_check_verify
    }

    override fun initView() {
        ll1_iv1.clickSingle {
            if (clickPosition == 0) {
                return@clickSingle
            }
            clickPosition = 0
            if (result == 2) {
                ll1_iv1.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.checked))
                ll1_iv2.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.uncheck))
                altv.visibility = View.GONE
            }
            if (result == 1) {
                ll1_iv1.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.checked))
                ll1_iv2.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.uncheck))
                altv.visibility = View.GONE
                edit.visibility = View.VISIBLE
            }
        }

        ll1_iv2.clickSingle {
            if (clickPosition == 1) {
                return@clickSingle
            }
            clickPosition = 1
            if (result == 2) {
                ll1_iv1.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.uncheck))
                ll1_iv2.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.checked))
                altv.visibility = View.VISIBLE
            }
            if (result == 1) {
                ll1_iv1.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.uncheck))
                ll1_iv2.setImageDrawable(ContextCompat.getDrawable(this, R.mipmap.checked))
                altv.visibility = View.GONE
                edit.visibility = View.GONE
            }
        }

        success.clickSingle {
            var intent = Intent()
            if (clickPosition == 0 && result == 2) {
                LogUtil.e("1111")
                intent.putExtra(DATA, WITHOUT)
                intent.putExtra(DATA2, position)
            } else if (clickPosition == 0 && result == 1) {
                LogUtil.e("1111")
                intent.putExtra(DATA, HAS)
                intent.putExtra(DATA2, position)
                intent.putExtra(DATA3, batchEd.text.toString())
                intent.putExtra(DATA4, validityEd.text.toString())
                intent.putExtra(DATA5, factoryEd.text.toString())
            } else if (clickPosition == 1 && result == 2) {
                LogUtil.e("1111")
                intent.putExtra(DATA, ERR_MOVE)
                intent.putExtra(DATA2, position)
                if (code != 0) {
                    intent.putExtra(DATA3, code - 1)
                }
            } else if (clickPosition == 1 && result == 1) {
                LogUtil.e("1111")
                intent.putExtra(DATA, ERR)
                intent.putExtra(DATA2, position)
            }
            setResult(CHECK_CODE, intent)
            finish()
        }

        validityEd.clickSingle {
            TimeDayAlertUtil.create(this) {
                year = it[0]
                month = it[1]
                day = it[2]
                validityEd.text = "${year}-${month}-${day}"
            }.show()
        }

        close.clickSingle {
            finish()
        }
    }

    override fun initData() {
        changeWindow()
        EventBus.getDefault().register(this)
        position = intent.getIntExtra(DATA, 0)
        result = intent.getIntExtra(DATA2, 0)
        if (result == 2) {
            drugstatus.text = "无药品"
            edit.visibility = View.GONE
        } else if (result == 1) {
            drugstatus.text = "有药品"
            edit.visibility = View.VISIBLE
        }
    }

    private fun changeWindow() {
        var win = this.window
        win.decorView.setPadding(0, 0, 0, 0)
        var lp: WindowManager.LayoutParams = win.attributes
        lp.width = 400
        lp.height = 768
        lp.gravity = Gravity.RIGHT
        win.setAttributes(lp)
    }


    override fun onDestroy() {
        super.onDestroy()
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun Event(bean: ChangeGridBean) {
        code = bean.code
        altv.text = "已转移至${bean.code}号格子"
    }

}