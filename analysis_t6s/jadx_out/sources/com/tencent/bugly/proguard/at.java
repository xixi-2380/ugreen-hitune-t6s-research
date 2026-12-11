package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class at {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static at f26505D = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f26506a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f26507b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f26508d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f26509e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f26510f = 20480;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f26511g = 3000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f26512h = 20480;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f26513i = 209715200;
    public static long j = 604800000;
    public static String k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f26514l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f26515m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f26516n = 5000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f26517o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f26518p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f26519q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f26520r;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Boolean f26521A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f26522B = 31;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f26523C = false;
    public final Context c;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final as f26524s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final av f26525t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final NativeCrashHandler f26526u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ac f26527v;
    public final ak w;
    public final ay x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public BuglyStrategy.a f26528y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public aw f26529z;

    private at(Context context, ak akVar, boolean z10, BuglyStrategy.a aVar) {
        f26506a = 1004;
        Context contextA = ap.a(context);
        this.c = contextA;
        ac acVarA = ac.a();
        this.f26527v = acVarA;
        this.w = akVar;
        this.f26528y = aVar;
        this.f26529z = null;
        as asVar = new as(contextA, ai.a(), C1428w.a(), acVarA, aVar);
        this.f26524s = asVar;
        aa aaVarA = aa.a(contextA);
        this.f26525t = new av(contextA, asVar, acVarA, aaVarA);
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance(contextA, aaVarA, asVar, acVarA, akVar, z10, null);
        this.f26526u = nativeCrashHandler;
        aaVarA.f26379N = nativeCrashHandler;
        if (ay.f26555f == null) {
            ay.f26555f = new ay(contextA, acVarA, aaVarA, akVar, asVar);
        }
        this.x = ay.f26555f;
    }

    public final synchronized void c() {
        this.f26525t.b();
        d();
        g();
    }

    public final void d() {
        this.f26526u.setUserOpened(false);
    }

    public final void e() {
        this.f26526u.setUserOpened(true);
    }

    public final void f() {
        new Handler(Looper.getMainLooper()).post(new M5.b(4));
        this.x.b(true);
    }

    public final void g() {
        new Handler(Looper.getMainLooper()).post(new M5.b(5));
        this.x.b(false);
    }

    public final synchronized void h() {
        int i3 = 0;
        while (true) {
            int i10 = i3 + 1;
            if (i3 < 30) {
                try {
                    al.a("try main sleep for make a test anr! try:%d/30 , kill it if you don't want to wait!", Integer.valueOf(i10));
                    ap.b(5000L);
                    i3 = i10;
                } catch (Throwable th) {
                    if (al.a(th)) {
                        return;
                    }
                    th.printStackTrace();
                    return;
                }
            }
        }
    }

    public final boolean i() {
        return this.x.f26556a.get();
    }

    public final boolean j() {
        return (this.f26522B & 16) > 0;
    }

    public final boolean k() {
        return (this.f26522B & 8) > 0;
    }

    public static synchronized at a(Context context, boolean z10, BuglyStrategy.a aVar) {
        try {
            if (f26505D == null) {
                f26505D = new at(context, ak.a(), z10, aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f26505D;
    }

    public final synchronized void b() {
        this.f26525t.a();
        e();
        f();
    }

    public static synchronized at a() {
        return f26505D;
    }

    public final synchronized void a(boolean z10, boolean z11, boolean z12) {
        this.f26526u.testNativeCrash(z10, z11, z12);
    }

    public final void a(CrashDetailBean crashDetailBean) {
        this.f26524s.b(crashDetailBean);
    }

    public final void a(long j2) {
        ak.a().a(new Ba.c(this, 11), j2);
    }
}
