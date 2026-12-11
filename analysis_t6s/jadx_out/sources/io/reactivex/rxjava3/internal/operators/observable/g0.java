package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32927b;
    public final Nb.x c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(Nb.o oVar, Nb.x xVar, int i3) {
        super(oVar);
        this.f32927b = i3;
        this.c = xVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        switch (this.f32927b) {
            case 0:
                ObservableSubscribeOn$SubscribeOnObserver observableSubscribeOn$SubscribeOnObserver = new ObservableSubscribeOn$SubscribeOnObserver(tVar);
                tVar.onSubscribe(observableSubscribeOn$SubscribeOnObserver);
                observableSubscribeOn$SubscribeOnObserver.setDisposable(this.c.c(new f0(0, this, observableSubscribeOn$SubscribeOnObserver)));
                break;
            case 1:
                this.f32901a.subscribe(new ObservableUnsubscribeOn$UnsubscribeObserver(tVar, this.c));
                break;
            default:
                io.reactivex.rxjava3.observers.b bVar = new io.reactivex.rxjava3.observers.b(tVar);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                this.f32901a.subscribe(new C1877k(bVar, this.c.b()));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Nb.o oVar, Nb.x xVar) {
        super(oVar);
        this.f32927b = 2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.c = xVar;
    }
}
