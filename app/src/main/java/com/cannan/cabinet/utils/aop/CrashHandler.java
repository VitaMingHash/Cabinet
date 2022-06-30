package com.cannan.cabinet.utils.aop;

import android.os.Looper;

import androidx.annotation.NonNull;

import com.cannan.lib.utils.MainLooper;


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
                    Looper.loop();
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        });
    }

    private static class CrashHandlerHolder {
        private final static CrashHandler mInstance = new CrashHandler();
    }

}
