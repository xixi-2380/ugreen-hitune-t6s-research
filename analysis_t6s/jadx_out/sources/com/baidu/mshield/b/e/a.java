package com.baidu.mshield.b.e;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static String a(Context context) {
        return a(context, false);
    }

    public static String b(Context context) {
        return b(context, false);
    }

    public static boolean c(Context context) {
        boolean zE = com.baidu.sec.privacy.c.a.a(context).e();
        com.baidu.mshield.b.c.a.a("---privacy isCanRequestNetBackground---" + zE + " time: " + System.currentTimeMillis());
        return zE;
    }

    public static Class d(Context context) {
        try {
            com.baidu.mshield.b.c.a.a("---privacy getServiceManagerClass---" + System.currentTimeMillis());
            return com.baidu.sec.privacy.c.a.a(context).a(context.getClassLoader(), "android.os.ServiceManager");
        } catch (ClassNotFoundException e10) {
            com.baidu.mshield.b.c.a.a(e10);
            return null;
        }
    }

    public static String a(Context context, boolean z10) {
        com.baidu.mshield.b.c.a.a("---privacy getCuidV3ByIPC---" + System.currentTimeMillis());
        return com.baidu.sec.privacy.c.a.a(context).a(z10);
    }

    public static String b(Context context, boolean z10) {
        com.baidu.mshield.b.c.a.a("---privacy getCuidV3ByFile---" + System.currentTimeMillis());
        return com.baidu.sec.privacy.c.a.a(context).b(z10);
    }

    public static int c(Context context, String str) {
        com.baidu.mshield.b.c.a.a("---privacy getIntFromSystemSetting---" + System.currentTimeMillis());
        return com.baidu.sec.privacy.c.a.a(context).b(str, false);
    }

    public static File a(Context context, String str) {
        com.baidu.mshield.b.c.a.a("---privacy getFile---" + System.currentTimeMillis());
        return com.baidu.sec.privacy.c.a.a(context).a(str);
    }

    public static int b(Context context, String str) {
        com.baidu.mshield.b.c.a.a("---privacy getIntFromSystemSecure---" + System.currentTimeMillis());
        return com.baidu.sec.privacy.c.a.a(context).c(str, false);
    }

    public static String d(Context context, String str) {
        return a(context, str, false);
    }

    public static String a(Context context, String str, boolean z10) {
        com.baidu.mshield.b.c.a.a("---privacy getStringFromSystemSetting---" + System.currentTimeMillis());
        return com.baidu.sec.privacy.c.a.a(context).a(str, true, z10);
    }

    public static void a(Context context, String str, String str2) {
        com.baidu.mshield.b.c.a.a("---privacy setStringFromSystemSetting---" + System.currentTimeMillis());
        com.baidu.sec.privacy.c.a.a(context).a(str, str2);
    }
}
