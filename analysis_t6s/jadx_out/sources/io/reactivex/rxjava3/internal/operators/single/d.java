package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f33009b;
    public final Ob.h c;

    public /* synthetic */ d(y yVar, Ob.h hVar, int i3) {
        this.f33008a = i3;
        this.c = hVar;
        this.f33009b = yVar;
    }

    @Override // Nb.y
    public final void f(A a2) {
        switch (this.f33008a) {
            case 0:
                this.f33009b.e(new SingleFlatMap$SingleFlatMapCallback(a2, this.c));
                break;
            default:
                this.f33009b.e(new p095h3.c(a2, 21, this.c, false));
                break;
        }
    }
}
