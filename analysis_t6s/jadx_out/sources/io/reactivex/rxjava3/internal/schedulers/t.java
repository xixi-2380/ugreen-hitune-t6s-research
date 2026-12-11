package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends Nb.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f33065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.reactivex.rxjava3.disposables.a f33066b = new io.reactivex.rxjava3.disposables.a();
    public volatile boolean c;

    public t(ScheduledExecutorService scheduledExecutorService) {
        this.f33065a = scheduledExecutorService;
    }

    @Override // Nb.w
    public final io.reactivex.rxjava3.disposables.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.c) {
            return EmptyDisposable.INSTANCE;
        }
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(runnable, this.f33066b);
        this.f33066b.b(scheduledRunnable);
        try {
            scheduledRunnable.setFuture(j <= 0 ? this.f33065a.submit((Callable) scheduledRunnable) : this.f33065a.schedule((Callable) scheduledRunnable, j, timeUnit));
            return scheduledRunnable;
        } catch (RejectedExecutionException e10) {
            dispose();
            com.ugreen.unisdk.h6magic.custom.ota.a.V(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void dispose() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.f33066b.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final boolean isDisposed() {
        return this.c;
    }
}
