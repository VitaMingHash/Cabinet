package com.cannan.cabinet.camera

import android.graphics.PixelFormat
import android.view.*
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Toast
import com.cannan.cabinet.R
import com.cannan.lib.clickSingle
import com.cannan.lib.framework.BaseActivity
import com.hikvision.netsdk.NET_DVR_PREVIEWINFO
import kotlinx.android.synthetic.main.activity_camera_dialog.*
import java.util.regex.Pattern

/**
 * @author Ming
 * 2022/6/26
 *
 */
class CameraDialogAvtivity : BaseActivity(), View.OnClickListener, SurfaceHolder.Callback {
    private var m_osurfaceView: SurfaceView? = null
    private var m_iPreviewHandle = -1 // playback

    private var m_iSelectChannel = -1
    private var m_iSelectStreamType = -1
    private var m_iUserID = -1 // return by NET_DVR_Login_v30


    private var m_byChanNum = 0 // analog channel nums

    private var m_byStartChan = 0 //start analog channel


    private var m_IPChanNum = 0 //digital channel nums

    private var m_byStartDChan = 0 //start digital channel


    private var m_data_list_channel = arrayListOf<String>()
    private var m_data_list_stream = mutableListOf<String>()
    private var m_streamtype_adapter: ArrayAdapter<String>? = null
    private var m_arrchannel_adapter: ArrayAdapter<String>? = null

    override fun getLayoutId(): Int? {
        return R.layout.activity_camera_dialog
    }

    override fun initView() {
        changeWindow()
        close.clickSingle{
            if (m_iPreviewHandle != -1) {
                SDKGuider.g_sdkGuider.m_comPreviewGuider.RealPlay_Stop_jni(m_iPreviewHandle)
            }

            val struPlayInfo = NET_DVR_PREVIEWINFO()
            struPlayInfo.lChannel = m_iSelectChannel
            struPlayInfo.dwStreamType = m_iSelectStreamType
            struPlayInfo.bBlocked = 1
            struPlayInfo.hHwnd = surface.getHolder()
            m_iPreviewHandle = SDKGuider.g_sdkGuider.m_comPreviewGuider.RealPlay_V40_jni(
                m_iUserID,
                struPlayInfo,
                null
            )
            if (m_iPreviewHandle < 0) {
                Toast.makeText(
                    this@CameraDialogAvtivity,
                    "NET_DVR_RealPlay_V40 fail, Err:" + SDKGuider.g_sdkGuider.GetLastError_jni(),
                    Toast.LENGTH_SHORT
                ).show()
            }
            Toast.makeText(
                this@CameraDialogAvtivity,
                "NET_DVR_RealPlay_V40 Succ ",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun initData() {
        val deviceInfo = SDKGuider.g_sdkGuider.m_comDMGuider.currSelectDev
        if (deviceInfo == null) {
            Toast.makeText(
                this@CameraDialogAvtivity,
                "get the deviceInfo failed",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        m_iUserID = deviceInfo.m_lUserID
        m_byChanNum = deviceInfo.m_struDeviceInfoV40_jna.struDeviceV30.byChanNum.toInt()
        m_byStartChan = deviceInfo.m_struDeviceInfoV40_jna.struDeviceV30.byStartChan.toInt()

        m_IPChanNum =
            deviceInfo.m_struDeviceInfoV40_jna.struDeviceV30.byIPChanNum + deviceInfo.m_struDeviceInfoV40_jna.struDeviceV30.byHighDChanNum * 256
        m_byStartDChan = deviceInfo.m_struDeviceInfoV40_jna.struDeviceV30.byStartChan.toInt()

        var iAnalogStartChan = m_byStartChan
        var iDigitalStartChan = m_byStartDChan
        m_data_list_channel = ArrayList()

        for (idexChanNum in 0 until m_byChanNum) {
            m_data_list_channel.add("ACamera_$iAnalogStartChan")
            iAnalogStartChan++
        }

        for (idexChanNum in 0 until m_IPChanNum) {
            m_data_list_channel.add("DCamera_$iDigitalStartChan")
            iDigitalStartChan++
        }
        m_arrchannel_adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_item, m_data_list_channel)
        m_arrchannel_adapter!!.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        //stream spinner

        //stream spinner
        //stream Type
        //stream Type
        m_data_list_stream = ArrayList()
        m_data_list_stream.add("main_stream")
        m_data_list_stream.add("sub_stream")
        m_data_list_stream.add("third_stream")
        m_streamtype_adapter = ArrayAdapter(
            this@CameraDialogAvtivity,
            android.R.layout.simple_spinner_item,
            m_data_list_stream
        )
        m_streamtype_adapter!!.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        //Surface

        //Surface
        surface.getHolder().addCallback(this)
        surface.setZOrderOnTop(true)

    }

    fun GetChannel(inPutStr: String?): String? {
        val regEx = "[^0-9]"
        val p = Pattern.compile(regEx)
        val m = p.matcher(inPutStr)
        return m.replaceAll("").trim { it <= ' ' }
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        m_osurfaceView?.getHolder()?.setFormat(PixelFormat.TRANSLUCENT)
        if (-1 == m_iPreviewHandle) {
            return
        }
        val surface = holder.surface
        if (surface.isValid) {
            if (-1 == SDKGuider.g_sdkGuider.m_comPreviewGuider.RealPlaySurfaceChanged_jni(
                    m_iPreviewHandle,
                    0,
                    holder
                )
            )
                Toast.makeText(
                    this@CameraDialogAvtivity,
                    "NET_DVR_PlayBackSurfaceChanged" + SDKGuider.g_sdkGuider.GetLastError_jni(),
                    Toast.LENGTH_SHORT
                ).show()
        }
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
    }


    override fun surfaceDestroyed(holder: SurfaceHolder) {
        if (-1 == m_iPreviewHandle) {
            return
        }
        if (holder.surface.isValid) {
            if (-1 == SDKGuider.g_sdkGuider.m_comPreviewGuider.RealPlaySurfaceChanged_jni(
                    m_iPreviewHandle,
                    0,
                    null
                )
            ) {
                Toast.makeText(
                    this@CameraDialogAvtivity,
                    "NET_DVR_RealPlaySurfaceChanged" + SDKGuider.g_sdkGuider.GetLastError_jni(),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }


    override fun onDestroy() {
        if (m_iPreviewHandle != -1) {
            SDKGuider.g_sdkGuider.m_comPreviewGuider.RealPlay_Stop_jni(m_iPreviewHandle)
            m_iPreviewHandle = -1
        }
        super.onDestroy()
    }

    private fun changeWindow() {
        var win = this.window
        win.setDimAmount(0f)
        win.decorView.setPadding(0, 0, 0, 0)
        var lp: WindowManager.LayoutParams = win.attributes
        lp.width = 400
        lp.height = 768
        lp.gravity = Gravity.CENTER
        win.setAttributes(lp)
    }

    override fun onClick(v: View?) {

    }
}