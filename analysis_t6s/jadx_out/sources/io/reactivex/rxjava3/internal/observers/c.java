package io.reactivex.rxjava3.internal.observers;

import Nb.t;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends CountDownLatch implements t, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f32741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f32742b;
    public io.reactivex.rxjava3.disposables.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f32743d;

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32743d = true;
        io.reactivex.rxjava3.disposables.b bVar = this.c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32743d;
    }

    @Override // Nb.t
    public final void onComplete() {
        countDown();
    }

    @Override // Nb.t
    public final void onError(Throwable th) {
        if (this.f32741a == null) {
            this.f32742b = th;
        }
        countDown();
    }

    @Override // Nb.t
    public final void onNext(Object obj) {
        if (this.f32741a == null) {
            this.f32741a = obj;
            this.c.dispose();
            countDown();
        }
    }

    @Override // Nb.t
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.c = bVar;
        if (this.f32743d) {
            bVar.dispose();
        }
    }
}
