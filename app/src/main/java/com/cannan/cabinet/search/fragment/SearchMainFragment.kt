package com.cannan.cabinet.search.fragment

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor
import android.print.*
import android.util.Log
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.getSystemService
import androidx.fragment.app.Fragment
import com.cannan.cabinet.*
import com.cannan.cabinet.add.presenter.AddMainPresenter
import com.cannan.cabinet.main.MainActivity
import com.cannan.cabinet.print.USBPrinter
import com.cannan.cabinet.room.bean.LogBean
import com.cannan.cabinet.view.time.day.TimeDayAlertUtil
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseMVPFragment
import com.cannan.lib.utils.LogUtil
import kotlinx.android.synthetic.main.activity_drugmsg.*
import kotlinx.android.synthetic.main.fragment_search_main.*

/**
 * @author Ming
 * 2022/5/20
 *
 */
class SearchMainFragment : BaseMVPFragment<AddMainPresenter>() {
    var startime = 0L
    var position = 0
    var year = ""
    var month = ""
    var day = ""

    override fun getLayoutId(): Int {
        return R.layout.fragment_search_main
    }

    override fun initView(view: View, savedInstanceState: Bundle?) {
        createLog()
//        var usbPrinter = USBPrinter.getInstance();
//        usbPrinter.initPrinter(activity as MainActivity);

        back.clickSingle {
            activity?.onBackPressed()
        }

        startTime.clickSingle {
            if (year == "" && month == "" && day == "") {
                TimeDayAlertUtil.create(activity as MainActivity) {
                    year = it[0]
                    month = it[1]
                    day = it[2]
                    startTime.text = "${year}-${month}-${day}"
                }.show()
            } else {
                TimeDayAlertUtil.create(activity as MainActivity) {
                    year = it[0]
                    month = it[1]
                    day = it[2]
                    startTime.text = "${year}-${month}-${day}"
                }.setTime(year, month, day).show()
            }
        }

        endTime.clickSingle {
            if (year == "" && month == "" && day == "") {
                TimeDayAlertUtil.create(activity as MainActivity) {
                    year = it[0]
                    month = it[1]
                    day = it[2]
                    endTime.text = "${year}-${month}-${day}"
                }.show()
            } else {
                TimeDayAlertUtil.create(activity as MainActivity) {
                    year = it[0]
                    month = it[1]
                    day = it[2]
                    endTime.text = "${year}-${month}-${day}"
                }.setTime(year, month, day).show()
            }
        }



        queryByCreate.clickSingle {
            var start = ""
            var end = ""
            if (startTime.text.toString() != null && startTime.text.toString() != "开始时间"
                && endTime.text.toString() != null && endTime.text.toString() != "结束时间"
            ) {
                LogUtil.e("1111", start)
                LogUtil.e("2222", end)
                start = startTime.text.toString()
                end = endTime.text.toString()
            }
            when (position) {
                0 -> {
                    showFragment(SearchAddFragment(start, end))
                }
                1 -> {
                    showFragment(SearchPickFragment(start, end))
                }
                2 -> {
                    showFragment(SearchBackFragment(start, end))
                }
                3 -> {
                    showFragment(SearchCheckFragment(start, end))
                }
            }
        }

        printByUsb.clickSingle {
//            startActivity(Intent(activity as MainActivity, PrintActivity::class.java))
//            usbPrinter.bold(true);
//            usbPrinter.setTextSize(3);
//            usbPrinter.setAlign(1);
//            usbPrinter.printTextNewLine("11111");
//            usbPrinter.printLine(1);
//            usbPrinter.bold(false);
//            usbPrinter.printTextNewLine("出品单号：");
//            usbPrinter.printTextNewLine("出品员：");
//            usbPrinter.printBarCode("6936983800013");
//            usbPrinter.printLine(5);
//            usbPrinter.cutPager();

        }

        ll1.setOnClickListener {
            click(0)
        }

        ll2.setOnClickListener {
            click(1)
        }

        ll3.setOnClickListener {
            click(2)
        }

        ll4.setOnClickListener {
            click(3)
        }
        showFragment(SearchAddFragment("", ""))
    }

