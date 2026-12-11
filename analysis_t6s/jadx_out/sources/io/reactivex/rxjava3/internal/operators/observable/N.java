package io.reactivex.rxjava3.internal.operators.observable;

import Nb.AbstractC0241a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class N extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0241a f32874b;

    public N(Nb.o oVar, AbstractC0241a abstractC0241a) {
        super(oVar);
        this.f32874b = abstractC0241a;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        ObservableMergeWithCompletable$MergeWithObserver observableMergeWithCompletable$MergeWithObserver = new ObservableMergeWithCompletable$MergeWithObserver(tVar);
        tVar.onSubscribe(observableMergeWithCompletable$MergeWithObserver);
        this.f32901a.subscribe(observableMergeWithCompletable$MergeWithObserver);
        this.f32874b.g(observableMergeWithCompletable$MergeWithObserver.otherObserver);
    }
}
