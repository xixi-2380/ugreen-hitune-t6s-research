package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends Nb.x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RxThreadFactory f33054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final RxThreadFactory f33055e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f33058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f33059i;
    public static final k j;
    public final AtomicReference c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TimeUnit f33057g = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f33056f = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    static {
        m mVar = new m(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f33058h = mVar;
        mVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        f33054d = rxThreadFactory;
        f33055e = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        f33059i = Boolean.getBoolean("rx3.io-scheduled-release");
        k kVar = new k(rxThreadFactory, 0L, null);
        j = kVar;
        kVar.a();
    }

    public n() {
        k kVar = j;
        AtomicReference atomicReference = new AtomicReference(kVar);
        this.c = atomicReference;
        k kVar2 = new k(f33054d, f33056f, f33057g);
        while (!atomicReference.compareAndSet(kVar, kVar2)) {
            if (atomicReference.get() != kVar) {
                kVar2.a();
                return;
            }
        }
    }

    @Override // Nb.x
    public final Nb.w b() {
        return new l((k) this.c.get());
    }

    @Override // Nb.x
    public final void h() {
        AtomicReference atomicReference = this.c;
        k kVar = j;
        k kVar2 = (k) atomicReference.getAndSet(kVar);
        if (kVar2 != kVar) {
            kVar2.a();
        }
    }
}
