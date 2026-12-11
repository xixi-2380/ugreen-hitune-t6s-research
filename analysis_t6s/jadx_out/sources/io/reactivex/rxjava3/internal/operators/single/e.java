package io.reactivex.rxjava3.internal.operators.single;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;
import Nb.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f33010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.h f33011b;

    public e(y yVar, Ob.h hVar) {
        this.f33010a = yVar;
        this.f33011b = hVar;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        SingleFlatMapCompletable$FlatMapCompletableObserver singleFlatMapCompletable$FlatMapCompletableObserver = new SingleFlatMapCompletable$FlatMapCompletableObserver(interfaceC0243c, this.f33011b);
        interfaceC0243c.onSubscribe(singleFlatMapCompletable$FlatMapCompletableObserver);
        this.f33010a.e(singleFlatMapCompletable$FlatMapCompletableObserver);
    }
}
