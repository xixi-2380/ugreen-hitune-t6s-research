package com.google.common.cache;

/* JADX INFO: renamed from: com.google.common.cache.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1162a implements InterfaceC1163b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f21577a = Q.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f21578b = Q.a();
    public final N c = Q.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N f21579d = Q.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final N f21580e = Q.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N f21581f = Q.a();

    public static long h(long j) {
        if (j >= 0) {
            return j;
        }
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.cache.InterfaceC1163b
    public final void a(int i3) {
        this.f21577a.add(i3);
    }

    @Override // com.google.common.cache.InterfaceC1163b
    public final void b(int i3) {
        this.f21578b.add(i3);
    }

    @Override // com.google.common.cache.InterfaceC1163b
    public final void c() {
        this.f21581f.increment();
    }

    @Override // com.google.common.cache.InterfaceC1163b
    public final void d(long j) {
        this.f21579d.increment();
        this.f21580e.add(j);
    }

    @Override // com.google.common.cache.InterfaceC1163b
    public final void e(long j) {
        this.c.increment();
        this.f21580e.add(j);
    }

    @Override // com.google.common.cache.InterfaceC1163b
    public final C1171j f() {
        return new C1171j(h(this.f21577a.sum()), h(this.f21578b.sum()), h(this.c.sum()), h(this.f21579d.sum()), h(this.f21580e.sum()), h(this.f21581f.sum()));
    }

    public final void g(InterfaceC1163b interfaceC1163b) {
        C1171j c1171jF = interfaceC1163b.f();
        this.f21577a.add(c1171jF.f21599a);
        this.f21578b.add(c1171jF.f21600b);
        this.c.add(c1171jF.c);
        this.f21579d.add(c1171jF.f21601d);
        this.f21580e.add(c1171jF.f21602e);
        this.f21581f.add(c1171jF.f21603f);
    }
}
