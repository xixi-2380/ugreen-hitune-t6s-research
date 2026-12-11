package io.reactivex.rxjava3.internal.operators.maybe;

import Nb.A;
import Nb.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.j f32840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f32841b;

    public j(Nb.j jVar, y yVar) {
        this.f32840a = jVar;
        this.f32841b = yVar;
    }

    @Override // Nb.y
    public final void f(A a2) {
        this.f32840a.b(new MaybeSwitchIfEmptySingle$SwitchIfEmptyMaybeObserver(a2, this.f32841b));
    }
}
