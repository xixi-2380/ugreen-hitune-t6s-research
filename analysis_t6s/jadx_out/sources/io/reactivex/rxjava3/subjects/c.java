package io.reactivex.rxjava3.subjects;

import Nb.t;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b[] f33122g = new b[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b[] f33123h = new b[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f33124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f33125b;
    public final Lock c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lock f33126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f33127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f33128f;

    public c(Object obj) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock.readLock();
        this.f33126d = reentrantReadWriteLock.writeLock();
        this.f33125b = new AtomicReference(f33122g);
        this.f33124a = new AtomicReference(obj);
        this.f33127e = new AtomicReference();
    }

    public static c v() {
        return new c(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Nb.o
    public final void o(t tVar) {
        io.reactivex.rxjava3.internal.util.b bVar;
        b bVar2 = new b(tVar, this);
        tVar.onSubscribe(bVar2);
        AtomicReference atomicReference = this.f33125b;
        while (true) {
            b[] bVarArr = (b[]) atomicReference.get();
            if (bVarArr == f33123h) {
                Throwable th = (Throwable) this.f33127e.get();
                if (th == io.reactivex.rxjava3.internal.util.d.f33081a) {
                    tVar.onComplete();
                    return;
                } else {
                    tVar.onError(th);
                    return;
                }
            }
            int length = bVarArr.length;
            b[] bVarArr2 = new b[length + 1];
            System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
            bVarArr2[length] = bVar2;
            do {
                if (atomicReference.compareAndSet(bVarArr, bVarArr2)) {
                    if (bVar2.f33120g) {
                        w(bVar2);
                        return;
                    }
                    if (bVar2.f33120g) {
                        return;
                    }
                    synchronized (bVar2) {
                        try {
                            if (bVar2.f33120g) {
                                return;
                            }
                            if (bVar2.c) {
                                return;
                            }
                            c cVar = bVar2.f33116b;
                            Lock lock = cVar.c;
                            lock.lock();
                            bVar2.f33121h = cVar.f33128f;
                            Object obj = cVar.f33124a.get();
                            lock.unlock();
                            bVar2.f33117d = obj != null;
                            bVar2.c = true;
                            if (obj == null || bVar2.test(obj)) {
                                return;
                            }
                            while (!bVar2.f33120g) {
                                synchronized (bVar2) {
                                    try {
                                        bVar = bVar2.f33118e;
                                        if (bVar == null) {
                                            bVar2.f33117d = false;
                                            return;
                                        }
                                        bVar2.f33118e = null;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                bVar.c(bVar2);
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } while (atomicReference.get() == bVarArr);
        }
    }

    @Override // Nb.t
    public final void onComplete() {
        AtomicReference atomicReference;
        Throwable th = io.reactivex.rxjava3.internal.util.d.f33081a;
        do {
            atomicReference = this.f33127e;
            if (atomicReference.compareAndSet(null, th)) {
                Object objComplete = NotificationLite.complete();
                Lock lock = this.f33126d;
                lock.lock();
                this.f33128f++;
                this.f33124a.lazySet(objComplete);
                lock.unlock();
                for (b bVar : (b[]) this.f33125b.getAndSet(f33123h)) {
                    bVar.a(objComplete, this.f33128f);
                }
                return;
            }
        } while (atomicReference.get() == null);
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        AtomicReference atomicReference;
        io.reactivex.rxjava3.internal.util.d.c(th, "onError called with a null Throwable.");
        do {
            atomicReference = this.f33127e;
            if (atomicReference.compareAndSet(null, th)) {
                Object objError = NotificationLite.error(th);
                Lock lock = this.f33126d;
                lock.lock();
                this.f33128f++;
                this.f33124a.lazySet(objError);
                lock.unlock();
                for (b bVar : (b[]) this.f33125b.getAndSet(f33123h)) {
                    bVar.a(objError, this.f33128f);
                }
                return;
            }
        } while (atomicReference.get() == null);
        com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        io.reactivex.rxjava3.internal.util.d.c(obj, "onNext called with a null value.");
        if (this.f33127e.get() != null) {
            return;
        }
        Object next = NotificationLite.next(obj);
        Lock lock = this.f33126d;
        lock.lock();
        this.f33128f++;
        this.f33124a.lazySet(next);
        lock.unlock();
        for (b bVar : (b[]) this.f33125b.get()) {
            bVar.a(next, this.f33128f);
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (this.f33127e.get() != null) {
            bVar.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(b bVar) {
        b[] bVarArr;
        while (true) {
            AtomicReference atomicReference = this.f33125b;
            b[] bVarArr2 = (b[]) atomicReference.get();
            int length = bVarArr2.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (bVarArr2[i3] == bVar) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                bVarArr = f33122g;
            } else {
                b[] bVarArr3 = new b[length - 1];
                System.arraycopy(bVarArr2, 0, bVarArr3, 0, i3);
                System.arraycopy(bVarArr2, i3 + 1, bVarArr3, i3, (length - i3) - 1);
                bVarArr = bVarArr3;
            }
            while (!atomicReference.compareAndSet(bVarArr2, bVarArr)) {
                if (atomicReference.get() != bVarArr2) {
                }
            }
            return;
        }
    }
}
