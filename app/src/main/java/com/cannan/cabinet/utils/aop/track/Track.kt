package com.cannan.cabinet.utils.aop.track

import android.view.View
import androidx.fragment.app.Fragment
import java.lang.annotation.Retention
import java.lang.annotation.RetentionPolicy

/**
 * @author Ming
 * 2022/4/29
 *
 */
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER)
@Retention(RetentionPolicy.RUNTIME)
annotation class Track()
