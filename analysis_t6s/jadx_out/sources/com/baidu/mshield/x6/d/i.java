package com.baidu.mshield.x6.d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static i f18554a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f18555b = false;
    public static volatile boolean c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f18556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f18557e;

    public i(Context context) {
        this.f18557e = context;
    }

    public void b() {
        try {
            com.baidu.mshield.x6.e.a.c.a().a(new n(this));
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }

    public void a() {
        try {
            com.baidu.mshield.x6.e.a.c.a().a(new k(this));
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }

    public static synchronized i a(Context context) {
        try {
            if (f18554a == null) {
                f18554a = new i(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18554a;
    }

    public void a(int i3, boolean z10) {
        try {
            if (c) {
                return;
            }
            c = true;
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(this.f18557e);
            if (!z10 && com.baidu.mshield.x6.e.f.c().equals(bVar.l())) {
                c = false;
            } else {
                com.baidu.mshield.x6.e.a.c.a().a(new j(this, i3));
            }
        } catch (Throwable th) {
            c = false;
            com.baidu.mshield.x6.e.f.a(th);
        }
    }

    public void a(int i3) {
        try {
            com.baidu.mshield.x6.e.a.c.a().a(new l(this, i3));
            a(5, false);
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }

    public void a(int i3, int i10) {
        try {
            com.baidu.mshield.x6.e.a.c.a().a(new m(this, i3, i10));
            a(5, false);
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }
}
