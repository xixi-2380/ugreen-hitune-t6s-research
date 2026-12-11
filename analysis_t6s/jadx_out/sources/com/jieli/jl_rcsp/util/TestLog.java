package com.jieli.jl_rcsp.util;

import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.quick.qt.analytics.pro.az;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class TestLog {
    public static void a(String str, String str2, String str3) {
        System.out.println(str + "--->" + str2 + ":" + str3);
    }

    public static void d(String str, String str2) {
        a(LinkFormat.DOMAIN, str, str2);
    }

    public static void e(String str, String str2) {
        a("e", str, str2);
    }

    public static void i(String str, String str2) {
        a(az.aC, str, str2);
    }

    public static void v(String str, String str2) {
        a(az.aE, str, str2);
    }

    public static void w(String str, String str2) {
        a("w", str, str2);
    }
}
