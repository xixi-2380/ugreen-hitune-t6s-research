package io.reactivex.rxjava3.internal.operators.observable;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C extends AbstractC0241a implements Qb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.o f32851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.h f32852b;

    public C(Nb.o oVar, Ob.h hVar) {
        this.f32851a = oVar;
        this.f32852b = hVar;
    }

    @Override // Qb.a
    public final Nb.o a() {
        return new B(this.f32851a, this.f32852b, 0);
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        this.f32851a.subscribe(new ObservableFlatMapCompletableCompletable$FlatMapCompletableMainObserver(interfaceC0243c, this.f32852b, false));
    }
}
