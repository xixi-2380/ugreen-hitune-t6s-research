package com.google.common.cache;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.common.base.C f21574a;

    static {
        com.google.common.base.C p3;
        try {
            new LongAdder();
            p3 = new O();
        } catch (Throwable unused) {
            p3 = new P();
        }
        f21574a = p3;
    }

    public static N a() {
        return (N) f21574a.get();
    }
}
