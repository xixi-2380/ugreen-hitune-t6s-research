package io.reactivex.rxjava3.internal.operators.parallel;

import Ae.d;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32997b;
    public final /* synthetic */ ParallelFromPublisher$ParallelDispatcher c;

    public a(ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher, int i3, int i10) {
        this.c = parallelFromPublisher$ParallelDispatcher;
        this.f32996a = i3;
        this.f32997b = i10;
    }

    @Override // Ae.d
    public final void cancel() {
        ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher = this.c;
        AtomicLongArray atomicLongArray = parallelFromPublisher$ParallelDispatcher.requests;
        int i3 = this.f32996a;
        int i10 = this.f32997b;
        if (atomicLongArray.compareAndSet(i3 + i10, 0L, 1L)) {
            parallelFromPublisher$ParallelDispatcher.cancel(i10 + i10);
        }
    }

    @Override // Ae.d
    public final void request(long j) {
        long j2;
        if (SubscriptionHelper.validate(j)) {
            ParallelFromPublisher$ParallelDispatcher parallelFromPublisher$ParallelDispatcher = this.c;
            AtomicLongArray atomicLongArray = parallelFromPublisher$ParallelDispatcher.requests;
            do {
                j2 = atomicLongArray.get(this.f32996a);
                if (j2 == Long.MAX_VALUE) {
                    return;
                }
            } while (!atomicLongArray.compareAndSet(this.f32996a, j2, com.ugreen.unisdk.h6magic.custom.ota.a.f(j2, j)));
            if (parallelFromPublisher$ParallelDispatcher.subscriberCount.get() == this.f32997b) {
                parallelFromPublisher$ParallelDispatcher.drain();
            }
        }
    }
}
