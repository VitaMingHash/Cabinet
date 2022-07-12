package com.cannan.cabinet.utils.aop.click

import java.lang.annotation.Retention
import java.lang.annotation.RetentionPolicy

/**
 * @author Ming
 * 2022/4/29
 *
 */
@Target(AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER)
@Retention(RetentionPolicy.RUNTIME)
annotation class ClickSingle(val value: Int = 250)