package io.reactivex.rxjava3.internal.operators.maybe;

import b3.s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends Nb.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.rxjava3.internal.operators.single.b f32830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f32831b;

    public d(io.reactivex.rxjava3.internal.operators.single.b bVar, s sVar) {
        this.f32830a = bVar;
        this.f32831b = sVar;
    }

    @Override // Nb.j
    public final void c(Nb.l lVar) {
        this.f32830a.e(new io.reactivex.rxjava3.internal.operators.completable.g(lVar, this.f32831b, 1));
    }
}
