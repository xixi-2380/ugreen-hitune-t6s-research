package com.tencent.bugly.proguard;

import android.util.Log;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f26465a = "CrashReportInfo";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f26466b = "CrashReport";
    public static boolean c = false;

    private static boolean a(int i3, String str, Object... objArr) {
        if (!c) {
            return false;
        }
        if (str == null) {
            str = TmpConstant.GROUP_ROLE_UNKNOWN;
        } else if (objArr != null && objArr.length != 0) {
            str = String.format(Locale.US, str, objArr);
        }
        if (i3 == 0) {
            Log.i(f26466b, str);
            return true;
        }
        if (i3 == 1) {
            Log.d(f26466b, str);
            return true;
        }
        if (i3 == 2) {
            Log.w(f26466b, str);
            return true;
        }
        if (i3 == 3) {
            Log.e(f26466b, str);
            return true;
        }
        if (i3 != 5) {
            return false;
        }
        Log.i(f26465a, str);
        return true;
    }

    public static boolean b(String str, Object... objArr) {
        return a(5, str, objArr);
    }

    public static boolean c(String str, Object... objArr) {
        return a(1, str, objArr);
    }

    public static boolean d(String str, Object... objArr) {
        return a(2, str, objArr);
    }

    public static boolean e(String str, Object... objArr) {
        return a(3, str, objArr);
    }

    public static boolean b(Throwable th) {
        return a(3, th);
    }

    private static boolean a(int i3, Throwable th) {
        if (c) {
            return a(i3, ap.a(th), new Object[0]);
        }
        return false;
    }

    public static boolean a(String str, Object... objArr) {
        return a(0, str, objArr);
    }

    public static boolean a(Class cls, String str, Object... objArr) {
        Locale locale = Locale.US;
        return a(0, androidx.media3.common.d.h("[", cls.getSimpleName(), "] ", str), objArr);
    }

    public static boolean a(Throwable th) {
        return a(2, th);
    }
}
