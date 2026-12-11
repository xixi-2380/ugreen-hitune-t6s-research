package com.ugreen.common.utils;

import android.content.Context;
import android.os.Build;
import com.tencent.mmkv.MMKV;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MMKV f27696a = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "permission");

    public static boolean a(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        if (Build.VERSION.SDK_INT >= 31) {
            return (T4.c.a(context, "android.permission.BLUETOOTH_CONNECT") == 0) && (T4.c.a(context, "android.permission.BLUETOOTH_SCAN") == 0);
        }
        return b(context);
    }

    public static boolean b(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        return T4.c.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || T4.c.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public static boolean c(Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        return context.checkSelfPermission("android.permission.RECORD_AUDIO") == 0;
    }

    public static boolean d(Context context) {
        boolean z10 = true;
        for (String str : Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"} : new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}) {
            if (str == null) {
                break;
            }
            if (T4.c.a(context, str) != 0) {
                z10 = false;
            }
        }
        return z10;
    }
}
