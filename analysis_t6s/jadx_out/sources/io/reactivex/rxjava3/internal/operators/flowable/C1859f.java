package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1859f extends io.reactivex.rxjava3.subscribers.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FlowableDebounce$DebounceSubscriber f32801b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f32802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f32804f = new AtomicBoolean();

    public C1859f(FlowableDebounce$DebounceSubscriber flowableDebounce$DebounceSubscriber, long j, Object obj) {
        this.f32801b = flowableDebounce$DebounceSubscriber;
        this.c = j;
        this.f32802d = obj;
    }

    public final void a() {
        if (this.f32804f.compareAndSet(false, true)) {
            this.f32801b.emit(this.c, this.f32802d);
        }
    }

    @Override // Ae.c
    public final void onComplete() {
        if (this.f32803e) {
            return;
        }
        this.f32803e = true;
        a();
    }

    @Override // Ae.c
    public final void onError(Throwable th) {
        if (this.f32803e) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(th);
        } else {
            this.f32803e = true;
            this.f32801b.onError(th);
        }
    }

    @Override // Ae.c
    public final void onNext(Object obj) {
        if (this.f32803e) {
            return;
        }
        this.f32803e = true;
        dispose();
        a();
    }
}
