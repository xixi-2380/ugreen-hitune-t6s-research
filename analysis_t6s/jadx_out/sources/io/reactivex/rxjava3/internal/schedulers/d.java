package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends Nb.x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f33029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final RxThreadFactory f33030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f33031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f33032g;
    public final AtomicReference c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f33031f = iAvailableProcessors;
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        f33032g = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f33030e = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        f33029d = bVar;
        bVar.b();
    }

    public d() {
        b bVar = f33029d;
        AtomicReference atomicReference = new AtomicReference(bVar);
        this.c = atomicReference;
        b bVar2 = new b(f33031f, f33030e);
        while (!atomicReference.compareAndSet(bVar, bVar2)) {
            if (atomicReference.get() != bVar) {
                bVar2.b();
                return;
            }
        }
    }

    @Override // Nb.x
    public final Nb.w b() {
        return new a(((b) this.c.get()).a());
    }

    @Override // Nb.x
    public final io.reactivex.rxjava3.disposables.b f(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ((b) this.c.get()).a().f33061a;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable, true);
        try {
            scheduledDirectTask.setFuture(j <= 0 ? scheduledThreadPoolExecutor.submit(scheduledDirectTask) : scheduledThreadPoolExecutor.schedule(scheduledDirectTask, j, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e10) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // Nb.x
    public final io.reactivex.rxjava3.disposables.b g(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ((b) this.c.get()).a().f33061a;
        if (j2 <= 0) {
            j jVar = new j(runnable, scheduledThreadPoolExecutor);
            try {
                jVar.a(j <= 0 ? scheduledThreadPoolExecutor.submit(jVar) : scheduledThreadPoolExecutor.schedule(jVar, j, timeUnit));
                return jVar;
            } catch (RejectedExecutionException e10) {
                com.ugreen.unisdk.h6magic.custom.ota.a.V(e10);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnable, true);
        try {
            scheduledDirectPeriodicTask.setFuture(scheduledThreadPoolExecutor.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e11) {
            com.ugreen.unisdk.h6magic.custom.ota.a.V(e11);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // Nb.x
    public final void h() {
        AtomicReference atomicReference = this.c;
        b bVar = f33029d;
        b bVar2 = (b) atomicReference.getAndSet(bVar);
        if (bVar2 != bVar) {
            bVar2.b();
        }
    }
}
