package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.x;
import Nb.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f33014b;
    public final x c;

    public /* synthetic */ g(y yVar, x xVar, int i3) {
        this.f33013a = i3;
        this.f33014b = yVar;
        this.c = xVar;
    }

    @Override // Nb.y
    public final void f(A a2) {
        switch (this.f33013a) {
            case 0:
                this.f33014b.e(new SingleObserveOn$ObserveOnSingleObserver(a2, this.c));
                break;
            default:
                SingleSubscribeOn$SubscribeOnObserver singleSubscribeOn$SubscribeOnObserver = new SingleSubscribeOn$SubscribeOnObserver(a2, this.f33014b);
                a2.onSubscribe(singleSubscribeOn$SubscribeOnObserver);
                singleSubscribeOn$SubscribeOnObserver.task.replace(this.c.c(singleSubscribeOn$SubscribeOnObserver));
                break;
        }
    }
}
