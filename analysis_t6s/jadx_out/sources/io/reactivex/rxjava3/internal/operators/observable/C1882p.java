package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1882p extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32961b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1882p(Nb.o oVar, Object obj, int i3) {
        super(oVar);
        this.f32961b = i3;
        this.c = obj;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        switch (this.f32961b) {
            case 0:
                this.f32901a.subscribe(new ObservableDoFinally$DoFinallyObserver(tVar, (Ob.a) this.c));
                break;
            case 1:
                SequentialDisposable sequentialDisposable = new SequentialDisposable();
                tVar.onSubscribe(sequentialDisposable);
                new ObservableRetryPredicate$RepeatObserver(tVar, Long.MAX_VALUE, (p192p2.d) this.c, sequentialDisposable, this.f32901a).subscribeNext();
                break;
            case 2:
                Q q3 = new Q(tVar, (E8.h) this.c);
                tVar.onSubscribe(q3.c);
                this.f32901a.subscribe(q3);
                break;
            default:
                this.f32901a.subscribe(new e0(tVar, (A.n) this.c, 1));
                break;
        }
    }
}
