package io.reactivex.rxjava3.internal.schedulers;

import Nb.InterfaceC0243c;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class SchedulerWhen$DelayedAction extends SchedulerWhen$ScheduledAction {
    private final Runnable action;
    private final long delayTime;
    private final TimeUnit unit;

    public SchedulerWhen$DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
        this.action = runnable;
        this.delayTime = j;
        this.unit = timeUnit;
    }

    @Override // io.reactivex.rxjava3.internal.schedulers.SchedulerWhen$ScheduledAction
    public io.reactivex.rxjava3.disposables.b callActual(Nb.w wVar, InterfaceC0243c interfaceC0243c) {
        return wVar.b(new f(1, this.action, interfaceC0243c), this.delayTime, this.unit);
    }
}
