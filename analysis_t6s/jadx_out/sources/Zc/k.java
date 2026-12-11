package Zc;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6826b;
    public static final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f6828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f6829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final A3.e f6830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final A3.e f6831h;

    static {
        String property;
        int i3 = t.f35307a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f6825a = property;
        f6826b = kotlinx.coroutines.internal.a.j("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i10 = t.f35307a;
        if (i10 < 2) {
            i10 = 2;
        }
        c = kotlinx.coroutines.internal.a.k(i10, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f6827d = kotlinx.coroutines.internal.a.k(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f6828e = TimeUnit.SECONDS.toNanos(kotlinx.coroutines.internal.a.j("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f6829f = g.f6822a;
        int i11 = 6;
        f6830g = new A3.e(0, i11);
        f6831h = new A3.e(1, i11);
    }
}
