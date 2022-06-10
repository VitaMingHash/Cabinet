package com.cannan.cabinet.add.activity

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Gravity
import android.view.WindowManager
import com.cannan.cabinet.R
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import kotlinx.android.synthetic.main.activity_drugmsg.*

class DrugMsgActivity : BaseActivity() {
    override fun getLayoutId(): Int? {
        return R.layout.activity_drugmsg
    }

    override fun initView() {
        close.clickSingle {
            finish()
        }

        ok.clickSingle {
            var intent = Intent()
            intent.putExtra("batch", batchEd.text.toString())
            intent.putExtra("validity", validityEd.text.toString())
            intent.putExtra("factory", factoryEd.text.toString())
            setResult(1, intent)
            finish()
        }
    }

    override fun initData() {
        var win = this.window
        win.getDecorView().setPadding(0, 0, 0, 0);
        var lp: WindowManager.LayoutParams = win.getAttributes();
        lp.width = 400
        lp.height = 768
        lp.gravity = Gravity.RIGHT;
        win.setAttributes(lp);
    }

}