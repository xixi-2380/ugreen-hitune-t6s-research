package androidx.core.util;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends Pools$SimplePool {
    public final Object c;

    public e(int i3) {
        super(i3);
        this.c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, androidx.core.util.d
    public final Object acquire() {
        Object objAcquire;
        synchronized (this.c) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }

    @Override // androidx.core.util.Pools$SimplePool, androidx.core.util.d
    public final boolean release(Object instance) {
        boolean zRelease;
        h.g(instance, "instance");
        synchronized (this.c) {
            zRelease = super.release(instance);
        }
        return zRelease;
    }
}
