package io.reactivex.rxjava3.subjects;

import Nb.t;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends j {
    public static final PublishSubject$PublishDisposable[] c = new PublishSubject$PublishDisposable[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PublishSubject$PublishDisposable[] f33129d = new PublishSubject$PublishDisposable[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f33130a = new AtomicReference(f33129d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f33131b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nb.o
    public final void o(t tVar) {
        PublishSubject$PublishDisposable publishSubject$PublishDisposable = new PublishSubject$PublishDisposable(tVar, this);
        tVar.onSubscribe(publishSubject$PublishDisposable);
        while (true) {
            AtomicReference atomicReference = this.f33130a;
            PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr = (PublishSubject$PublishDisposable[]) atomicReference.get();
            if (publishSubject$PublishDisposableArr == c) {
                Throwable th = this.f33131b;
                if (th != null) {
                    tVar.onError(th);
                    return;
                } else {
                    tVar.onComplete();
                    return;
                }
            }
            int length = publishSubject$PublishDisposableArr.length;
            PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr2 = new PublishSubject$PublishDisposable[length + 1];
            System.arraycopy(publishSubject$PublishDisposableArr, 0, publishSubject$PublishDisposableArr2, 0, length);
            publishSubject$PublishDisposableArr2[length] = publishSubject$PublishDisposable;
            do {
                if (atomicReference.compareAndSet(publishSubject$PublishDisposableArr, publishSubject$PublishDisposableArr2)) {
                    if (publishSubject$PublishDisposable.isDisposed()) {
                        v(publishSubject$PublishDisposable);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == publishSubject$PublishDisposableArr);
        }
    }

    @Override // Nb.t
    public final void onComplete() {
        AtomicReference atomicReference = this.f33130a;
        Object obj = atomicReference.get();
        Object obj2 = c;
        if (obj == obj2) {
            return;
        }
        PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr = (PublishSubject$PublishDisposable[]) atomicReference.getAndSet(obj2);
        for (PublishSubject$PublishDisposable publishSubject$PublishDisposable : publishSubject$PublishDisposableArr) {
            publishSubject$PublishDisposable.onComplete();
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        io.reactivex.rxjava3.internal.util.d.c(th, "onError called with a null Throwable.");
        AtomicReference atomicReference = this.f33130a;
        Object obj = atomicReference.get();
        Object obj2 = c;
        if (obj == obj2) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.f33131b = th;
        PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr = (PublishSubject$PublishDisposable[]) atomicReference.getAndSet(obj2);
        for (PublishSubject$PublishDisposable publishSubject$PublishDisposable : publishSubject$PublishDisposableArr) {
            publishSubject$PublishDisposable.onError(th);
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        io.reactivex.rxjava3.internal.util.d.c(obj, "onNext called with a null value.");
        for (PublishSubject$PublishDisposable publishSubject$PublishDisposable : (PublishSubject$PublishDisposable[]) this.f33130a.get()) {
            publishSubject$PublishDisposable.onNext(obj);
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (this.f33130a.get() == c) {
            bVar.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(PublishSubject$PublishDisposable publishSubject$PublishDisposable) {
        PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr;
        while (true) {
            AtomicReference atomicReference = this.f33130a;
            PublishSubject$PublishDisposable[] publishSubject$PublishDisposableArr2 = (PublishSubject$PublishDisposable[]) atomicReference.get();
            if (publishSubject$PublishDisposableArr2 == c || publishSubject$PublishDisposableArr2 == (publishSubject$PublishDisposableArr = f33129d)) {
                return;
            }
            int length = publishSubject$PublishDisposableArr2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (publishSubject$PublishDisposableArr2[i3] == publishSubject$PublishDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length != 1) {
                publishSubject$PublishDisposableArr = new PublishSubject$PublishDisposable[length - 1];
                System.arraycopy(publishSubject$PublishDisposableArr2, 0, publishSubject$PublishDisposableArr, 0, i3);
                System.arraycopy(publishSubject$PublishDisposableArr2, i3 + 1, publishSubject$PublishDisposableArr, i3, (length - i3) - 1);
            }
            while (!atomicReference.compareAndSet(publishSubject$PublishDisposableArr2, publishSubject$PublishDisposableArr)) {
                if (atomicReference.get() != publishSubject$PublishDisposableArr2) {
                }
            }
            return;
        }
    }
}
