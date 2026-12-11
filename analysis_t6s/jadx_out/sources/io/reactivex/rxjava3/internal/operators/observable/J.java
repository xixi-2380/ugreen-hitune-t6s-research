package io.reactivex.rxjava3.internal.operators.observable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class J extends AbstractC0241a implements Qb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.o f32867a;

    public J(Nb.o oVar) {
        this.f32867a = oVar;
    }

    @Override // Qb.a
    public final Nb.o a() {
        return new C1875i(this.f32867a, 2);
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        this.f32867a.subscribe(new I(interfaceC0243c, 2));
    }
}
