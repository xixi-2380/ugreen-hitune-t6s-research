package io.reactivex.rxjava3.observers;

import Nb.t;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import io.reactivex.rxjava3.internal.util.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f33083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.b f33084b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.reactivex.rxjava3.internal.util.b f33085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f33086e;

    public b(t tVar) {
        this.f33083a = tVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f33086e = true;
        this.f33084b.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f33084b.isDisposed();
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.f33086e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33086e) {
                    return;
                }
                if (!this.c) {
                    this.f33086e = true;
                    this.c = true;
                    this.f33083a.onComplete();
                } else {
                    io.reactivex.rxjava3.internal.util.b bVar = this.f33085d;
                    if (bVar == null) {
                        bVar = new io.reactivex.rxjava3.internal.util.b();
                        this.f33085d = bVar;
                    }
                    bVar.b(NotificationLite.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.f33086e) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f33086e) {
                    if (this.c) {
                        this.f33086e = true;
                        io.reactivex.rxjava3.internal.util.b bVar = this.f33085d;
                        if (bVar == null) {
                            bVar = new io.reactivex.rxjava3.internal.util.b();
                            this.f33085d = bVar;
                        }
                        bVar.f33078a[0] = NotificationLite.error(th);
                        return;
                    }
                    this.f33086e = true;
                    this.c = true;
                    z10 = false;
                }
                if (z10) {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                } else {
                    this.f33083a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        Object[] objArr;
        if (this.f33086e) {
            return;
        }
        if (obj == null) {
            this.f33084b.dispose();
            onError(d.b("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f33086e) {
                    return;
                }
                if (this.c) {
                    io.reactivex.rxjava3.internal.util.b bVar = this.f33085d;
                    if (bVar == null) {
                        bVar = new io.reactivex.rxjava3.internal.util.b();
                        this.f33085d = bVar;
                    }
                    bVar.b(NotificationLite.next(obj));
                    return;
                }
                this.c = true;
                this.f33083a.onNext(obj);
                while (true) {
                    synchronized (this) {
                        try {
                            io.reactivex.rxjava3.internal.util.b bVar2 = this.f33085d;
                            if (bVar2 == null) {
                                this.c = false;
                                return;
                            }
                            this.f33085d = null;
                            t tVar = this.f33083a;
                            for (Object[] objArr2 = bVar2.f33078a; objArr2 != null; objArr2 = objArr2[4]) {
                                for (int i3 = 0; i3 < 4 && (objArr = objArr2[i3]) != null; i3++) {
                                    if (NotificationLite.acceptFull(objArr, tVar)) {
                                        return;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        if (DisposableHelper.validate(this.f33084b, bVar)) {
            this.f33084b = bVar;
            this.f33083a.onSubscribe(this);
        }
    }
}
