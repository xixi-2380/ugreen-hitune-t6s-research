package com.quick.qt.analytics;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f23859a = new String[2];

    public static void a(Context context, String str, String str2) {
        String[] strArr = f23859a;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            com.quick.qt.common.b.a(context).a(str, str2);
        }
    }

    public static void b(Context context) {
        String[] strArr = f23859a;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            com.quick.qt.common.b.a(context).b();
        }
    }

    public static String[] a(Context context) {
        String[] strArrA;
        if (!TextUtils.isEmpty(f23859a[0]) && !TextUtils.isEmpty(f23859a[1])) {
            return f23859a;
        }
        if (context == null || (strArrA = com.quick.qt.common.b.a(context).a()) == null) {
            return null;
        }
        String[] strArr = f23859a;
        strArr[0] = strArrA[0];
        strArr[1] = strArrA[1];
        return strArr;
    }
}
