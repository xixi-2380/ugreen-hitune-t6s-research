package com.baidu.lbsapi.auth;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f16000a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f16001b = "BaiduApiAuth";

    public static void a(String str) {
        if (!f16000a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.d(f16001b, a() + ";" + str);
    }

    public static void b(String str) {
        if (Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.i(f16001b, str);
    }

    public static void c(String str) {
        if (!f16000a || Thread.currentThread().getStackTrace().length == 0) {
            return;
        }
        Log.e(f16001b, a() + ";" + str);
    }

    public static String a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        return stackTraceElement.getFileName() + "[" + stackTraceElement.getLineNumber() + "]";
    }
}
