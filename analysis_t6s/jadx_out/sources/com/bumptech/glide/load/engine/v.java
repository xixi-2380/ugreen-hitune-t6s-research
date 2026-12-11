package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19494b;
    public final A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f19495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N1.d f19496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f19498g;

    public v(A a2, boolean z10, boolean z11, N1.d dVar, u uVar) {
        p071f2.f.c(a2, "Argument must not be null");
        this.c = a2;
        this.f19493a = z10;
        this.f19494b = z11;
        this.f19496e = dVar;
        p071f2.f.c(uVar, "Argument must not be null");
        this.f19495d = uVar;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final int a() {
        return this.c.a();
    }

    public final synchronized void b() {
        if (this.f19498g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f19497f++;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Class c() {
        return this.c.c();
    }

    public final void d() {
        boolean z10;
        synchronized (this) {
            int i3 = this.f19497f;
            if (i3 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i10 = i3 - 1;
            this.f19497f = i10;
            if (i10 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            ((n) this.f19495d).e(this.f19496e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Object get() {
        return this.c.get();
    }

    @Override // com.bumptech.glide.load.engine.A
    public final synchronized void recycle() {
        if (this.f19497f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f19498g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f19498g = true;
        if (this.f19494b) {
            this.c.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f19493a + ", listener=" + this.f19495d + ", key=" + this.f19496e + ", acquired=" + this.f19497f + ", isRecycled=" + this.f19498g + ", resource=" + this.c + '}';
    }
}
