package io.reactivex.rxjava3.subjects;

import Nb.t;
import io.reactivex.rxjava3.internal.util.NotificationLite;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements io.reactivex.rxjava3.disposables.b, io.reactivex.rxjava3.internal.util.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f33115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f33116b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.reactivex.rxjava3.internal.util.b f33118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f33120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f33121h;

    public b(t tVar, c cVar) {
        this.f33115a = tVar;
        this.f33116b = cVar;
    }

    public final void a(Object obj, long j) {
        if (this.f33120g) {
            return;
        }
        if (!this.f33119f) {
            synchronized (this) {
                try {
                    if (this.f33120g) {
                        return;
                    }
                    if (this.f33121h == j) {
                        return;
                    }
                    if (this.f33117d) {
                        io.reactivex.rxjava3.internal.util.b bVar = this.f33118e;
                        if (bVar == null) {
                            bVar = new io.reactivex.rxjava3.internal.util.b();
                            this.f33118e = bVar;
                        }
                        bVar.b(obj);
                        return;
                    }
                    this.c = true;
                    this.f33119f = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        test(obj);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.f33120g) {
            return;
        }
        this.f33120g = true;
        this.f33116b.w(this);
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f33120g;
    }

    @Override // Ob.i
    public final boolean test(Object obj) {
        return this.f33120g || NotificationLite.accept(obj, this.f33115a);
    }
}
