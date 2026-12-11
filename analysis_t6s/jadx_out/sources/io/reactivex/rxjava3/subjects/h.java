package io.reactivex.rxjava3.subjects;

import Nb.t;
import io.reactivex.rxjava3.internal.util.NotificationLite;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends j implements io.reactivex.rxjava3.internal.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f33132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33133b;
    public io.reactivex.rxjava3.internal.util.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f33134d;

    public h(j jVar) {
        this.f33132a = jVar;
    }

    @Override // Nb.o
    public final void o(t tVar) {
        this.f33132a.subscribe(tVar);
    }

    @Override // Nb.t
    public final void onComplete() {
        if (this.f33134d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33134d) {
                    return;
                }
                this.f33134d = true;
                if (!this.f33133b) {
                    this.f33133b = true;
                    this.f33132a.onComplete();
                    return;
                }
                io.reactivex.rxjava3.internal.util.b bVar = this.c;
                if (bVar == null) {
                    bVar = new io.reactivex.rxjava3.internal.util.b();
                    this.c = bVar;
                }
                bVar.b(NotificationLite.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.f33134d) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z10 = true;
                if (!this.f33134d) {
                    this.f33134d = true;
                    if (this.f33133b) {
                        io.reactivex.rxjava3.internal.util.b bVar = this.c;
                        if (bVar == null) {
                            bVar = new io.reactivex.rxjava3.internal.util.b();
                            this.c = bVar;
                        }
                        bVar.f33078a[0] = NotificationLite.error(th);
                        return;
                    }
                    this.f33133b = true;
                    z10 = false;
                }
                if (z10) {
                    com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
                } else {
                    this.f33132a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (this.f33134d) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f33134d) {
                    return;
                }
                if (!this.f33133b) {
                    this.f33133b = true;
                    this.f33132a.onNext(obj);
                    v();
                } else {
                    io.reactivex.rxjava3.internal.util.b bVar = this.c;
                    if (bVar == null) {
                        bVar = new io.reactivex.rxjava3.internal.util.b();
                        this.c = bVar;
                    }
                    bVar.b(NotificationLite.next(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        boolean z10 = true;
        if (!this.f33134d) {
            synchronized (this) {
                try {
                    if (!this.f33134d) {
                        if (this.f33133b) {
                            io.reactivex.rxjava3.internal.util.b bVar2 = this.c;
                            if (bVar2 == null) {
                                bVar2 = new io.reactivex.rxjava3.internal.util.b();
                                this.c = bVar2;
                            }
                            bVar2.b(NotificationLite.disposable(bVar));
                            return;
                        }
                        this.f33133b = true;
                        z10 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z10) {
            bVar.dispose();
        } else {
            this.f33132a.onSubscribe(bVar);
            v();
        }
    }

    @Override // Ob.i
    public final boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.f33132a);
    }

    public final void v() {
        io.reactivex.rxjava3.internal.util.b bVar;
        while (true) {
            synchronized (this) {
                try {
                    bVar = this.c;
                    if (bVar == null) {
                        this.f33133b = false;
                        return;
                    }
                    this.c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            bVar.c(this);
        }
    }
}
