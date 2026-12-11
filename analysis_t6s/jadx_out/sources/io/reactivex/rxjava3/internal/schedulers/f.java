package io.reactivex.rxjava3.internal.schedulers;

import Nb.InterfaceC0243c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33035b;
    public final Object c;

    public /* synthetic */ f(int i3, Object obj, Object obj2) {
        this.f33034a = i3;
        this.c = obj;
        this.f33035b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f33034a) {
            case 0:
                ExecutorScheduler$DelayedRunnable executorScheduler$DelayedRunnable = (ExecutorScheduler$DelayedRunnable) this.f33035b;
                executorScheduler$DelayedRunnable.direct.replace(((i) this.c).c(executorScheduler$DelayedRunnable));
                return;
            case 1:
                InterfaceC0243c interfaceC0243c = (InterfaceC0243c) this.f33035b;
                try {
                    ((Runnable) this.c).run();
                    return;
                } finally {
                    interfaceC0243c.onComplete();
                }
            default:
                ((w) this.f33035b).f33073d = true;
                ((x) this.c).f33074a.remove((w) this.f33035b);
                return;
        }
    }
}
