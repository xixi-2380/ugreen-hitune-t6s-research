package io.reactivex.rxjava3.internal.operators.maybe;

import Nb.o;
import Nb.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.j f32845a;

    public m(Nb.j jVar) {
        this.f32845a = jVar;
    }

    @Override // Nb.o
    public final void o(t tVar) {
        this.f32845a.b(new MaybeToObservable$MaybeToObservableObserver(tVar));
    }
}