    override fun initData() {


    }

    override fun onDestroy() {
        super.onDestroy()
        (activity as MainActivity).stopTime()
    }

    private fun click(position: Int) {
        if (this.position == position) {
            return
        }
        startTime.setText("开始时间")
        endTime.setText("结束时间")
        this.position = position
        ll1.background = null
        ll2.background = null
        ll3.background = null
        ll4.background = null
        tv1.setTextColor(ContextCompat.getColor(activity as MainActivity, R.color.color_262A30))
        tv2.setTextColor(ContextCompat.getColor(activity as MainActivity, R.color.color_262A30))
        tv3.setTextColor(ContextCompat.getColor(activity as MainActivity, R.color.color_262A30))
        tv4.setTextColor(ContextCompat.getColor(activity as MainActivity, R.color.color_262A30))
        when (position) {
            0 -> {
                ll1.background =
                    ContextCompat.getDrawable(activity as Context, R.drawable.menu_btn_bg)
                tv1.setTextColor(
                    ContextCompat.getColor(
                        activity as MainActivity,
                        R.color.color_297FF9
                    )
                )
                if (startTime.text.toString() != null && startTime.text.toString() != "开始时间"
                    && endTime.text.toString() != null && endTime.text.toString() != "结束时间"
                ) {
                    showFragment(
                        SearchAddFragment(
                            startTime.text.toString(),
                            endTime.text.toString()
                        )
                    )
                } else {
                    showFragment(SearchAddFragment("", ""))
                }
            }
            1 -> {
                ll2.background =
                    ContextCompat.getDrawable(activity as Context, R.drawable.menu_btn_bg)
                if (startTime.text.toString() != null && startTime.text.toString() != "开始时间"
                    && endTime.text.toString() != null && endTime.text.toString() != "结束时间"
                ) {
                    showFragment(
                        SearchPickFragment(
                            startTime.text.toString(),
                            endTime.text.toString()
                        )
                    )
                } else {
                    showFragment(SearchPickFragment("", ""))
                }
                tv2.setTextColor(
                    ContextCompat.getColor(
                        activity as MainActivity,
                        R.color.color_297FF9
                    )
                )
            }
            2 -> {
                ll3.background =
                    ContextCompat.getDrawable(activity as Context, R.drawable.menu_btn_bg)
                if (startTime.text.toString() != null && startTime.text.toString() != "开始时间"
                    && endTime.text.toString() != null && endTime.text.toString() != "结束时间"
                ) {
                    showFragment(
                        SearchBackFragment(
                            startTime.text.toString(),
                            endTime.text.toString()
                        )
                    )
                } else {
                    showFragment(SearchBackFragment("", ""))
                }
                tv3.setTextColor(
                    ContextCompat.getColor(
                        activity as MainActivity,
                        R.color.color_297FF9
                    )
                )
            }
            3 -> {
                ll4.background =
                    ContextCompat.getDrawable(activity as Context, R.drawable.menu_btn_bg)
                if (startTime.text.toString() != null && startTime.text.toString() != "开始时间"
                    && endTime.text.toString() != null && endTime.text.toString() != "结束时间"
                ) {
                    showFragment(
                        SearchCheckFragment(
                            startTime.text.toString(),
                            endTime.text.toString()
                        )
                    )
                } else {
                    showFragment(SearchCheckFragment("", ""))
                }

                tv4.setTextColor(
                    ContextCompat.getColor(
                        activity as MainActivity,
                        R.color.color_297FF9
                    )
                )
            }
        }
    }


    private fun showFragment(fragment: Fragment) {
        activity?.supportFragmentManager?.beginTransaction()?.replace(R.id.search_content, fragment)
            ?.commit()
    }


    private fun createLog() {
        pool {
            var logBean = LogBean(
                MainActivity.userBean?.userName.toString(),
                MainActivity.userBean?.codeName.toString(),
                SEARCH,
                System.currentTimeMillis(),
                System.currentTimeMillis(),
            )
            Bs.instance.getLogDao().insert(logBean)
        }
    }

}