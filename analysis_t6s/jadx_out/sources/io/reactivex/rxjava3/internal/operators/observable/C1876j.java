package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1876j extends Nb.y implements Qb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nb.o f32936b;

    public /* synthetic */ C1876j(Nb.o oVar, int i3) {
        this.f32935a = i3;
        this.f32936b = oVar;
    }

    @Override // Qb.a
    public final Nb.o a() {
        switch (this.f32935a) {
            case 0:
                return new C1875i((C1891z) this.f32936b, 0);
            default:
                return new C1886u(this.f32936b, true);
        }
    }

    @Override // Nb.y
    public final void f(Nb.A a2) {
        switch (this.f32935a) {
            case 0:
                ((C1891z) this.f32936b).subscribe(new C1874h(a2, 2));
                break;
            default:
                this.f32936b.subscribe(new C1887v(a2, 1));
                break;
        }
    }
}
