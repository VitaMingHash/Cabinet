package com.cannan.cabinet.print

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import android.os.Build
import android.os.Bundle
import android.os.Parcelable
import androidx.appcompat.app.AppCompatActivity
import com.cannan.cabinet.R
import com.dantsu.escposprinter.EscPosPrinter
import com.dantsu.escposprinter.connection.usb.UsbConnection
import com.dantsu.escposprinter.connection.usb.UsbPrintersConnections
import kotlinx.android.synthetic.main.activity_print.*
import java.io.OutputStream


class PrintActivity : AppCompatActivity() {
    var usbDevice: UsbDevice? = null
    lateinit var usbManager: UsbManager

    private val outputStream: OutputStream? = null

    fun setOutputStream(outputStream: OutputStream) {
        PrintUtils.setOutputStream(outputStream)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_print)
        printUsb()
        val usbConnection = UsbPrintersConnections.selectFirstConnected(this)
        val usbManager = this.getSystemService(Context.USB_SERVICE) as UsbManager
        if (usbConnection != null && usbManager != null) {
            val permissionIntent = PendingIntent.getBroadcast(
                this,
                0,
                Intent(ACTION_USB_PERMISSION),
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) PendingIntent.FLAG_MUTABLE else 0
            )
            val filter = IntentFilter(ACTION_USB_PERMISSION)
            registerReceiver(usbReceiver, filter)
            usbManager.requestPermission(usbConnection.device, permissionIntent)
        }
        tv.setOnClickListener {
            var printer = EscPosPrinter(
                UsbConnection(usbManager, usbDevice),
                203,
                48f,
                32
//                EscPosCharsetEncoding("windows-1252", 16)
            )
            printer
                .printFormattedText("[C]<u><font size='big'>123213213</font></u>")
//                .printFormattedText(
//                    "[C]<u><font size='big'>ORDER N°045</font></u>"
////                            "[C]<u><font size='big'>六点钟过了。一小时前去专务董事办公室的会计科科长还没有回来。专务董事兼营业部主任有单独的办公室，和会计科分开。</font></u>\n"
//                )
        }
        btv.setOnClickListener {
            PrintUtils.selectCommand(PrintUtils.RESET);
            PrintUtils.selectCommand(PrintUtils.LINE_SPACING_DEFAULT);
            PrintUtils.selectCommand(PrintUtils.ALIGN_CENTER);
            PrintUtils.printText("ttttttt\n\n");
            PrintUtils.selectCommand(PrintUtils.DOUBLE_HEIGHT_WIDTH);
            PrintUtils.printText("llllllllllllll\n\n");
        }
    }

    private val ACTION_USB_PERMISSION = "com.android.example.USB_PERMISSION"
    private val usbReceiver: BroadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent) {
            val action = intent.action
            if (ACTION_USB_PERMISSION.equals(action)) {
                synchronized(this) {
                    usbManager =
                        getSystemService(Context.USB_SERVICE) as UsbManager
                    usbDevice =
                        intent.getParcelableExtra<Parcelable>(UsbManager.EXTRA_DEVICE) as UsbDevice?
                    if (intent.getBooleanExtra(UsbManager.EXTRA_PERMISSION_GRANTED, false)) {
                        if (usbManager != null && usbDevice != null) {
                            // YOUR PRINT CODE HERE
                        }
                    }
                }
            }
        }
    }

    fun printUsb() {

    }

}