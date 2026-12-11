package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1884s extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.g f32975b;
    public final Ob.a c;

    public C1884s(Nb.o oVar, Ob.g gVar, Ob.a aVar) {
        super(oVar);
        this.f32975b = gVar;
        this.c = aVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        this.f32901a.subscribe(new io.reactivex.rxjava3.internal.observers.e(tVar, this.f32975b, this.c));
    }
}
