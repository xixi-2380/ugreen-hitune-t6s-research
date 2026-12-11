package io.reactivex.rxjava3.processors;

import Nb.i;
import io.reactivex.rxjava3.internal.util.NotificationLite;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f33095b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public io.reactivex.rxjava3.internal.util.b f33096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f33097e;

    public g(h hVar) {
        this.f33095b = hVar;
    }

    @Override // Nb.g
    public final void c(i iVar) {
        this.f33095b.subscribe(iVar);
    }

    public final void f() {
        io.reactivex.rxjava3.internal.util.b bVar;
        while (true) {
            synchronized (this) {
                try {
                    bVar = this.f33096d;
                    if (bVar == null) {
                        this.c = false;
                        return;
                    }
                    this.f33096d = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            bVar.a(this.f33095b);
        }
    }

    @Override // Ae.c
    public final void onComplete() {
        if (this.f33097e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33097e) {
                    return;
                }
                this.f33097e = true;
                if (!this.c) {
                    this.c = true;
                    this.f33095b.onComplete();
                    return;
                }
                io.reactivex.rxjava3.internal.util.b bVar = this.f33096d;
                if (bVar == null) {
                    bVar = new io.reactivex.rxjava3.internal.util.b();
                    this.f33096d = bVar;
                }
                bVar.b(NotificationLite.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        if (this.f33097e) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f33097e) {
                    this.f33097e = true;
                    if (this.c) {
                        io.reactivex.rxjava3.internal.util.b bVar = this.f33096d;
                        if (bVar == null) {
                            bVar = new io.reactivex.rxjava3.internal.util.b();
                            this.f33096d = bVar;
                        }
                        bVar.f33078a[0] = NotificationLite.error(th);
                        return;
                    }
                    this.c = true;
                    z10 = false;
                }
                if (z10) {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                } else {
                    this.f33095b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        if (this.f33097e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33097e) {
                    return;
                }
                if (!this.c) {
                    this.c = true;
                    this.f33095b.onNext(obj);
                    f();
                } else {
                    io.reactivex.rxjava3.internal.util.b bVar = this.f33096d;
                    if (bVar == null) {
                        bVar = new io.reactivex.rxjava3.internal.util.b();
                        this.f33096d = bVar;
                    }
                    bVar.b(NotificationLite.next(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        boolean z10 = true;
        if (!this.f33097e) {
            synchronized (this) {
                try {
                    if (!this.f33097e) {
                        if (this.c) {
                            io.reactivex.rxjava3.internal.util.b bVar = this.f33096d;
                            if (bVar == null) {
                                bVar = new io.reactivex.rxjava3.internal.util.b();
                                this.f33096d = bVar;
                            }
                            bVar.b(NotificationLite.subscription(dVar));
                            return;
                        }
                        this.c = true;
                        z10 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z10) {
            dVar.cancel();
        } else {
            this.f33095b.onSubscribe(dVar);
            f();
        }
    }
}
