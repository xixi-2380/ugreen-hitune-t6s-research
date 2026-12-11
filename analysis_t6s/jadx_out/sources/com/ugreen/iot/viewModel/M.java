package com.ugreen.iot.viewModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements androidx.p011lifecycle.k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.iot.repository.p f29148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ugreen.care.domain.repo.k f29149b;
    public final com.ugreen.care.repo.a c;

    public M(com.ugreen.iot.repository.p pVar, com.ugreen.care.domain.repo.k kVar, com.ugreen.care.repo.a aVar) {
        this.f29148a = pVar;
        this.f29149b = kVar;
        this.c = aVar;
    }

    @Override // androidx.p011lifecycle.k0
    public final androidx.p011lifecycle.i0 b(Class cls) {
        if (!cls.isAssignableFrom(T.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        return new T(this.f29148a, this.f29149b, this.c);
    }
}
