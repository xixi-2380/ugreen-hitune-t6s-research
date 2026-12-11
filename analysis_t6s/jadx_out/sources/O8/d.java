package O8;

import Nb.AbstractC0241a;
import Nb.o;
import Nb.t;
import android.content.Context;
import io.reactivex.rxjava3.internal.operators.flowable.n;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import io.reactivex.rxjava3.internal.operators.observable.S;
import io.reactivex.rxjava3.internal.operators.observable.U;
import io.reactivex.rxjava3.internal.schedulers.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3913b;

    public /* synthetic */ d(Object obj, int i3) {
        this.f3912a = i3;
        this.f3913b = obj;
    }

    @Override // Nb.o
    public final void o(t tVar) {
        switch (this.f3912a) {
            case 0:
                ((C1869c) this.f3913b).subscribe(new c(tVar));
                break;
            case 1:
                ((U) this.f3913b).subscribe(tVar);
                break;
            default:
                ((AbstractC0241a) this.f3913b).g(new n(tVar, 1));
                break;
        }
    }

    public d(Context context) {
        this.f3912a = 1;
        C1869c c1869c = new C1869c(new P1.d(context), 1);
        y yVar = io.reactivex.rxjava3.schedulers.e.f33112d;
        this.f3913b = new U(new S(c1869c.p(yVar).t(yVar)));
    }
}
