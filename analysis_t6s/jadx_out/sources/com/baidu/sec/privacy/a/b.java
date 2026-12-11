package com.baidu.sec.privacy.a;

import android.content.Context;
import com.baidu.sec.privacy.b.d;
import com.baidu.sec.privacy.d.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f19118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f19119b;
    public static com.baidu.sec.privacy.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static com.baidu.sec.privacy.b f19120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f19121e;

    public static com.baidu.sec.privacy.a a() {
        return c;
    }

    public static Context b() {
        return f19118a;
    }

    public static boolean c() {
        return f19121e;
    }

    public static com.baidu.sec.privacy.b d() {
        return f19120d;
    }

    public static void a(Context context, String str, com.baidu.sec.privacy.a aVar) {
        c = aVar;
        a(context, str);
    }

    public static void a(Context context, String str) {
        if (f19119b) {
            return;
        }
        try {
            f19121e = false;
            a(context, str, false, null);
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public static void a(Context context, String str, boolean z10, com.baidu.sec.privacy.b bVar) {
        if (f19119b) {
            return;
        }
        try {
            f19119b = true;
            f19118a = context.getApplicationContext();
            f19120d = bVar;
            f19121e = z10;
            d.a(str, z10, bVar);
            com.baidu.sec.privacy.b.a.a(str);
        } catch (Throwable th) {
            c.a(th);
        }
    }

    public static a a(Context context) {
        return com.baidu.sec.privacy.c.a.a(context);
    }
}
