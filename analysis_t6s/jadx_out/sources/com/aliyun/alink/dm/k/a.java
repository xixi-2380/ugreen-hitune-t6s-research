package com.aliyun.alink.dm.k;

import com.aliyun.alink.linksdk.tools.log.HLoggerFactory;
import com.aliyun.alink.linksdk.tools.log.ILogger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ILogger f14865a = new HLoggerFactory().getInstance("LK-DM-");

    public static void a(String str, String str2) {
        f14865a.d(str, str2);
    }

    public static void b(String str, String str2) {
        f14865a.i(str, str2);
    }

    public static void c(String str, String str2) {
        f14865a.w(str, str2);
    }

    public static void d(String str, String str2) {
        f14865a.e(str, str2);
    }

    public static void a(String str, String str2, Exception exc) {
        if (exc == null) {
            ILogger iLogger = f14865a;
            StringBuilder sb2 = new StringBuilder();
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(" EXCEPTION: unknown");
            iLogger.e(str, sb2.toString());
            return;
        }
        ILogger iLogger2 = f14865a;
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
