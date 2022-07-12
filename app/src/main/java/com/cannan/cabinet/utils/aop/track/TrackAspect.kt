package com.cannan.cabinet.utils.aop.track

import com.cannan.lib.utils.LogUtil
import org.aspectj.lang.ProceedingJoinPoint
import org.aspectj.lang.annotation.Around
import org.aspectj.lang.annotation.Aspect
import org.aspectj.lang.annotation.Pointcut

/**
 * @author Ming
 * 2022/4/29
 *
 */
@Aspect
class TrackAspect {

    @Pointcut("execution(@Track * * (..)) && @annotation(track)")
    fun track(track: Track) {
    }

    @Around("track(track)")
    fun addBlockNull(proceedingJoinPoint: ProceedingJoinPoint, track: Track) {
        LogUtil.e("123123123")
        proceedingJoinPoint.proceed()
    }



//    @Before("methodCall()")
//    fun beforeCall(joinPoint: JoinPoint?) {
//        Log.i("NFL", "beforeCall Permission23Fragment")
//        if (Build.VERSION.SDK_INT >= 14) {
//            val viewGroup =
//                ApplicationConstant.nowActivity.window.decorView.findViewById<ViewGroup>(android.R.id.content)
//            var frameLayout =
//                ApplicationConstant.nowActivity.findViewById<FrameLayout>(R.id.permission23)
//            if (null == frameLayout) {
//                frameLayout = FrameLayout(ApplicationConstant.nowActivity)
//                frameLayout.visibility = View.GONE
//                frameLayout.setBackgroundColor(Color.GREEN)
//                frameLayout.id = R.id.permission23
//                viewGroup.addView(frameLayout)
//            }
//            val fragmentManager = ApplicationConstant.nowActivity.fragmentManager
//            val fragmentTransaction = fragmentManager.beginTransaction()
//            val permission23Fragment = Permission23Fragment()
//            permission23Fragment.setPermissionsHandler(permissionsHandler)
//            fragmentTransaction.add(R.id.permission23, permission23Fragment)
//            fragmentTransaction.commit()
//            frameLayout.post { permission23Fragment.requestPermissions(permissions) }
//        }
//    }

}