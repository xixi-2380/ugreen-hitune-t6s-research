package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.observable.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1880n extends Nb.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f32955b;
    public final Object c;

    public /* synthetic */ C1880n(int i3, Object obj, Object obj2) {
        this.f32954a = i3;
        this.f32955b = obj;
        this.c = obj2;
    }

    @Override // Nb.o
    public final void o(Nb.t tVar) {
        switch (this.f32954a) {
            case 0:
                SequentialDisposable sequentialDisposable = new SequentialDisposable();
                tVar.onSubscribe(sequentialDisposable);
                ((Nb.r) this.c).subscribe(new C1879m(this, sequentialDisposable, tVar));
                break;
            case 1:
                try {
                    Object objApply = ((Ob.h) this.c).apply(this.f32955b);
                    Objects.requireNonNull(objApply, "The mapper returned a null ObservableSource");
                    Nb.r rVar = (Nb.r) objApply;
                    if (!(rVar instanceof Ob.j)) {
                        rVar.subscribe(tVar);
                    } else {
                        try {
                            Object obj = ((Ob.j) rVar).get();
                            if (obj != null) {
                                ObservableScalarXMap$ScalarDisposable observableScalarXMap$ScalarDisposable = new ObservableScalarXMap$ScalarDisposable(tVar, obj);
                                tVar.onSubscribe(observableScalarXMap$ScalarDisposable);
                                observableScalarXMap$ScalarDisposable.run();
                            } else {
                                EmptyDisposable.complete(tVar);
                            }
                        } catch (Throwable th) {
                            com.facebook.imagepipeline.nativecode.b.j0(th);
                            EmptyDisposable.error(th, tVar);
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    EmptyDisposable.error(th2, tVar);
                    return;
                }
                break;
            default:
                ((io.reactivex.rxjava3.subjects.k) this.f32955b).subscribe(tVar);
                ((AtomicBoolean) this.c).set(true);
                break;
        }
    }

    public boolean u() {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        return !atomicBoolean.get() && atomicBoolean.compareAndSet(false, true);
    }

    public C1880n(io.reactivex.rxjava3.subjects.k kVar) {
        this.f32954a = 2;
        this.f32955b = kVar;
        this.c = new AtomicBoolean();
    }
}
