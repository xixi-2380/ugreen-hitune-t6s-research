package com.baidu.mshield.x6.d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile f f18550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f18551b;
    public final Runnable c = new g(this);

    public f(Context context) {
        this.f18551b = context;
    }

    public final void b(Context context) {
        try {
            if (com.baidu.mshield.b.a.d.b(context)) {
                com.baidu.mshield.b.c.a.a(" doDelayWork ");
                com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(context);
                if (!com.baidu.mshield.x6.e.f.c().equals(bVar.l())) {
                    i.a(context).a(1, true);
                }
                if (bVar.h() || i.f18555b) {
                    return;
                }
                i.a(context).a(4);
            }
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }

    public static f a(Context context) {
        if (f18550a == null) {
            synchronized (f.class) {
                try {
                    if (f18550a == null) {
                        f18550a = new f(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18550a;
    }

    public synchronized void a(long j) {
        try {
            com.baidu.mshield.b.c.a.a("startCheckDelayTime=" + j);
            com.baidu.mshield.x6.e.c.b().postDelayed(this.c, j);
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }
}
