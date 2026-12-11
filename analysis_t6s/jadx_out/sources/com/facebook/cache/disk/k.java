package com.facebook.cache.disk;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f19913b = new Object();
    public static k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f19914d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f19915a;

    public static k a() {
        synchronized (f19913b) {
            try {
                k kVar = c;
                if (kVar == null) {
                    return new k();
                }
                c = kVar.f19915a;
                kVar.f19915a = null;
                f19914d--;
                return kVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (f19913b) {
            try {
                int i3 = f19914d;
                if (i3 < 5) {
                    f19914d = i3 + 1;
                    k kVar = c;
                    if (kVar != null) {
                        this.f19915a = kVar;
                    }
                    c = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
