package io.reactivex.rxjava3.internal.operators.maybe;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends Nb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nb.m f32844b;

    public l(Nb.m mVar) {
        this.f32844b = mVar;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        ((Nb.j) this.f32844b).b(new MaybeToFlowable$MaybeToFlowableSubscriber(iVar));
    }
}
