package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p203q.a f12879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f12880b;
    public final /* synthetic */ p068f.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.result.c f12881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H f12882e;

    public D(H h10, p203q.a aVar, AtomicReference atomicReference, p068f.b bVar, androidx.activity.result.c cVar) {
        this.f12882e = h10;
        this.f12879a = aVar;
        this.f12880b = atomicReference;
        this.c = bVar;
        this.f12881d = cVar;
    }

    @Override // androidx.fragment.app.F
    public final void a() {
        H h10 = this.f12882e;
        this.f12880b.set(this.f12879a.apply(null).c(h10.generateActivityResultKey(), h10, this.c, this.f12881d));
    }
}
