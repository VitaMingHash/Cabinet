package com.cannan.lib.network

import com.qiniu.android.dns.DnsManager
import com.qiniu.android.dns.IResolver
import com.qiniu.android.dns.NetworkInfo
import com.qiniu.android.dns.local.Resolver
import okhttp3.Dns
import java.net.InetAddress
import java.net.UnknownHostException
import java.util.*
import java.util.concurrent.Callable
import java.util.concurrent.FutureTask
import java.util.concurrent.TimeUnit

/**
 * @author Ming
 * 2022/4/28
 *
 */
class HttpDns : Dns {
    private var dnsManager: DnsManager? = null

    init {
        val resolvers = arrayOfNulls<IResolver>(1)
        try {
            resolvers[0] = Resolver(InetAddress.getByName("119.29.29.29"))
            dnsManager = DnsManager(NetworkInfo.normal, resolvers)
        } catch (e: UnknownHostException) {
            e.printStackTrace()
        }
    }

    override fun lookup(hostname: String): List<InetAddress> {
        if (dnsManager == null) {
            return Dns.SYSTEM.lookup(hostname)
        }
        try {
            val ips = dnsManager!!.query(hostname)
            if (ips == null || ips.isEmpty()) {
                return Dns.SYSTEM.lookup(hostname)
            }
            val task = FutureTask(Callable {
                val result: MutableList<InetAddress> = ArrayList()
                for (ip in ips) {
                    result.addAll(Arrays.asList(*InetAddress.getAllByName(ip)))
                }
                result
            })
            Thread(task).start()
            return task[5000, TimeUnit.MILLISECONDS]
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return Dns.SYSTEM.lookup(hostname)
    }
}