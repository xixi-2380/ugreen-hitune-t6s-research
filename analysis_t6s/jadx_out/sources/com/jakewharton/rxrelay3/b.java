package com.jakewharton.rxrelay3;

import Nb.t;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends Rb.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object[] f22620f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a[] f22621g = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f22622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f22623b;
    public final Lock c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lock f22624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22625e;

    public b() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock.readLock();
        this.f22624d = reentrantReadWriteLock.writeLock();
        this.f22623b = new AtomicReference(f22621g);
        this.f22622a = new AtomicReference();
    }

    @Override // Ob.g
    public final void accept(Object obj) {
        if (obj == null) {
            throw new NullPointerException("value == null");
        }
        Lock lock = this.f22624d;
        lock.lock();
        this.f22625e++;
        this.f22622a.lazySet(obj);
        lock.unlock();
        for (a aVar : (a[]) this.f22623b.get()) {
            long j = this.f22625e;
            if (!aVar.f22618g) {
                if (aVar.f22617f) {
                    aVar.test(obj);
                } else {
                    synchronized (aVar) {
                        try {
                            if (!aVar.f22618g) {
                                if (aVar.f22619h != j) {
                                    if (aVar.f22615d) {
                                        B5.b bVar = aVar.f22616e;
                                        if (bVar == null) {
                                            bVar = new B5.b(13);
                                            aVar.f22616e = bVar;
                                        }
                                        bVar.b(obj);
                                    } else {
                                        aVar.c = true;
                                        aVar.f22617f = true;
                                        aVar.test(obj);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nb.o
    public final void o(t tVar) {
        B5.b bVar;
        Object obj;
        a aVar = new a(tVar, this);
        tVar.onSubscribe(aVar);
        AtomicReference atomicReference = this.f22623b;
        loop0: while (true) {
            a[] aVarArr = (a[]) atomicReference.get();
            int length = aVarArr.length;
            a[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            do {
                if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                    break loop0;
                }
            } while (atomicReference.get() == aVarArr);
        }
        if (aVar.f22618g) {
            w(aVar);
            return;
        }
        if (aVar.f22618g) {
            return;
        }
        synchronized (aVar) {
            try {
                if (aVar.f22618g) {
                    return;
                }
                if (aVar.c) {
                    return;
                }
                b bVar2 = aVar.f22614b;
                Lock lock = bVar2.c;
                lock.lock();
                aVar.f22619h = bVar2.f22625e;
                Object obj2 = bVar2.f22622a.get();
                lock.unlock();
                aVar.f22615d = obj2 != null;
                aVar.c = true;
                if (obj2 != null) {
                    aVar.test(obj2);
                    while (!aVar.f22618g) {
                        synchronized (aVar) {
                            try {
                                bVar = aVar.f22616e;
                                if (bVar == null) {
                                    aVar.f22615d = false;
                                    return;
                                }
                                aVar.f22616e = null;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        for (Object[] objArr = (Object[]) bVar.f320b; objArr != null; objArr = objArr[4]) {
                            for (int i3 = 0; i3 < 4 && (obj = objArr[i3]) != null; i3++) {
                                aVar.test(obj);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(a aVar) {
        a[] aVarArr;
        while (true) {
            AtomicReference atomicReference = this.f22623b;
            a[] aVarArr2 = (a[]) atomicReference.get();
            int length = aVarArr2.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (aVarArr2[i3] == aVar) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr = f22621g;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr2, 0, aVarArr3, 0, i3);
                System.arraycopy(aVarArr2, i3 + 1, aVarArr3, i3, (length - i3) - 1);
                aVarArr = aVarArr3;
            }
            while (!atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                if (atomicReference.get() != aVarArr2) {
                }
            }
            return;
        }
    }
}
