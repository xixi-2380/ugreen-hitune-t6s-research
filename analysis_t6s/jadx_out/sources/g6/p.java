package g6;

import p113i6.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements bleshadow.dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p123j1.a f30617b;
    public final p123j1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p183o6.a f30618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.facebook.imagepipeline.cache.m f30619e;

    public /* synthetic */ p(com.facebook.imagepipeline.cache.m mVar, p123j1.a aVar, p183o6.a aVar2, com.facebook.imagepipeline.cache.m mVar2, int i3) {
        this.f30616a = i3;
        this.f30617b = mVar;
        this.c = aVar;
        this.f30618d = aVar2;
        this.f30619e = mVar2;
    }

    @Override // p123j1.a
    public final Object get() {
        switch (this.f30616a) {
            case 0:
                return new o((s) this.f30617b.get(), (c) this.c.get(), (D1.e) this.f30618d.get(), (a) this.f30619e.get(), 0);
            default:
                return new o((s) this.f30617b.get(), (c) this.c.get(), (D1.e) this.f30618d.get(), (a) this.f30619e.get(), 1);
        }
    }
}
