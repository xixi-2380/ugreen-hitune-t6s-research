package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1886u extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32986b;

    public C1886u(Nb.o oVar, boolean z10) {
        super(oVar);
        this.f32986b = z10;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        this.f32901a.subscribe(new C1885t(tVar, this.f32986b));
    }
}
