package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.ArrayCompositeDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableSequenceEqual$EqualCoordinator<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final Ob.d comparer;
    final Nb.t downstream;
    final Nb.r first;
    final c0[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final Nb.r second;
    T v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    T f32879v2;

    public ObservableSequenceEqual$EqualCoordinator(Nb.t tVar, int i3, Nb.r rVar, Nb.r rVar2, Ob.d dVar) {
        this.downstream = tVar;
        this.first = rVar;
        this.second = rVar2;
        this.comparer = dVar;
        this.observers = new c0[]{new c0(this, 0, i3), new c0(this, 1, i3)};
    }

    public void cancel(io.reactivex.rxjava3.operators.h hVar, io.reactivex.rxjava3.operators.h hVar2) {
        this.cancelled = true;
        hVar.clear();
        hVar2.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.resources.dispose();
        if (getAndIncrement() == 0) {
            c0[] c0VarArr = this.observers;
            c0VarArr[0].f32910b.clear();
            c0VarArr[1].f32910b.clear();
        }
    }

    public void drain() {
        Throwable th;
        Throwable th2;
        if (getAndIncrement() != 0) {
            return;
        }
        c0[] c0VarArr = this.observers;
        c0 c0Var = c0VarArr[0];
        io.reactivex.rxjava3.operators.h hVar = c0Var.f32910b;
        c0 c0Var2 = c0VarArr[1];
        io.reactivex.rxjava3.operators.h hVar2 = c0Var2.f32910b;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z10 = c0Var.f32911d;
            if (z10 && (th2 = c0Var.f32912e) != null) {
                cancel(hVar, hVar2);
                this.downstream.onError(th2);
                return;
            }
            boolean z11 = c0Var2.f32911d;
            if (z11 && (th = c0Var2.f32912e) != null) {
                cancel(hVar, hVar2);
                this.downstream.onError(th);
                return;
            }
            if (this.v1 == null) {
                this.v1 = (T) hVar.poll();
            }
            boolean z12 = this.v1 == null;
            if (this.f32879v2 == null) {
                this.f32879v2 = (T) hVar2.poll();
            }
            T t3 = this.f32879v2;
            boolean z13 = t3 == null;
            if (z10 && z11 && z12 && z13) {
                this.downstream.onNext(Boolean.TRUE);
                this.downstream.onComplete();
                return;
            }
            if (z10 && z11 && z12 != z13) {
                cancel(hVar, hVar2);
                this.downstream.onNext(Boolean.FALSE);
                this.downstream.onComplete();
                return;
            }
            if (!z12 && !z13) {
                try {
                    Ob.d dVar = this.comparer;
                    T t8 = this.v1;
                    ((w2.c) dVar).getClass();
                    if (!Objects.equals(t8, t3)) {
                        cancel(hVar, hVar2);
                        this.downstream.onNext(Boolean.FALSE);
                        this.downstream.onComplete();
                        return;
                    }
                    this.v1 = null;
                    this.f32879v2 = null;
                } catch (Throwable th3) {
                    com.facebook.imagepipeline.nativecode.b.j0(th3);
                    cancel(hVar, hVar2);
                    this.downstream.onError(th3);
                    return;
                }
            }
            if (z12 || z13) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        hVar.clear();
        hVar2.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    public boolean setDisposable(io.reactivex.rxjava3.disposables.b bVar, int i3) {
        return this.resources.setResource(i3, bVar);
    }

    public void subscribe() {
        c0[] c0VarArr = this.observers;
        this.first.subscribe(c0VarArr[0]);
        this.second.subscribe(c0VarArr[1]);
    }
}
