package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.ArrayCompositeDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableSequenceEqualSingle$EqualCoordinator<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final Ob.d comparer;
    final Nb.A downstream;
    final Nb.r first;
    final d0[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final Nb.r second;
    T v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    T f32880v2;

    public ObservableSequenceEqualSingle$EqualCoordinator(Nb.A a2, int i3, Nb.r rVar, Nb.r rVar2, Ob.d dVar) {
        this.downstream = a2;
        this.first = rVar;
        this.second = rVar2;
        this.comparer = dVar;
        this.observers = new d0[]{new d0(this, 0, i3), new d0(this, 1, i3)};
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
            d0[] d0VarArr = this.observers;
            d0VarArr[0].f32916b.clear();
            d0VarArr[1].f32916b.clear();
        }
    }

    public void drain() {
        Throwable th;
        Throwable th2;
        if (getAndIncrement() != 0) {
            return;
        }
        d0[] d0VarArr = this.observers;
        d0 d0Var = d0VarArr[0];
        io.reactivex.rxjava3.operators.h hVar = d0Var.f32916b;
        d0 d0Var2 = d0VarArr[1];
        io.reactivex.rxjava3.operators.h hVar2 = d0Var2.f32916b;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z10 = d0Var.f32917d;
            if (z10 && (th2 = d0Var.f32918e) != null) {
                cancel(hVar, hVar2);
                this.downstream.onError(th2);
                return;
            }
            boolean z11 = d0Var2.f32917d;
            if (z11 && (th = d0Var2.f32918e) != null) {
                cancel(hVar, hVar2);
                this.downstream.onError(th);
                return;
            }
            if (this.v1 == null) {
                this.v1 = (T) hVar.poll();
            }
            boolean z12 = this.v1 == null;
            if (this.f32880v2 == null) {
                this.f32880v2 = (T) hVar2.poll();
            }
            T t3 = this.f32880v2;
            boolean z13 = t3 == null;
            if (z10 && z11 && z12 && z13) {
                this.downstream.onSuccess(Boolean.TRUE);
                return;
            }
            if (z10 && z11 && z12 != z13) {
                cancel(hVar, hVar2);
                this.downstream.onSuccess(Boolean.FALSE);
                return;
            }
            if (!z12 && !z13) {
                try {
                    Ob.d dVar = this.comparer;
                    T t8 = this.v1;
                    ((w2.c) dVar).getClass();
                    if (!Objects.equals(t8, t3)) {
                        cancel(hVar, hVar2);
                        this.downstream.onSuccess(Boolean.FALSE);
                        return;
                    } else {
                        this.v1 = null;
                        this.f32880v2 = null;
                    }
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
        d0[] d0VarArr = this.observers;
        this.first.subscribe(d0VarArr[0]);
        this.second.subscribe(d0VarArr[1]);
    }
}
