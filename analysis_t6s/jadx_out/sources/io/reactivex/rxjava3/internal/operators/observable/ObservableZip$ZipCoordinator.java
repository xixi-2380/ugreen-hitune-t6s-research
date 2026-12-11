package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ObservableZip$ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.rxjava3.disposables.b {
    private static final long serialVersionUID = 2983708048395377667L;
    volatile boolean cancelled;
    final boolean delayError;
    final Nb.t downstream;
    final t0[] observers;
    final T[] row;
    final Ob.h zipper;

    public ObservableZip$ZipCoordinator(Nb.t tVar, Ob.h hVar, int i3, boolean z10) {
        this.downstream = tVar;
        this.zipper = hVar;
        this.observers = new t0[i3];
        this.row = (T[]) new Object[i3];
        this.delayError = z10;
    }

    public void cancel() {
        clear();
        cancelSources();
    }

    public void cancelSources() {
        for (t0 t0Var : this.observers) {
            DisposableHelper.dispose(t0Var.f32985e);
        }
    }

    public boolean checkTerminated(boolean z10, boolean z11, Nb.t tVar, boolean z12, t0 t0Var) {
        if (this.cancelled) {
            cancel();
            return true;
        }
        if (!z10) {
            return false;
        }
        if (z12) {
            if (!z11) {
                return false;
            }
            Throwable th = t0Var.f32984d;
            this.cancelled = true;
            cancel();
            if (th != null) {
                tVar.onError(th);
            } else {
                tVar.onComplete();
            }
            return true;
        }
        Throwable th2 = t0Var.f32984d;
        if (th2 != null) {
            this.cancelled = true;
            cancel();
            tVar.onError(th2);
            return true;
        }
        if (!z11) {
            return false;
        }
        this.cancelled = true;
        cancel();
        tVar.onComplete();
        return true;
    }

    public void clear() {
        for (t0 t0Var : this.observers) {
            t0Var.f32983b.clear();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelSources();
        if (getAndIncrement() == 0) {
            clear();
        }
    }

    public void drain() {
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        t0[] t0VarArr = this.observers;
        Nb.t tVar = this.downstream;
        T[] tArr = this.row;
        boolean z10 = this.delayError;
        int iAddAndGet = 1;
        while (true) {
            int i3 = 0;
            int i10 = 0;
            for (t0 t0Var : t0VarArr) {
                if (tArr[i10] == null) {
                    boolean z11 = t0Var.c;
                    Object objPoll = t0Var.f32983b.poll();
                    boolean z12 = objPoll == null;
                    if (checkTerminated(z11, z12, tVar, z10, t0Var)) {
                        return;
                    }
                    if (z12) {
                        i3++;
                    } else {
                        tArr[i10] = objPoll;
                    }
                } else if (t0Var.c && !z10 && (th = t0Var.f32984d) != null) {
                    this.cancelled = true;
                    cancel();
                    tVar.onError(th);
                    return;
                }
                i10++;
            }
            if (i3 != 0) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                try {
                    Object objApply = this.zipper.apply(tArr.clone());
                    Objects.requireNonNull(objApply, "The zipper returned a null value");
                    tVar.onNext(objApply);
                    Arrays.fill(tArr, (Object) null);
                } catch (Throwable th2) {
                    com.facebook.imagepipeline.nativecode.b.j0(th2);
                    cancel();
                    tVar.onError(th2);
                    return;
                }
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    public void subscribe(Nb.r[] rVarArr, int i3) {
        t0[] t0VarArr = this.observers;
        int length = t0VarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            t0VarArr[i10] = new t0(this, i3);
        }
        lazySet(0);
        this.downstream.onSubscribe(this);
        for (int i11 = 0; i11 < length && !this.cancelled; i11++) {
            rVarArr[i11].subscribe(t0VarArr[i11]);
        }
    }
}
