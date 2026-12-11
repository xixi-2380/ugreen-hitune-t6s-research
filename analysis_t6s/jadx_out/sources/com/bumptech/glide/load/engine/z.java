package com.bumptech.glide.load.engine;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements A, p083g2.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.common.reflect.x f19503e = p083g2.d.a(20, new p192p2.d(13));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p083g2.e f19504a = new p083g2.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A f19505b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19506d;

    @Override // com.bumptech.glide.load.engine.A
    public final int a() {
        return this.f19505b.a();
    }

    @Override // p083g2.b
    public final p083g2.e b() {
        return this.f19504a;
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Class c() {
        return this.f19505b.c();
    }

    public final synchronized void d() {
        this.f19504a.a();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.f19506d) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.A
    public final Object get() {
        return this.f19505b.get();
    }

    @Override // com.bumptech.glide.load.engine.A
    public final synchronized void recycle() {
        this.f19504a.a();
        this.f19506d = true;
        if (!this.c) {
            this.f19505b.recycle();
            this.f19505b = null;
            f19503e.release(this);
        }
    }
}
