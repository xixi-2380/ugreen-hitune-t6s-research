package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.g f32971b;
    public final Ob.g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ob.a f32972d;

    public r(Nb.o oVar, Ob.g gVar, Ob.g gVar2, Ob.a aVar) {
        super(oVar);
        this.f32971b = gVar;
        this.c = gVar2;
        this.f32972d = aVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        this.f32901a.subscribe(new C1883q(tVar, this.f32971b, this.c, this.f32972d));
    }
}
