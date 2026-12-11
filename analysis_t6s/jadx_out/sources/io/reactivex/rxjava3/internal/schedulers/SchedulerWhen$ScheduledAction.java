package io.reactivex.rxjava3.internal.schedulers;

import Nb.InterfaceC0243c;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
abstract class SchedulerWhen$ScheduledAction extends AtomicReference<io.reactivex.rxjava3.disposables.b> implements io.reactivex.rxjava3.disposables.b {
    public SchedulerWhen$ScheduledAction() {
        super(s.c);
    }

    public void call(Nb.w wVar, InterfaceC0243c interfaceC0243c) {
        r rVar;
        io.reactivex.rxjava3.disposables.b bVar = get();
        if (bVar != s.f33064d && bVar == (rVar = s.c)) {
            io.reactivex.rxjava3.disposables.b bVarCallActual = callActual(wVar, interfaceC0243c);
            if (compareAndSet(rVar, bVarCallActual)) {
                return;
            }
            bVarCallActual.dispose();
        }
    }

    public abstract io.reactivex.rxjava3.disposables.b callActual(Nb.w wVar, InterfaceC0243c interfaceC0243c);

    @Override // io.reactivex.rxjava3.disposables.b
    public void dispose() {
        getAndSet(s.f33064d).dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public boolean isDisposed() {
        return get().isDisposed();
    }
}
