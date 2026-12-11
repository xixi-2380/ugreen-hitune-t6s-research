package com.quick.qt.analytics.autotrack;

import android.content.Context;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f23773a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f23774b = "";
    private static String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f23775d = "";

    public static String a() {
        return c;
    }

    public static String b() {
        return f23773a;
    }

    public static void c(String str) {
        f23774b = str;
    }

    public static void d(String str) {
        f23775d = str;
    }

    public static String[] e() {
        Map<String, Object> mapB;
        String[] strArr = {"", ""};
        Context appContext = UMGlobalContext.getAppContext();
        try {
            if (com.quick.qt.analytics.b.a() && (mapB = com.quick.qt.analytics.b.b(appContext)) != null) {
                if (mapB.containsKey("page_name")) {
                    strArr[0] = (String) mapB.get("page_name");
                }
                if (mapB.containsKey(com.quick.qt.analytics.pro.j.f24291G)) {
                    strArr[1] = (String) mapB.get(com.quick.qt.analytics.pro.j.f24291G);
                }
            }
        } catch (Throwable unused) {
        }
        return strArr;
    }

    public static void a(String str) {
        c = str;
    }

    public static void b(String str) {
        f23773a = str;
    }

    public static String c() {
        return f23774b;
    }

    public static String d() {
        return f23775d;
    }
}
