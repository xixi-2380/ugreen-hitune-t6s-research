package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.AbstractC0241a;
import Nb.C;
import Nb.x;
import Nb.y;
import Z1.p;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.operators.observable.C1891z;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f33007b;
    public final Object c;

    public /* synthetic */ c(y yVar, Object obj, int i3) {
        this.f33006a = i3;
        this.f33007b = yVar;
        this.c = obj;
    }

    @Override // Nb.y
    public final void f(A a2) {
        switch (this.f33006a) {
            case 0:
                ((AbstractC0241a) this.c).g(new SingleDelayWithCompletable$OtherObserver(a2, (y) this.f33007b));
                break;
            case 1:
                ((C1891z) this.c).subscribe(new SingleDelayWithObservable$OtherSubscriber(a2, (b) this.f33007b));
                break;
            case 2:
                ((y) this.f33007b).e(new SingleDoFinally$DoFinallyObserver(a2, (p045d6.g) this.c));
                break;
            case 3:
                SequentialDisposable sequentialDisposable = new SequentialDisposable();
                a2.onSubscribe(sequentialDisposable);
                ((d) this.f33007b).e(new p082g1.c(this, sequentialDisposable, a2));
                break;
            case 4:
                ((c) this.f33007b).e(new p095h3.c(19, this, a2));
                break;
            case 5:
                ((y) this.f33007b).e(new p(10, a2, (com.ugreen.unisdk.h6magic.custom.ota.e) this.c));
                break;
            default:
                ((y) this.f33007b).e(new p095h3.c(20, this, a2));
                break;
        }
    }

    public c(d dVar, x xVar) {
        this.f33006a = 3;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f33007b = dVar;
        this.c = xVar;
    }
}
