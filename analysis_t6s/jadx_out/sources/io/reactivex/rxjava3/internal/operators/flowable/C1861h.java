package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1861h implements Nb.i, io.reactivex.rxjava3.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Nb.A f32805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ae.d f32806b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32807d;

    public C1861h(Nb.A a2) {
        this.f32805a = a2;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        this.f32806b.cancel();
        this.f32806b = SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.f32806b == SubscriptionHelper.CANCELLED;
    }

    @Override // Ae.c
    public final void onComplete() {
        this.f32806b = SubscriptionHelper.CANCELLED;
        if (this.f32807d) {
            return;
        }
        this.f32807d = true;
        this.f32805a.onError(new NoSuchElementException());
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        if (this.f32807d) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
            return;
        }
        this.f32807d = true;
        this.f32806b = SubscriptionHelper.CANCELLED;
        this.f32805a.onError(th);
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        if (this.f32807d) {
            return;
        }
        long j = this.c;
        if (j != 0) {
            this.c = j + 1;
            return;
        }
        this.f32807d = true;
        this.f32806b.cancel();
        this.f32806b = SubscriptionHelper.CANCELLED;
        this.f32805a.onSuccess(obj);
    }

    @Override // Ae.c
    public final void onSubscribe(Ae.d dVar) {
        if (SubscriptionHelper.validate(this.f32806b, dVar)) {
            this.f32806b = dVar;
            this.f32805a.onSubscribe(this);
            dVar.request(1L);
        }
    }
}
