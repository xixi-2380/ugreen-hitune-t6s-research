package com.google.common.cache;

import com.quick.qt.analytics.pro.az;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Unsafe f21575b;
    public static final long c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f21576a;

    static {
        try {
            Unsafe unsafe = Striped64.getUnsafe();
            f21575b = unsafe;
            c = unsafe.objectFieldOffset(V.class.getDeclaredField(az.av));
        } catch (Exception e10) {
            throw new Error(e10);
        }
    }

    public V(long j) {
        this.f21576a = j;
    }

    public final boolean a(long j, long j2) {
        return f21575b.compareAndSwapLong(this, c, j, j2);
    }
}
