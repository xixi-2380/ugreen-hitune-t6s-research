package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1888w extends Nb.j implements Qb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.o f32991a;

    public C1888w(Nb.o oVar) {
        this.f32991a = oVar;
    }

    @Override // Qb.a
    public final Nb.o a() {
        return new C1886u(this.f32991a, false);
    }

    @Override // Nb.j
    public final void c(Nb.l lVar) {
        this.f32991a.subscribe(new C1887v(lVar, 0));
    }
}
