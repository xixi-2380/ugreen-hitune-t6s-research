package com.baidu.a.a.a.a;

import android.content.Context;
import com.baidu.bbalbscesium.c;
import com.baidu.bbalbscesium.f;
import com.baidu.bbalbscesium.g;
import com.baidu.bbalbscesium.h;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f15733a = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile a f15734e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f15735b;
    private h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f15736d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f15737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h.a f15738g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h.a f15739h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f15740i;

    private a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f15735b = applicationContext;
        this.f15737f = new c();
        this.c = new h(applicationContext, new com.baidu.bbalbscesium.f.a(applicationContext), this.f15737f);
        this.f15736d = new g(applicationContext, this.f15737f);
    }

    private h.a a() {
        h.a aVar = this.f15739h;
        if (aVar != null) {
            return aVar;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f15740i) > 3600000) {
            this.f15739h = b();
            this.f15740i = jCurrentTimeMillis;
        }
        h.a aVar2 = this.f15739h;
        if (aVar2 != null) {
            return aVar2;
        }
        if (this.f15738g == null) {
            this.f15739h = c(null);
        }
        return this.f15739h;
    }

    public static a b(Context context) {
        a aVar;
        synchronized (f.class) {
            try {
                if (f15734e == null) {
                    f15734e = new a(context);
                }
                aVar = f15734e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private h.a c(String str) {
        return this.c.b(str);
    }

    private h.a a(String str) {
        h.a aVarA = this.c.a();
        return aVarA == null ? b(str) : aVarA;
    }

    private h.a b() {
        return a((String) null);
    }

    public static String a(Context context) {
        String strB;
        synchronized (a.class) {
            strB = b(context).a().b();
        }
        return strB;
    }

    private h.a b(String str) {
        f fVarA = this.f15736d.a(str);
        if (fVarA != null) {
            return this.c.a(fVarA);
        }
        return null;
    }
}
