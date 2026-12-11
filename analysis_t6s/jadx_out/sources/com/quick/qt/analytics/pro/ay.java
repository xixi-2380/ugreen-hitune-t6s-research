package com.quick.qt.analytics.pro;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f24019a = "OpenId";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f24020b = false;

    public static void a(boolean z10) {
        Log.d(f24019a, "setDebug:" + z10);
        f24020b = z10;
    }

    public static void b(String str, Object... objArr) {
        if (f24020b) {
            Log.i(f24019a, e(str, objArr));
        }
    }

    public static void c(String str, Object... objArr) {
        if (f24020b) {
            Log.w(f24019a, e(str, objArr));
        }
    }

    public static void d(String str, Object... objArr) {
        if (f24020b) {
            Log.e(f24019a, e(str, objArr));
        }
    }

    private static String e(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        sb2.append("[" + str + "] ");
        if (objArr != null) {
            int length = objArr.length;
            int i3 = 0;
            while (true) {
                int i10 = i3 + 1;
                if (i10 >= objArr.length) {
                    break;
                }
                sb2.append(a(objArr[i3], objArr[i10]));
                if (i10 < length - 1) {
                    sb2.append(",");
                }
                i3 += 2;
            }
            if (i3 == objArr.length - 1) {
                sb2.append(objArr[i3]);
            }
        }
        return sb2.toString();
    }

    public static void a(String str, Object... objArr) {
        if (f24020b) {
            Log.d(f24019a, e(str, objArr));
        }
    }

    private static String a(Object obj, Object obj2) {
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        return String.format("%s:%s", obj, obj2);
    }
}
