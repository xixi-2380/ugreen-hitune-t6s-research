package io.reactivex.rxjava3.internal.operators.mixed;

import M8.f;
import Nb.AbstractC0241a;
import Nb.C;
import Nb.o;
import Nb.r;
import Nb.t;
import Nb.y;
import Ob.h;
import Ob.j;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.operators.maybe.g;
import io.reactivex.rxjava3.internal.operators.observable.K;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32847b;
    public final Object c;

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f32846a = i3;
        this.f32847b = obj;
        this.c = obj2;
    }

    @Override // Nb.o
    public final void o(t tVar) {
        switch (this.f32846a) {
            case 0:
                CompletableAndThenObservable$AndThenObservableObserver completableAndThenObservable$AndThenObservableObserver = new CompletableAndThenObservable$AndThenObservableObserver(tVar, (o) this.c);
                tVar.onSubscribe(completableAndThenObservable$AndThenObservableObserver);
                ((AbstractC0241a) this.f32847b).g(completableAndThenObservable$AndThenObservableObserver);
                break;
            case 1:
                MaybeFlatMapObservable$FlatMapObserver maybeFlatMapObservable$FlatMapObserver = new MaybeFlatMapObservable$FlatMapObserver(tVar, (f) this.c);
                tVar.onSubscribe(maybeFlatMapObservable$FlatMapObserver);
                ((g) this.f32847b).b(maybeFlatMapObservable$FlatMapObserver);
                break;
            case 2:
                r rVar = (K) this.f32847b;
                p047d8.b bVar = (p047d8.b) this.c;
                if (!(rVar instanceof j)) {
                    rVar.subscribe(new ObservableSwitchMapSingle$SwitchMapSingleMainObserver(tVar, bVar, false));
                } else {
                    try {
                        Object obj = ((j) rVar).get();
                        C c = obj != null ? (C) bVar.apply(obj) : null;
                        if (c != null) {
                            ((y) c).e(io.reactivex.rxjava3.internal.operators.single.j.u(tVar));
                        } else {
                            EmptyDisposable.complete(tVar);
                        }
                    } catch (Throwable th) {
                        com.facebook.imagepipeline.nativecode.b.j0(th);
                        EmptyDisposable.error(th, tVar);
                        return;
                    }
                }
                break;
            default:
                SingleFlatMapObservable$FlatMapObserver singleFlatMapObservable$FlatMapObserver = new SingleFlatMapObservable$FlatMapObserver(tVar, (h) this.c);
                tVar.onSubscribe(singleFlatMapObservable$FlatMapObserver);
                ((y) this.f32847b).e(singleFlatMapObservable$FlatMapObserver);
                break;
        }
    }
}
