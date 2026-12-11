package io.reactivex.rxjava3.subscribers;

import Ae.c;
import Ae.d;
import Nb.i;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements i, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f33144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f33145b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.reactivex.rxjava3.internal.util.b f33146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f33147e;

    public b(c cVar) {
        this.f33144a = cVar;
    }

    @Override // Ae.d
    public final void cancel() {
        this.f33145b.cancel();
    }

    @Override // Ae.c
    public final void onComplete() {
        if (this.f33147e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33147e) {
                    return;
                }
                if (!this.c) {
                    this.f33147e = true;
                    this.c = true;
                    this.f33144a.onComplete();
                } else {
                    io.reactivex.rxjava3.internal.util.b bVar = this.f33146d;
                    if (bVar == null) {
                        bVar = new io.reactivex.rxjava3.internal.util.b();
                        this.f33146d = bVar;
                    }
                    bVar.b(NotificationLite.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        if (this.f33147e) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f33147e) {
                    if (this.c) {
                        this.f33147e = true;
                        io.reactivex.rxjava3.internal.util.b bVar = this.f33146d;
                        if (bVar == null) {
                            bVar = new io.reactivex.rxjava3.internal.util.b();
                            this.f33146d = bVar;
                        }
                        bVar.f33078a[0] = NotificationLite.error(th);
                        return;
                    }
                    this.f33147e = true;
                    this.c = true;
                    z10 = false;
                }
                if (z10) {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                } else {
                    this.f33144a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        io.reactivex.rxjava3.internal.util.b bVar;
        if (this.f33147e) {
            return;
        }
        if (obj == null) {
            this.f33145b.cancel();
            onError(io.reactivex.rxjava3.internal.util.d.b("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f33147e) {
                    return;
                }
                if (this.c) {
                    io.reactivex.rxjava3.internal.util.b bVar2 = this.f33146d;
                    if (bVar2 == null) {
                        bVar2 = new io.reactivex.rxjava3.internal.util.b();
                        this.f33146d = bVar2;
                    }
                    bVar2.b(NotificationLite.next(obj));
                    return;
                }
                this.c = true;
                this.f33144a.onNext(obj);
                do {
                    synchronized (this) {
                        try {
                            bVar = this.f33146d;
                            if (bVar == null) {
                                this.c = false;
                                return;
                            }
                            this.f33146d = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (!bVar.a(this.f33144a));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ae.c
    public final void onSubscribe(d dVar) {
        if (SubscriptionHelper.validate(this.f33145b, dVar)) {
            this.f33145b = dVar;
            this.f33144a.onSubscribe(this);
        }
    }

    @Override // Ae.d
    public final void request(long j) {
        this.f33145b.request(j);
    }
}
