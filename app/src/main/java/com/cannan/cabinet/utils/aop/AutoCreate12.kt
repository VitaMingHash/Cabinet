package com.cannan.cabinet.utils.aop

import android.graphics.Color
import android.os.Build
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import org.aspectj.lang.JoinPoint
import org.aspectj.lang.ProceedingJoinPoint
import org.aspectj.lang.annotation.*

/**
 * @author Ming
 * 2022/7/12
 *
 */
@Aspect
class AutoCreate12 {
    private val permissions =
        arrayOf("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CALL_PHONE")
    private var proceedingJoinPoint: ProceedingJoinPoint? = null

    @Pointcut("call(* com.example.myapplication.MainActivity.readFile(..))")
    fun methodCall() {
    }

    @Pointcut("execution(* com.example.myapplication.MainActivity.readFile(..))")
    fun methodExe() {
    }

    @Before("methodCall()")
    fun beforeCall(joinPoint: JoinPoint?) {
        Log.i("NFL", "beforeCall Permission23Fragment")

    }

    @Around("methodExe()")
    fun aroundExe(proceedingJoinPoint: ProceedingJoinPoint): Any? {
        Log.i("NFL", "in Permission23Fragment exe")
                proceedingJoinPoint.proceed()
        return null
    }

    @After("methodCall()")
    fun afterCall(joinPoint: JoinPoint?) {
        Log.i("NFL", "after Permission23Fragment exe")
    }

}