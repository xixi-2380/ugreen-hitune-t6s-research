package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class B extends AbstractC1867a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32850b;
    public final Ob.h c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(Nb.o oVar, Ob.h hVar, int i3) {
        super(oVar);
        this.f32850b = i3;
        this.c = hVar;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        switch (this.f32850b) {
            case 0:
                this.f32901a.subscribe(new ObservableFlatMapCompletable$FlatMapCompletableMainObserver(tVar, this.c, false));
                break;
            case 1:
                io.reactivex.rxjava3.subjects.f fVar = new io.reactivex.rxjava3.subjects.f();
                try {
                    Object objApply = this.c.apply(fVar);
                    Objects.requireNonNull(objApply, "The selector returned a null ObservableSource");
                    Nb.r rVar = (Nb.r) objApply;
                    ObservablePublishSelector$TargetObserver observablePublishSelector$TargetObserver = new ObservablePublishSelector$TargetObserver(tVar);
                    rVar.subscribe(observablePublishSelector$TargetObserver);
                    this.f32901a.subscribe(new T(fVar, observablePublishSelector$TargetObserver, 0));
                } catch (Throwable th) {
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                    EmptyDisposable.error(th, tVar);
                    return;
                }
                break;
            default:
                this.f32901a.subscribe(new C1890y(tVar, this.c, 1));
                break;
        }
    }
}
