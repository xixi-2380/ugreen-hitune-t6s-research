package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.o;
import Nb.t;
import Nb.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f33020a;

    public j(y yVar) {
        this.f33020a = yVar;
    }

    public static A u(t tVar) {
        return new SingleToObservable$SingleToObservableObserver(tVar);
    }

    @Override // Nb.o
    public final void o(t tVar) {
        this.f33020a.e(new SingleToObservable$SingleToObservableObserver(tVar));
    }
}
