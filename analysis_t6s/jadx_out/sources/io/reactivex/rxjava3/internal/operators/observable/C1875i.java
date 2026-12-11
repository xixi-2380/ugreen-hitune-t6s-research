package io.reactivex.rxjava3.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1875i extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32933b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1875i(Nb.r rVar, int i3) {
        super(rVar);
        this.f32933b = i3;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        switch (this.f32933b) {
            case 0:
                this.f32901a.subscribe(new C1874h(tVar, 0));
                break;
            case 1:
                this.f32901a.subscribe(new C1881o(tVar));
                break;
            case 2:
                this.f32901a.subscribe(new I(tVar, 0));
                break;
            case 3:
                this.f32901a.subscribe(new I(tVar, 1));
                break;
            case 4:
                this.f32901a.subscribe(new C1874h(tVar));
                break;
            default:
                this.f32901a.subscribe(new C1887v(tVar));
                break;
        }
    }
}
