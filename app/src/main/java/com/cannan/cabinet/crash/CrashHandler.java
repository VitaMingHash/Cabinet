package com.cannan.cabinet.crash;

import android.os.Looper;

import androidx.annotation.NonNull;

import com.cannan.cabinet.Bs;
import com.cannan.cabinet.main.MainActivity;
import com.cannan.cabinet.room.bean.CrashBean;
import com.cannan.lib.threadpool.Pool;
import com.cannan.lib.utils.MainLooper;

import java.io.PrintWriter;
import java.io.StringWriter;


/**
 * @author Ming
 * 1/29/21
 * 异常捕捉Handler
 */
public class CrashHandler implements Thread.UncaughtExceptionHandler {

    public static CrashHandler getInstance() {
        return CrashHandlerHolder.mInstance;
    }

    @Override
    public void uncaughtException(@NonNull Thread t, @NonNull Throwable e) {
        MainLooper.Companion.runOnUiThread(() -> {
            while (true) {
                try {
                    Pool.Companion.getInstance().schedule(() -> insert(e));
                    Looper.loop();
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        });
    }

    private void insert(Throwable e){
        StringWriter sw = new StringWriter();
        e.printStackTrace(new PrintWriter(sw, true));
        CrashBean crashBean = new CrashBean();
        crashBean.setPersongCode(MainActivity.Companion.getUserCode());
        crashBean.setPersongName(MainActivity.Companion.getUserName());
        crashBean.setLocation(sw.toString());
        crashBean.setTime(System.currentTimeMillis());
        Bs.Companion.getInstance().getCrashDao().insert(crashBean);
    }

    private static class CrashHandlerHolder {
        private final static CrashHandler mInstance = new CrashHandler();
    }

}
