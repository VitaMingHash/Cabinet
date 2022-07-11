package com.cannan.lib.aop.monitor

import android.view.View
import androidx.fragment.app.Fragment
import java.lang.annotation.Retention
import java.lang.annotation.RetentionPolicy

/**
 * @author Ming
 * 2022/4/29
 *
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(RetentionPolicy.RUNTIME)
annotation class BlockNull(val hashcode: Int)
