package com.baidu.platform.comapi.bmsdk;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BmObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final long f18616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f18617b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f18618d;

    private BmObject() {
        this.c = "";
        this.f18618d = "";
        this.f18617b = 0;
        this.f18616a = 0L;
    }

    private void b() {
        long j = this.f18616a;
        if (j != 0) {
            nativeFinalizer(j);
        }
    }

    private static native void nativeFinalizer(long j);

    public long a() {
        return this.f18616a;
    }

    public void finalize() throws Throwable {
        try {
            b();
            super.finalize();
        } catch (Throwable unused) {
            super.finalize();
        }
    }

    public BmObject(int i3, long j) {
        this.c = "";
        this.f18618d = "";
        this.f18617b = i3;
        this.f18616a = j;
    }
}
