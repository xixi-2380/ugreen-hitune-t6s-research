package com.jakewharton.rxrelay3;

import Nb.t;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Rb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PublishRelay$PublishDisposable[] f22626b = new PublishRelay$PublishDisposable[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f22627a = new AtomicReference(f22626b);

    @Override // Ob.g
    public final void accept(Object obj) {
        if (obj == null) {
            throw new NullPointerException("value == null");
        }
        for (PublishRelay$PublishDisposable publishRelay$PublishDisposable : (PublishRelay$PublishDisposable[]) this.f22627a.get()) {
            publishRelay$PublishDisposable.onNext(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nb.o
    public final void o(t tVar) {
        PublishRelay$PublishDisposable publishRelay$PublishDisposable = new PublishRelay$PublishDisposable(tVar, this);
        tVar.onSubscribe(publishRelay$PublishDisposable);
        loop0: while (true) {
            AtomicReference atomicReference = this.f22627a;
            PublishRelay$PublishDisposable[] publishRelay$PublishDisposableArr = (PublishRelay$PublishDisposable[]) atomicReference.get();
            int length = publishRelay$PublishDisposableArr.length;
            PublishRelay$PublishDisposable[] publishRelay$PublishDisposableArr2 = new PublishRelay$PublishDisposable[length + 1];
            System.arraycopy(publishRelay$PublishDisposableArr, 0, publishRelay$PublishDisposableArr2, 0, length);
            publishRelay$PublishDisposableArr2[length] = publishRelay$PublishDisposable;
            do {
                if (atomicReference.compareAndSet(publishRelay$PublishDisposableArr, publishRelay$PublishDisposableArr2)) {
                    break loop0;
                }
            } while (atomicReference.get() == publishRelay$PublishDisposableArr);
        }
        if (publishRelay$PublishDisposable.isDisposed()) {
            x(publishRelay$PublishDisposable);
        }
    }

    public final boolean w() {
        return ((PublishRelay$PublishDisposable[]) this.f22627a.get()).length != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(PublishRelay$PublishDisposable publishRelay$PublishDisposable) {
        while (true) {
            AtomicReference atomicReference = this.f22627a;
            PublishRelay$PublishDisposable[] publishRelay$PublishDisposableArr = (PublishRelay$PublishDisposable[]) atomicReference.get();
            PublishRelay$PublishDisposable[] publishRelay$PublishDisposableArr2 = f22626b;
            if (publishRelay$PublishDisposableArr == publishRelay$PublishDisposableArr2) {
                return;
            }
            int length = publishRelay$PublishDisposableArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (publishRelay$PublishDisposableArr[i3] == publishRelay$PublishDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length != 1) {
                publishRelay$PublishDisposableArr2 = new PublishRelay$PublishDisposable[length - 1];
                System.arraycopy(publishRelay$PublishDisposableArr, 0, publishRelay$PublishDisposableArr2, 0, i3);
                System.arraycopy(publishRelay$PublishDisposableArr, i3 + 1, publishRelay$PublishDisposableArr2, i3, (length - i3) - 1);
            }
            while (!atomicReference.compareAndSet(publishRelay$PublishDisposableArr, publishRelay$PublishDisposableArr2)) {
                if (atomicReference.get() != publishRelay$PublishDisposableArr) {
                }
            }
            return;
        }
    }
}
