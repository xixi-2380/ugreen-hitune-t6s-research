package com.quick.qt.spm.ext;

import android.util.Log;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f25084a = "U4ALOG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f25085b = "debug.qt.u4a";
    private static final String c = "1";

    private c() {
    }

    private static boolean a() {
        return "1".equals(f(f25085b, "0"));
    }

    public static void b(String str, String str2) {
        if (a()) {
            Log.w(str, a(str2, false));
        }
    }

    public static void c(String str, String str2) {
        if (a()) {
            Log.i(str, a(str2, false));
        }
    }

    public static void d(String str, String str2) {
        if (a()) {
            Log.d(str, a(str2, false));
        }
    }

    public static void e(String str, String str2) {
        if (a()) {
            Log.v(str, a(str2, false));
        }
    }

    private static String f(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod(TmpConstant.PROPERTY_IDENTIFIER_GET, String.class, String.class).invoke(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static void a(String str, String str2) {
        if (a()) {
            Log.e(str, a(str2, false));
        }
    }

    private static String a(String str, boolean z10) {
        StringBuffer stringBuffer;
        if (!z10) {
            return str;
        }
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length >= 3) {
                String fileName = stackTrace[2].getFileName();
                String methodName = stackTrace[2].getMethodName();
                int lineNumber = stackTrace[2].getLineNumber();
                stringBuffer = new StringBuffer();
                stringBuffer.append("<");
                stringBuffer.append(fileName);
                stringBuffer.append(":");
                stringBuffer.append(methodName);
                stringBuffer.append(":");
                stringBuffer.append(lineNumber);
                stringBuffer.append("> ");
                stringBuffer.append(str);
            } else {
                stringBuffer = null;
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
