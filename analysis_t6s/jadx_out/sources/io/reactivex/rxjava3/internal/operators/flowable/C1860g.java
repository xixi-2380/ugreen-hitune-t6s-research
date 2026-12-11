package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1860g extends AbstractC1854a {
    public final boolean c;

    public C1860g(C1865l c1865l) {
        super(c1865l);
        this.c = true;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        this.f32800b.b(new FlowableElementAt$ElementAtSubscriber(iVar, 0L, null, this.c));
    }
}
