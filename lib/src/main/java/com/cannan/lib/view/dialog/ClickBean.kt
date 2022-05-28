package com.cannan.lib.view.dialog

/**
 * @author Ming
 * 2022/5/9
 *
 */
data class ClickBean(
        var content: String,
        var dialogClick: (DialogTool) -> Unit
)