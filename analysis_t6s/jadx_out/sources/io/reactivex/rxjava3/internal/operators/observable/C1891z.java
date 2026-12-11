package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1891z extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32995b;
    public final Ob.i c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1891z(Nb.o oVar, Ob.i iVar, int i3) {
        super(oVar);
        this.f32995b = i3;
        this.c = iVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        switch (this.f32995b) {
            case 0:
                this.f32901a.subscribe(new C1890y(tVar, this.c, 0));
                break;
            default:
                this.f32901a.subscribe(new e0(tVar, this.c, 2));
                break;
        }
    }
}
