package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ob.h f32902b;

    public a0(Nb.o oVar, Ob.h hVar) {
        super(oVar);
        this.f32902b = hVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        io.reactivex.rxjava3.subjects.h hVarU = new io.reactivex.rxjava3.subjects.f().u();
        try {
            Object objApply = this.f32902b.apply(hVarU);
            Objects.requireNonNull(objApply, "The handler returned a null ObservableSource");
            Nb.r rVar = (Nb.r) objApply;
            ObservableRetryWhen$RepeatWhenObserver observableRetryWhen$RepeatWhenObserver = new ObservableRetryWhen$RepeatWhenObserver(tVar, hVarU, this.f32901a);
            tVar.onSubscribe(observableRetryWhen$RepeatWhenObserver);
            rVar.subscribe(observableRetryWhen$RepeatWhenObserver.inner);
            observableRetryWhen$RepeatWhenObserver.subscribeNext();
        } catch (Throwable th) {
            com.facebook.imagepipeline.nativecode.b.j0(th);
            EmptyDisposable.error(th, tVar);
        }
    }
}
