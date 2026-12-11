package com.baidu.platform.comapi;

import android.app.Application;
import android.content.Context;
import com.baidu.platform.comapi.b.c;
import com.baidu.vi.VIContext;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f18602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f18603e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f18605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f18606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f18607i;
    private static boolean j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f18600a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f18601b = new AtomicBoolean(false);
    private static final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CountDownLatch f18604f = new CountDownLatch(1);

    public static boolean a() {
        return c.get();
    }

    public static void b() {
        while (true) {
            AtomicBoolean atomicBoolean = f18600a;
            boolean z10 = atomicBoolean.get();
            if (z10) {
                return;
            }
            if (atomicBoolean.compareAndSet(z10, true)) {
                a aVar = new a();
                f18603e = aVar;
                if (!aVar.a(f18602d)) {
                    throw new RuntimeException("BDMapSDKException: engine init failed");
                }
            }
        }
    }

    public static void c() {
        f18603e.b();
        f18600a.set(false);
    }

    public static Context d() {
        return f18602d;
    }

    public static boolean e() {
        return f18606h;
    }

    public static boolean f() {
        return f18607i;
    }

    public static boolean g() {
        return j;
    }

    public static void a(Application application, boolean z10, boolean z11, boolean z12, boolean z13) {
        if (application == null) {
            throw new RuntimeException("BDMapSDKException: Application Context is null");
        }
        f18605g = z10;
        f18606h = z11;
        f18607i = z12;
        j = z13;
        if (f18602d == null) {
            f18602d = application;
        }
        VIContext.init(application);
    }

    public static void a(com.baidu.platform.comapi.b.b bVar) {
        while (true) {
            AtomicBoolean atomicBoolean = c;
            boolean z10 = atomicBoolean.get();
            if (z10) {
                return;
            }
            if (atomicBoolean.compareAndSet(z10, true)) {
                if (bVar != null) {
                    try {
                        c.f18608a.a(bVar);
                    } catch (Throwable th) {
                        f18604f.countDown();
                        throw th;
                    }
                }
                f18604f.countDown();
            }
        }
    }
}
