package com.cannan.cabinet.controltask.frequent

/**
 * @author Ming
 * 2022/7/5
 *
 */
interface OnBind<T> {
    fun bind(t: T)
}