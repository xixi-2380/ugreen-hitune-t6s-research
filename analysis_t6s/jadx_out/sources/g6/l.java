package g6;

import io.reactivex.rxjava3.internal.operators.observable.h0;
import io.reactivex.rxjava3.internal.operators.observable.m0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Ob.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D1.e f30609b;

    public /* synthetic */ l(D1.e eVar, int i3) {
        this.f30608a = i3;
        this.f30609b = eVar;
    }

    @Override // Ob.h
    public final Object apply(Object obj) {
        switch (this.f30608a) {
            case 0:
                return (m0) this.f30609b.c;
            default:
                Nb.o oVar = (Nb.o) obj;
                D1.e eVar = this.f30609b;
                Nb.o oVarQ = oVar.q((l) eVar.f802d);
                int i3 = Nb.g.f3826a;
                io.reactivex.rxjava3.internal.functions.c.a(i3, "bufferSize");
                return new h0(oVar, oVarQ, i3, 1).g((p045d6.h) eVar.f803e, Integer.MAX_VALUE).k((p045d6.h) eVar.f801b);
        }
    }
}
