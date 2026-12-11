package io.reactivex.rxjava3.internal.operators.single;

import Nb.A;
import Nb.y;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends y implements A {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SingleCache$CacheDisposable[] f32998f = new SingleCache$CacheDisposable[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SingleCache$CacheDisposable[] f32999g = new SingleCache$CacheDisposable[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f33000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f33001b = new AtomicInteger();
    public final AtomicReference c = new AtomicReference(f32998f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f33003e;

    public a(c cVar) {
        this.f33000a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nb.y
    public final void f(A a2) {
        SingleCache$CacheDisposable singleCache$CacheDisposable = new SingleCache$CacheDisposable(a2, this);
        a2.onSubscribe(singleCache$CacheDisposable);
        while (true) {
            AtomicReference atomicReference = this.c;
            SingleCache$CacheDisposable[] singleCache$CacheDisposableArr = (SingleCache$CacheDisposable[]) atomicReference.get();
            if (singleCache$CacheDisposableArr == f32999g) {
                Throwable th = this.f33003e;
                if (th != null) {
                    a2.onError(th);
                    return;
                } else {
                    a2.onSuccess(this.f33002d);
                    return;
                }
            }
            int length = singleCache$CacheDisposableArr.length;
            SingleCache$CacheDisposable[] singleCache$CacheDisposableArr2 = new SingleCache$CacheDisposable[length + 1];
            System.arraycopy(singleCache$CacheDisposableArr, 0, singleCache$CacheDisposableArr2, 0, length);
            singleCache$CacheDisposableArr2[length] = singleCache$CacheDisposable;
            do {
                if (atomicReference.compareAndSet(singleCache$CacheDisposableArr, singleCache$CacheDisposableArr2)) {
                    if (singleCache$CacheDisposable.isDisposed()) {
                        j(singleCache$CacheDisposable);
                    }
                    if (this.f33001b.getAndIncrement() == 0) {
                        this.f33000a.e(this);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == singleCache$CacheDisposableArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(SingleCache$CacheDisposable singleCache$CacheDisposable) {
        SingleCache$CacheDisposable[] singleCache$CacheDisposableArr;
        while (true) {
            AtomicReference atomicReference = this.c;
            SingleCache$CacheDisposable[] singleCache$CacheDisposableArr2 = (SingleCache$CacheDisposable[]) atomicReference.get();
            int length = singleCache$CacheDisposableArr2.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (singleCache$CacheDisposableArr2[i3] == singleCache$CacheDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                singleCache$CacheDisposableArr = f32998f;
            } else {
                SingleCache$CacheDisposable[] singleCache$CacheDisposableArr3 = new SingleCache$CacheDisposable[length - 1];
                System.arraycopy(singleCache$CacheDisposableArr2, 0, singleCache$CacheDisposableArr3, 0, i3);
                System.arraycopy(singleCache$CacheDisposableArr2, i3 + 1, singleCache$CacheDisposableArr3, i3, (length - i3) - 1);
                singleCache$CacheDisposableArr = singleCache$CacheDisposableArr3;
            }
            while (!atomicReference.compareAndSet(singleCache$CacheDisposableArr2, singleCache$CacheDisposableArr)) {
                if (atomicReference.get() != singleCache$CacheDisposableArr2) {
                }
            }
            return;
        }
    }

    @Override // Nb.A
    public final void onError(Throwable th) {
        this.f33003e = th;
        for (SingleCache$CacheDisposable singleCache$CacheDisposable : (SingleCache$CacheDisposable[]) this.c.getAndSet(f32999g)) {
            if (!singleCache$CacheDisposable.isDisposed()) {
                singleCache$CacheDisposable.downstream.onError(th);
            }
        }
    }

    @Override // Nb.A
    public final void onSuccess(Object obj) {
        this.f33002d = obj;
        for (SingleCache$CacheDisposable singleCache$CacheDisposable : (SingleCache$CacheDisposable[]) this.c.getAndSet(f32999g)) {
            if (!singleCache$CacheDisposable.isDisposed()) {
                singleCache$CacheDisposable.downstream.onSuccess(obj);
            }
        }
    }

    @Override // Nb.A
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
    }
}
