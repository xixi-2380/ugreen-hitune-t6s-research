package io.reactivex.rxjava3.internal.operators.maybe;

import Nb.AbstractC0241a;
import Nb.InterfaceC0243c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends AbstractC0241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f32832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E8.h f32833b;

    public e(g gVar, E8.h hVar) {
        this.f32832a = gVar;
        this.f32833b = hVar;
    }

    @Override // Nb.AbstractC0241a
    public final void h(InterfaceC0243c interfaceC0243c) {
        MaybeFlatMapCompletable$FlatMapCompletableObserver maybeFlatMapCompletable$FlatMapCompletableObserver = new MaybeFlatMapCompletable$FlatMapCompletableObserver(interfaceC0243c, this.f32833b);
        interfaceC0243c.onSubscribe(maybeFlatMapCompletable$FlatMapCompletableObserver);
        this.f32832a.b(maybeFlatMapCompletable$FlatMapCompletableObserver);
    }
}
