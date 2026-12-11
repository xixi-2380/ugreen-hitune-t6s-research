package io.reactivex.rxjava3.internal.observers;

import Nb.A;
import Nb.InterfaceC0243c;
import Nb.l;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends CountDownLatch implements A, InterfaceC0243c, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f32744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Throwable f32745b;
    public io.reactivex.rxjava3.disposables.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f32746d;

    @Override // Nb.InterfaceC0243c
    public final void onComplete() {
        countDown();
    }

    @Override // Nb.A
    public final void onError(Throwable th) {
        this.f32745b = th;
        countDown();
    }

    @Override // Nb.A
    public final void onSubscribe(io.reactivex.rxjava3.disposables.b bVar) {
        this.c = bVar;
        if (this.f32746d) {
            bVar.dispose();
        }
    }

    @Override // Nb.A
    public final void onSuccess(Object obj) {
        this.f32744a = obj;
        countDown();
    }
}
