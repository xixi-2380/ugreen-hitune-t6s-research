package com.aliyun.alink.h2.b;

import com.aliyun.alink.h2.utils.HLoggerFactory;
import com.aliyun.alink.h2.utils.ILogger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ILogger f14990a = new HLoggerFactory().getInstance("LK-H2Base-");

    public static void a(String str, String str2) {
        f14990a.d(str, str2);
    }

    public static void b(String str, String str2) {
        f14990a.i(str, str2);
    }

    public static void c(String str, String str2) {
        f14990a.w(str, str2);
    }

    public static void d(String str, String str2) {
        f14990a.e(str, str2);
    }

    public static void a(String str, String str2, Exception exc) {
        if (exc == null) {
            ILogger iLogger = f14990a;
            StringBuilder sb2 = new StringBuilder();
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(" EXCEPTION: unknown");
            iLogger.e(str, sb2.toString());
            return;
        }
        ILogger iLogger2 = f14990a;
        StringBuilder sb3 = new StringBuilder();
        if (str2 == null) {
            str2 = "";
        }
        sb3.append(str2);
        sb3.append(" EXCEPTION: ");
        sb3.append(exc.getMessage());
        iLogger2.e(str, sb3.toString());
        exc.printStackTrace();
    }
}
