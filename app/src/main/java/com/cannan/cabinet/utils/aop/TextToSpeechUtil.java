package com.cannan.cabinet.utils.aop;

import android.content.Context;
import android.content.pm.PackageManager;
import android.speech.tts.TextToSpeech;
import android.util.Log;

import java.util.Locale;

/**
 * @author sguo
 * 2022/6/23
 *
 */
public class TextToSpeechUtil implements TextToSpeech.OnInitListener{
    private static final String TAG = TextToSpeechUtil.class.getSimpleName();
    private volatile static TextToSpeechUtil sInstance;
    private TextToSpeech mTextToSpeech;
    private Context mContext;
    private TextToSpeechUtil() {

    }
    public static TextToSpeechUtil getsInstance() {
        if (sInstance == null) {
            synchronized (TextToSpeechUtil.class) {
                if (sInstance == null) {
                        sInstance = new TextToSpeechUtil();
                }
            }
        }
        return sInstance;
    }
    /*** 初始化 ** @param context Context */
    public void init(Context context) {
        if (mTextToSpeech != null) return;
        mContext = context;
        mTextToSpeech = new TextToSpeech(context, this);
    }

    @Override
    public void onInit(int i) {
        if (i == TextToSpeech.SUCCESS){
            int result = mTextToSpeech.setLanguage(Locale.CHINESE);
            // 设置音调，,1.0是常规
            mTextToSpeech.setPitch(1.0f);
            // 设定语速，1.0正常语速
            mTextToSpeech.setSpeechRate(1.0f);
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED){
                if (isAppInstalled()){
                    Log.w(TAG, "语音引擎包未设置，请到设置-无障碍-文字转语音中设置");
                }else {
                    Log.w(TAG, "语音引擎包未安装");
                }
            }
        }
    }

    /*** 文字转语音 ** @param text 文本 */
    public void speak(String text) {
        if (mTextToSpeech == null) return;
//        Log.e("yuyin","hahah");
        mTextToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null);
    }

    /*** 停止 */
    public void stop() {
        if (mTextToSpeech == null) return;
        if (mTextToSpeech.isSpeaking()) {
            mTextToSpeech.stop();
        }
    }

    /*** 释放资源 */
    public void release() {
        if (mTextToSpeech != null) {
            mTextToSpeech.shutdown();
            mTextToSpeech = null;
        }
        mContext = null;
        sInstance = null;
    }

    /*** 讯飞TTS是否安装 */
    private boolean isAppInstalled() {
        String packageName = "com.iflytek.speechcloud";
        PackageManager packageManager = mContext.getPackageManager();
        try {
            return packageManager.getApplicationInfo(packageName, 0) != null;
        }
        catch (PackageManager.NameNotFoundException exception) {
            return false;
        }
    }
}
