package io.reactivex.rxjava3.internal.operators.single;

import Nb.C;
import Nb.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends Nb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f33019b;

    public i(C c) {
        this.f33019b = c;
    }

    @Override // Nb.g
    public final void c(Nb.i iVar) {
        ((y) this.f33019b).e(new SingleToFlowable$SingleToFlowableObserver(iVar));
    }
}
